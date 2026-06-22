# Code Learning App

## Description
A simple Android application for learning programming concepts through categorized code examples in multiple languages.  
The app allows users to browse code snippets, search between examples, save favorites, and view details for each code sample.

## Features
- Code examples in multiple programming languages
- Category-based browsing
- Search functionality
- Favorites system
- Code detail page with description/output
- Splash screen with animation
- Dark / Light mode support

## Technologies Used
- Java
- Android SDK
- SQLite
- RecyclerView
- Fragments
- Material Components

## Project Structure
Main important parts of the project:

- `MainActivity` → main host activity
- `SplashActivity` → splash screen
- `DBHelper` → SQLite database management
- `CodeFragment` → displays code items
- `CodeDetailFragment` → shows selected code details
- `SearchFragment` → search functionality
- `FavoritesFragment` → favorite items
- `CategoryFragment` / adapters → categories and language listing

## APK Location
After building the project, the generated APK can be found in:

`app/build/outputs/apk/debug/app-debug.apk`

If a release build is generated, it is usually located in:

`app/build/outputs/apk/release/app-release.apk`

## Development Process
This project was developed incrementally using Git commits, including:
1. Initial project structure
2. Database and model implementation
3. Main UI and list/adapters
4. Code detail page
5. Search, favorites, splash screen and animations
6. Final UI polish and cleanup

## Notes
This project is a student project created for educational purposes.

## Author
Matin Tousi