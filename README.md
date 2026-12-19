# SportHub

**SportHub** is an Android application developed with Kotlin and Jetpack Compose.

The application allows users to explore professional athletes, view athlete details, manage favorites, and use a custom workout timer.

## Features

- User registration and login with Firebase Authentication.
- Browse professional athletes.
- Search athletes by name.
- Filter athletes by sport.
- View detailed athlete information.
- Add and remove athletes from favorites.
- Custom workout timer.
- Four workout types: Strength, Cardio, Stretching, and Endurance.
- Custom workout duration.
- Workout completion notifications.

## Screenshots

Add screenshots of the application below.

## Screenshots

![Screenshot 1](screenshots/%D0%A1%D0%BD%D0%B8%D0%BC%D0%BE%D0%BA%20%D1%8D%D0%BA%D1%80%D0%B0%D0%BD%D0%B0%202026-12-19%20172750.png)

![Screenshot 2](screenshots/%D0%A1%D0%BD%D0%B8%D0%BC%D0%BE%D0%BA%20%D1%8D%D0%BA%D1%80%D0%B0%D0%BD%D0%B0%202026-12-19%20172816.png)

![Screenshot 3](screenshots/%D0%A1%D0%BD%D0%B8%D0%BC%D0%BE%D0%BA%20%D1%8D%D0%BA%D1%80%D0%B0%D0%BD%D0%B0%202026-12-19%20172848.png)

![Screenshot 4](screenshots/%D0%A1%D0%BD%D0%B8%D0%BC%D0%BE%D0%BA%20%D1%8D%D0%BA%D1%80%D0%B0%D0%BD%D0%B0%202026-12-19%20172905.png)

![Screenshot 5](screenshots/%D0%A1%D0%BD%D0%B8%D0%BC%D0%BE%D0%BA%20%D1%8D%D0%BA%D1%80%D0%B0%D0%BD%D0%B0%202026-12-19%20172925.png)
## Technologies

- Kotlin
- Jetpack Compose
- Material 3
- MVVM Architecture
- Repository Pattern
- Koin Dependency Injection
- Firebase Authentication
- Cloud Firestore
- Firebase Analytics
- Retrofit
- TheSportsDB API
- Kotlin Coroutines and Flow
- Navigation Compose

## Architecture

The application uses MVVM and the Repository Pattern.

- **Presentation Layer:** Compose screens and ViewModels.
- **Data Layer:** Repository implementations, Retrofit API, and Firebase.
- **Dependency Injection:** Koin.

See [Architecture Documentation](design/architecture.md).

## Setup Instructions

1. Clone this repository.
2. Open the project in Android Studio.
3. Configure Firebase and add `google-services.json` to the `app` directory.
4. Enable Firebase Authentication and Cloud Firestore.
5. Sync Gradle.
6. Run the application on an Android emulator or device.

## Demo Video

Add your 2-minute demonstration video link here.

## APK Download

The APK will be available in the GitHub Releases section.

## Author

Tamerlan Mukhamarov

Android Development — Final Project.
