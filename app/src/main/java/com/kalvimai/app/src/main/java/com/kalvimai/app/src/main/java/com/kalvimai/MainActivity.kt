package com.kalvimai

import android.os.Bundle
import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.kalvimai.reminders.ReminderNotifications
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val Navy = Color(0xFF123B72)
private val Blue = Color(0xFF2878D0)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(primary = Navy, secondary = Blue)) {
                KalviMateApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KalviMateApp() {
    var selected by remember { mutableStateOf("Home") }
    val subjects = listOf("Tamil", "English", "Mathematics", "Physics", "Chemistry",
        "Biology", "Computer Science", "Commerce", "Accountancy", "Economics")
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = {
                Text("KALVI MATE AI", color = Navy)
            })
        },
        bottomBar = {
            NavigationBar {
                listOf("Home", "Subjects", "AI Teacher", "Library", "Profile").forEach { item ->
                    NavigationBarItem(
                        selected = selected == item,
                        onClick = { selected = item },
                        icon = { Text(when(item) {
                            "Home" -> "⌂"; "Subjects" -> "▦"; "AI Teacher" -> "✦"
                            "Library" -> "▤"; else -> "●"
                        }) },
                        label = { Text(item) }
                    )
                }
            }
        }
    ) { padding ->
        when (selected) {
            "Home" -> HomeScreen(Modifier.padding(padding), onOpen = { selected = it })
            "Subjects" -> SubjectScreen(Modifier.padding(padding), subjects)
            "AI Teacher" -> AiTeacherScreen(Modifier.padding(padding))
            "Library" -> LibraryScreen(Modifier.padding(padding))
            "Reminders" -> ReminderScreen(Modifier.padding(padding))
            else -> ProfileScreen(Modifier.padding(padding), onReminders = { selected = "Reminders" })
        }
    }
}

@Composable
private fun HomeScreen(modifier: Modifier, onOpen: (String) -> Unit) {
    LazyColumn(modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            Text("வணக்கம்! Welcome 👋", style = MaterialTheme.typography.headlineSmall)
            Text("Learn Smart. Learn Anywhere.", color = Color.Gray)
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFEAF3FF))) {
                Column(Modifier.padding(18.dp)) {
                    Text("Your learning companion", style = MaterialTheme.typography.titleLarge, color = Navy)
                    Text("Study Class 12 with lessons, practice and revision.")
                    Button(onClick = { onOpen("AI Teacher") }) { Text("Ask AI Teacher") }
                }
            }
        }
        items(listOf("Subjects", "Previous Questions", "Model Exams", "Smart Library", "Offline Learning", "Study Timetable")) { name ->
            Card(onClick = { onOpen(if (name == "Smart Library") "Library" else name) }) {
                Row(Modifier.fillMaxWidth().padding(18.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(name, style = MaterialTheme.typography.titleMedium)
                    Text("›", color = Blue)
                }
            }
        }
    }
}

@Composable
private fun SubjectScreen(modifier: Modifier, subjects: List<String>) {
    LazyColumn(modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item { Text("Class 12 Subjects", style = MaterialTheme.typography.headlineSmall) }
        items(subjects) { subject ->
            Card { Text(subject, Modifier.fillMaxWidth().padding(18.dp)) }
        }
    }
}

@Composable
private fun AiTeacherScreen(modifier: Modifier) {
    var question by remember { mutableStateOf("") }
    Column(modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("AI Teacher", style = MaterialTheme.typography.headlineSmall)
        Text("Ask a Class 12 learning question. Connect a secure backend to enable live AI answers.")
        OutlinedTextField(question, { question = it }, modifier = Modifier.fillMaxWidth(),
            label = { Text("Type your question") })
        Button(onClick = { /* TODO: send to configured backend */ }, enabled = question.isNotBlank()) {
            Text("Send question")
        }
        Text("Voice input and spoken answers require speech services to be configured.")
    }
}

@Composable
private fun LibraryScreen(modifier: Modifier) {
    Column(modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Smart Digital Library", style = MaterialTheme.typography.headlineSmall)
        Text("Downloaded textbooks and notes will be available offline.")
        OutlinedButton(onClick = { /* TODO: open local PDF picker/library */ }) {
            Text("Browse downloaded PDFs")
        }
        Text("No downloaded resources yet.")
    }
}

@Composable
private fun ProfileScreen(modifier: Modifier, onReminders: () -> Unit) {
    Column(modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Student Profile", style = MaterialTheme.typography.headlineSmall)
        Text("Class: 12")
        Text("Board: Tamil Nadu State Board")
        Text("Language and theme preferences will be stored locally.")
        OutlinedButton(onClick = onReminders) { Text("Notifications & reminders") }
    }
}


@Composable
private fun ReminderScreen(modifier: Modifier) {
    val context = androidx.compose.ui.platform.LocalContext.current
    var enabled by remember { mutableStateOf(false) }
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            ReminderNotifications.scheduleDaily(context)
            enabled = true
        } else {
            enabled = false
        }
    }

    Column(
        modifier.fillMaxSize().padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("Study reminders", style = MaterialTheme.typography.headlineSmall)
        Text("Receive a gentle daily reminder to review your Class 12 study plan.")
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Daily study reminder", style = MaterialTheme.typography.titleMedium)
            Switch(
                checked = enabled,
                onCheckedChange = { turnOn ->
                    if (turnOn) {
                        if (Build.VERSION.SDK_INT >= 33 &&
                            ContextCompat.checkSelfPermission(
                                context, Manifest.permission.POST_NOTIFICATIONS
                            ) != PackageManager.PERMISSION_GRANTED
                        ) {
                            permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                        } else {
                            ReminderNotifications.scheduleDaily(context)
                            enabled = true
                        }
                    } else {
                        ReminderNotifications.cancel(context)
                        enabled = false
                    }
                }
            )
        }
        Text(
            "Android delivers this as an approximate daily reminder, not an exact alarm. " +
                "You can also manage notifications in Android app settings.",
            color = Color.Gray
        )
    }
}
