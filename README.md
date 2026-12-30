# AndroidNotesApp2

Developed by Dr. Zeeshan Bhatti

## Overview
`AndroidNotesApp2` (app name: `Learn Android App Development`, package: `com.drzeeshan.androidnotesapp`, version `1.4`) is an Android Studio Java educational application that organizes Android development notes as bundled PDF chapters across 10 sections. It includes chapter browsing, live search filtering, a PDF reader screen, an About screen, and a banner ad helper configured with Google's official AdMob **sample test IDs**.

> **Note:** Production AdMob App ID and Banner Ad Unit ID were replaced with Google's official test IDs (`ca-app-pub-3940256099942544~3347511713` and `ca-app-pub-3940256099942544/6300978111`) in this public repository.

## Learning Objectives
- Structuring a multi-activity educational app with `Toolbar` and `BottomNavigationView`.
- Rendering bundled PDF files from `app/src/main/assets/` using `PDFView`.
- Implementing real-time search over a `ListView` with `ArrayAdapter` and `TextWatcher`.
- Managing chapter metadata in a dedicated data class (`ChapterData`).
- Integrating adaptive banner ads via Google Mobile Ads SDK in a helper class (`AdManager`).
- Enabling Edge-to-Edge layout rendering with `WindowInsetsCompat`.

## Technologies Used
- **Language:** Java (Java 11)
- **UI & Layouts:** XML, `ConstraintLayout`, `CardView`, `Toolbar`, `BottomNavigationView`, `ListView`
- **AndroidX Libraries:** `appcompat` (1.7.1), `activity` (1.13.0), `constraintlayout` (2.2.1), `cardview` (1.0.0)
- **Design:** Material Components (`com.google.android.material:material` 1.13.0 / 1.11.0 declared in `app/build.gradle.kts`)
- **PDF Viewing:** `io.github.oothp:android-pdf-viewer:3.2.0-beta06` (16 KB page-size support)
- **Ads SDK:** Google Mobile Ads SDK (`com.google.android.gms:play-services-ads:25.2.0`, configured with sample test IDs)
- **Assets:** 49 PDF chapter files inside `app/src/main/assets/`
- **Build System:** Gradle 8.13 (Kotlin DSL) with Android Gradle Plugin 8.11.2
- **Testing Dependencies:** JUnit 4, AndroidX JUnit, Espresso

## Project Features
- **Home & Section Browsing (`MainActivity`, `MainChapter`):** Displays course sections (Android Basics, Activities and Navigation, Layouts and UI, RecyclerView and Lists, Text and Input, Navigation UI, Media and Web, Advanced UI, Data and Storage, Architecture and Patterns) with toolbar and bottom navigation.
- **All Chapters List (`AllChaptersActivity`):** Lists all chapters using data from `ChapterData`.
- **Search (`SearchActivity`):** Filters chapter entries dynamically using `EditText`, `TextWatcher`, and `ArrayAdapter` on a `ListView`.
- **PDF Chapter Viewer (`TopicActivity`):** Opens bundled chapter PDFs with `PDFView`.
- **About Screen (`AboutActivity`):** Displays developer profile and links.
- **Banner Ad Manager (`AdManager`):** Loads an adaptive banner ad using Google's official sample test ad unit ID.

## Project Structure
```text
AndroidNotesApp2/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── assets/                  # 49 chapter PDF files
│       ├── java/com/drzeeshan/androidnotesapp/
│       │   ├── MainActivity.java
│       │   ├── MainChapter.java
│       │   ├── AllChaptersActivity.java
│       │   ├── SearchActivity.java
│       │   ├── TopicActivity.java
│       │   ├── AboutActivity.java
│       │   ├── AdManager.java
│       │   ├── ChapterData.java
│       │   └── menu/BottomMenuAdapter.java
│       └── res/layout/
│           ├── activity_main.xml
│           ├── activity_main_chapter.xml
│           ├── activity_all_chapters.xml
│           ├── activity_search.xml
│           ├── activity_topic.xml
│           └── activity_about.xml
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
└── gradlew.bat
```

## Requirements
- **Android Studio:** Compatible with AGP 8.11.2 (exact version Not specified in project files)
- **JDK:** Java 11 (`sourceCompatibility` / `targetCompatibility` = `JavaVersion.VERSION_11`)
- **Gradle:** 8.13 (configured via Gradle Wrapper)
- **Android SDK:** `minSdk 24`, `compileSdk 36`, `targetSdk 36`

## How to Run
1. Clone or download this repository.
2. Open **Android Studio** and select **Open**.
3. Choose the `AndroidNotesApp2` folder.
4. Wait for Gradle Sync to complete (Android Studio will create `local.properties`).
5. Select an emulator or Android device (API 24+) and click **Run**.

## Educational Purpose
This project is an educational example and companion notes app for teaching Android application development.

## Author
Dr. Zeeshan Bhatti

GitHub:
https://github.com/DrZeeshanBhatti
