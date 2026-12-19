# Student Counter — MAD Assignment 04

An Android app for saving and viewing students in Firebase Cloud Firestore. Each successful save receives an ID such as `Student-01`.

## Features
- Enter a student name and section
- Validate empty fields
- Save a student with a sequential ID
- View saved student IDs, names and sections
- Continue the counter after closing and reopening the app
- Show messages for successful and failed requests

## Technology
Android Studio, Java, XML, Gradle and Firebase Cloud Firestore.

## Setup
1. Open the `StudentCounter` folder in Android Studio. Use JDK 17 and install Android SDK 35 when prompted.
2. Create your own Firebase project and register an Android app with package name `com.studentcounter.app`.
3. Enable Cloud Firestore for development. Test mode is only for development and is unsuitable for production.
4. Download your project's `google-services.json` from Firebase and place it in the `app/` folder beside `app/build.gradle`.
5. Sync Gradle, select an emulator or phone with internet access, and press Run.

The Firebase configuration file is excluded from Git. Each project owner must provide their own file. Never commit passwords or signing keys.

## How the counter works
`StudentStore.saveStudent()` uses a Firestore transaction. It reads `counters/students`, creates the next document in `students`, and updates `lastNumber` in the same transaction. Firestore commits both changes together. A failed transaction does not advance the counter. The counter is stored in Firestore and survives an app restart.

## Code guide
- `MainActivity.java` handles the input form, validation and save button.
- `StudentStore.java` saves and reads Firestore documents.
- `StudentsActivity.java` loads and displays the student list.
- `app/src/main/res/layout/` contains the XML layouts.
- `app/src/main/AndroidManifest.xml` declares activities and internet access.

## Screenshots
After running the app, add your own input, student list and Firebase Console screenshots to a `screenshots/` folder. Add links to them here before submission.

## Demonstration
Save three students, close and reopen the app, save a fourth, open View Students, and try saving with an empty field. Record the actual results and screenshots in your report.
