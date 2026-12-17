# Student Registration App

## Objective
An Android app that saves student records in Firebase Cloud Firestore with sequential IDs (Student-01, Student-02, ...) and displays them.

## Features
- Save student name and section
- Validation for empty fields
- Sequential document IDs that continue after app restart
- View all saved students

## Tools and Technologies
Android Studio, Java, XML, Firebase Cloud Firestore

## Counter Approach
The next number is stored in the Firestore document `counters/students`. A transaction reads it, saves the student and increases the counter together.

## Setup
1. Clone this repository and open it in Android Studio.
2. Create a Firebase project and enable Cloud Firestore.
3. Add an Android app with package name `com.example.myapplication`.
4. Download `google-services.json` and place it in the `app/` folder.
5. Sync Gradle and run the app.

Note: Test-mode rules are for development only and are not suitable for production.

## Screenshots
![Input screen](screenshots/input.png)
![Students list](screenshots/list.png)
![Validation](screenshots/validation.png)
![Firestore](screenshots/firestore.png)
