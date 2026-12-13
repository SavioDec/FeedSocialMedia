# Feed Social Media

An Android social feed app built with **Kotlin** and **Jetpack Compose**. It loads posts from a REST API, shows each post's details with its comments, and includes a login screen with input validation.

The app uses the public [JSONPlaceholder](https://jsonplaceholder.typicode.com) API as its backend.

## Features

- **Post feed:** list of posts loaded from the API
- **Post details:** full post content plus its comment thread (author email and text)
- **Login screen:** email and password fields with real-time email validation and inline error messages
- **Loading, success and error states** handled through a generic `SuspendState` sealed class

## Tech stack

- **Kotlin** + **Jetpack Compose** (Material 3)
- **Navigation 3** with a single Activity and a type-safe `AppRoute` sealed class
- **ViewModel** with Compose state and **StateFlow** (`collectAsStateWithLifecycle`)
- **Coroutines** for asynchronous work
- **Retrofit** + **OkHttp** for networking
- **kotlinx.serialization** for JSON parsing

## Project structure

```
app/src/main/java/com/example/feedsocialmedia/
├── MainActivity.kt        # Single Activity, Navigation 3 back stack and routes
├── SuspendState.kt        # Generic Loading / Success / Error state
├── jsonplaceholder/       # API DTOs and their mapping to UI models
├── viewmodel/             # PostList and PostDetail ViewModels, Retrofit client
└── ui/
    ├── composables/       # Login, post list and post detail screens
    └── theme/             # Material 3 theme
```

## Getting started

**Requirements:** a recent version of Android Studio, Android SDK Platform 37, and an emulator or device running Android 7.0 (API 24) or newer, with internet access.

1. Clone the repository:
   ```bash
   git clone https://github.com/SavioDec/FeedSocialMedia.git
   ```
2. Open the project in Android Studio and wait for the Gradle sync.
3. Select an emulator or device and click **Run**.

No API key or extra configuration is needed.

## Roadmap

- [ ] Navigate from the login screen to the feed after a successful login
- [ ] Move networking into a repository layer and use Retrofit for every request
- [ ] Add dependency injection with Hilt
- [ ] Add unit tests for the ViewModels
- [ ] Add screenshots and a demo GIF

## Author

**Sávio Mariguela Decaro** · [GitHub](https://github.com/SavioDec) · [LinkedIn](https://linkedin.com/in/savio-mariguela-decaro-1a06b1279) · [Portfolio](https://saviodecaro.dev)
