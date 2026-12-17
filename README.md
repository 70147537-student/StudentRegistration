# Student Counter App

## Objective
The **Student Counter App** is an Android application built with Java and XML layouts that uses Cloud Firestore as its backend. It allows users to input student names and sections, automatically generating sequential, persistent student IDs (e.g., `Student-01`, `Student-02`) using atomic transactions and a Firestore counter document. Users can also view the complete list of saved students sorted in ascending order.

## Features
- **Input Screen (`MainActivity`)**: Enter Student Name and Section with input validation and double-click prevention on the save button.
- **Sequential Persistent Counter (`counters/students`)**: Uses Cloud Firestore transactions to atomically read and increment a persistent counter (`next`), surviving app restarts and supporting concurrent writes.
- **Student List Screen (`StudentListActivity`)**: Displays saved students in a clean `RecyclerView` loaded via a one-time Firestore `get()` query, complete with a loading `ProgressBar` and empty-state handling.
- **Dark & Light Mode Support**: Fully compatible themes with readable text colors and hints.

## Tools & Technologies
- **Language**: Java
- **UI**: Android XML Layouts, Material Components (`RecyclerView`, `CardView`, `ProgressBar`)
- **Backend / Database**: Google Cloud Firestore (Firebase BoM 33.1.2)
- **Build System**: Gradle (Kotlin DSL)

## Setup Steps
1. **Clone or Open** the project in Android Studio.
2. **Place your `google-services.json`** file inside the `app/` directory (`app/google-services.json`). *(Note: `google-services.json` is git-ignored and must be supplied per developer/environment).*
3. **Enable Cloud Firestore** in your Firebase Console:
   - Go to the Firebase Console -> Firestore Database.
   - Create database and set rules to **Test Mode** (or appropriate security rules).
4. **Sync Project with Gradle Files** in Android Studio.
5. **Run the App** on an Android emulator or physical device.

## How the Counter Works
To ensure sequential and conflict-free IDs across app sessions and multiple users:
1. A counter document is maintained in Cloud Firestore at `counters/students` with a `next` field (Long).
2. When the user clicks **Save Student**, a Firestore transaction (`db.runTransaction`) is executed:
   - It reads the current `next` value from `counters/students` (defaulting to `1` if the document does not exist).
   - Formats the student ID as `Student-XX` (e.g., `Student-01`, `Student-02`).
   - Writes the student record to the `students` collection with fields: `name`, `section`, `number` (the sequential long value), and `createdAt` (server timestamp).
   - Atomically updates `counters/students` with `next = n + 1`.
3. If the transaction succeeds, the UI confirms creation with a Toast showing the generated ID (`Saved as Student-01`) and clears the input fields. If it fails, the transaction rolls back without advancing the counter.

## Screenshots

| Input Screen (`MainActivity`) | Student List Screen (`StudentListActivity`) |
| :---: | :---: |
| *[Placeholder: Main Input Screen]* | *[Placeholder: Student List View]* |
