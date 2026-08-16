# Community Reporting System

Empowering citizens to report local issues and improve their communities.

## Overview
The **Community Reporting App** is a modern Android application designed for efficient, offline-first incident reporting. Users can capture photos, categorize issues, and set urgency levels to help local authorities prioritize maintenance and safety tasks.

## Key Features
- **Offline-First Reporting**: Reports are saved locally to a Room database and synced to Firebase Firestore when a connection is available.
- **Heatmap Priority System**: Visual color-coding (Red/Orange/Green) based on the urgency of the reported issue.
- **Flexible Categories**: Pre-defined tags (Safety, Potholes, Trash, Lighting) with support for custom "Other" categories.
- **Camera Integration**: Attachment of visual evidence to reports using Jetpack CameraX.
- **Real-time Sync**: Automated synchronization with a cloud backend for transparent data management.

## Tech Stack
- **Language**: Kotlin
- **Architecture**: MVVM (Model-View-ViewModel) + Repository Pattern
- **Persistence**: Room Database (Local) + Firebase Firestore (Remote)
- **Networking**: Retrofit + Moshi (for Safety Alert integration)
- **Image Loading**: Coil
- **UI Components**: Material Design 3, ChipGroup, CardView

## Setup
1. Clone the repository.
2. Add your `google-services.json` to the `app/` directory.
3. Build and run the project using Android Studio.

---
*Developed for the Community App project.*
