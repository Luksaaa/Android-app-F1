# F1 Racing - Android Graduation Project

## Overview
This mobile application was developed as a High School Graduation Project. It is a Formula 1 themed interactive game focusing on car customization, real-time data persistence, and engaging gameplay. The project demonstrates the integration of modern Android development practices, including custom UI/UX design and cloud-based database management.

## Key Features
- User Authentication: Simple signup and login system based on unique usernames.
- Car Customization: A dedicated color picker system allowing users to unlock and apply different colors to their F1 car using in-game currency.
- Real-time Database: Integration with Firebase Realtime Database to store user scores, purchased items, and selected configurations.
- Dynamic UI: A custom-designed interface featuring specialized fonts, responsive layouts for different screen densities, and smooth animations.
- Economic System: Players earn Coins through gameplay which can be spent in the shop to unlock premium car aesthetics.

## Tech Stack
- Language: Kotlin
- Development Environment: Android Studio
- Database: Firebase Realtime Database
- UI Architecture: XML (RelativeLayout and ConstraintLayout)
- Version Control: Git

## Installation and Setup
1. Clone the repository.
2. Open the project in Android Studio.
3. Connect your own Firebase project:
   - Create a project on the Firebase Console.
   - Add an Android app and download the google-services.json file.
   - Place google-services.json in the app/ directory.
4. Sync Gradle and run the app on an emulator or a physical device.

## Project Structure Highlights
- StartScreen.kt: Handles user logic, Firebase synchronization, and the color shop.
- Game.kt: Contains the core racing mechanics and collision detection.
- res/layout: Optimized XML files for various screen sizes ensuring a consistent UI/UX.
- res/drawable: Custom graphics including car models and UI elements.

## About the Project
This project was created as a final thesis for high school graduation. It represents the culmination of studies in computer science and mobile application development.


## License

© 2023 Luka Lukšić. All rights reserved.
