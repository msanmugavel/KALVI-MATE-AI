# KALVI MATE AI – Android Studio starter project

Tamil Nadu State Board Class 12 learning app foundation using Kotlin and Jetpack Compose.

## Included
- Compose app shell with Home, Subjects, AI Teacher, Library and Profile screens
- Tamil Nadu Class 12 subject list
- Room entities and DAO for saved notes
- Network connectivity helper
- Android Gradle project structure

## Open and run
1. Install Android Studio (stable version supporting Android Gradle Plugin 8.7.3).
2. Open this folder in Android Studio.
3. Allow Gradle sync and install the required Android SDK Platform 35.
4. Run the `app` configuration on an emulator or Android device.

## Important implementation status
This is a starter foundation, not a completed production app or installable APK.
The AI screen intentionally does not fake responses. Configure a secure backend before enabling AI.
The PDF library, authentication, speech services, exam engine, download manager, sync, analytics,
notifications and full settings screens still require implementation and testing.

## Backend security
Never put provider API keys in the APK. The Android app should call your own HTTPS backend.
Store secrets on the backend, authenticate requests, apply rate limits and validate user input.

## Educational content
Only import textbooks, question papers and notes that are officially published or licensed for reuse.
Keep source, year, board, subject and verification metadata. Do not label generated questions as
official previous-year questions.

## Suggested next milestones
1. Add repository and ViewModel layers plus dependency injection.
2. Add Room migrations, DataStore settings and WorkManager downloads.
3. Add secure backend API and authentication.
4. Add licensed Tamil Nadu textbooks and verified question-paper metadata.
5. Implement mock exams, results, speech and PDF reader.
6. Add automated tests, accessibility checks and offline acceptance tests.
7. Build signed debug/release APKs in Android Studio or CI.


## Notifications and reminders
The app includes an opt-in daily study reminder using WorkManager. Android 13+ asks for notification permission when the student enables it. WorkManager timing is approximate and is not an exact-time alarm. The reminder can be disabled from Profile → Notifications & reminders.
