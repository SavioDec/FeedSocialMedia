# Feed Social Media

[![Android CI](https://github.com/SavioDec/FeedSocialMedia/actions/workflows/android.yml/badge.svg)](https://github.com/SavioDec/FeedSocialMedia/actions/workflows/android.yml)

An Android social feed app built with **Kotlin** and **Jetpack Compose**. It loads posts from a REST API, shows each post's details with its comments, and includes a login screen with input validation.

The app uses the public [JSONPlaceholder](https://jsonplaceholder.typicode.com) API as its backend. It is also a study project: the code is commented in English to explain the role of each class and layer.

## Screenshots

<!-- Add your images to a docs/screenshots folder and replace the placeholders below. -->

| Login | Post list | Post detail |
|:-----:|:---------:|:-----------:|
| _add image_ | _add image_ | _add image_ |

## Features

- **Login:** email and password validation (valid email, password of at least 6 characters) with inline error messages. A successful login replaces the back stack, so Back never returns to the login screen.
- **Post feed:** cards with the title and a preview of the body, pull-to-refresh, and empty and error states with a **Try again** button.
- **Post detail:** the full post and its comment thread, with a comment counter, an avatar with the commenter's initials, and a top bar with a back button. The post and its comments are fetched in parallel.
- **Material 3** with a light theme by default and dark theme support.
- **Localization:** English (default) and Brazilian Portuguese (`values-pt-rBR`).

## Architecture

The app follows a layered architecture with unidirectional data flow: the UI renders state and sends events, ViewModels hold the state, and the data layer is hidden behind a repository interface.

```
┌──────────────────────────────────────────────────────────┐
│ ui/        Composable screens + ViewModels (StateFlow)   │
│            login · posts · postdetail · navigation       │
└───────────────────────────┬──────────────────────────────┘
                            │ depends on interfaces only
┌───────────────────────────▼──────────────────────────────┐
│ domain/    Post · Comment · PostDetail (pure Kotlin)     │
│            PostRepository (interface)                    │
└───────────────────────────▲──────────────────────────────┘
                            │ implements
┌───────────────────────────┴──────────────────────────────┐
│ data/      PostRepositoryImpl                            │
│            JsonPlaceholderApi (Retrofit) · DTOs · mappers│
└──────────────────────────────────────────────────────────┘
        di/  Hilt modules wire the layers together
```

Data flow for a screen: `Composable → ViewModel → PostRepository → Retrofit API`, and back as `DTO → mapper → domain model → UiState → Composable`.

```
app/src/main/java/com/smdecaro/feedsocialmedia/
├── FeedSocialMediaApp.kt   # Hilt application class
├── MainActivity.kt         # Single Activity, Navigation 3 back stack and routes
├── di/                     # Hilt modules (network, repository binding)
├── domain/
│   ├── model/              # Post, Comment, PostDetail
│   └── repository/         # PostRepository interface
├── data/
│   ├── remote/             # JsonPlaceholderApi + DTOs
│   ├── mapper/             # DTO -> domain mapping functions
│   └── repository/         # PostRepositoryImpl
└── ui/
    ├── common/             # UiState (Loading, Success, Error, Empty) and shared state views
    ├── navigation/         # AppRoute
    ├── login/              # LoginPage + LoginViewModel
    ├── posts/              # PostListPage + PostListViewModel
    ├── postdetail/         # PostDetailPage + PostDetailViewModel
    └── theme/              # Material 3 theme
```

## Tech stack

- **Kotlin** + **Jetpack Compose** (Material 3)
- **Navigation 3** with a single Activity and a type-safe `AppRoute` sealed class
- **ViewModel** + **StateFlow** collected with `collectAsStateWithLifecycle()`
- **Hilt** for dependency injection
- **Coroutines** for asynchronous work (parallel requests with `async`)
- **Retrofit** + **OkHttp** for networking
- **kotlinx.serialization** for JSON parsing
- **Testing:** JUnit 4, kotlinx-coroutines-test, Turbine and Compose UI tests
- **CI:** GitHub Actions (build, unit tests and lint)

## Testing

```bash
./gradlew testDebugUnitTest          # unit tests: ViewModels, mappers, repository
./gradlew connectedDebugAndroidTest  # Compose UI test for the login flow (needs a device or emulator)
./gradlew lintDebug                  # Android lint
```

The ViewModels are tested against a `FakePostRepository`, so no network is involved. The UI test looks for English texts, so run it on a device set to English.

## Getting started

**Requirements:** a recent version of Android Studio, Android SDK Platform 37, and an emulator or device running Android 7.0 (API 24) or newer, with internet access.

1. Clone the repository:
   ```bash
   git clone https://github.com/SavioDec/FeedSocialMedia.git
   ```
2. Open the project in Android Studio and wait for the Gradle sync.
3. Select an emulator or device and click **Run**.

No API key or extra configuration is needed. Any email with an `@` and a password of at least 6 characters logs in, since the login is validated locally and there is no real backend.

## Roadmap

- [x] Navigate from the login screen to the feed after a successful login
- [x] Move networking into a repository layer and use Retrofit for every request
- [x] Add dependency injection with Hilt
- [x] Add unit tests for the ViewModels
- [x] Add a continuous integration workflow
- [x] Add pull-to-refresh, empty and error states, and English / Portuguese localization
- [ ] Add screenshots and a demo GIF
- [ ] Cache posts offline with Room
- [ ] Paginate the feed
- [ ] Run the UI tests on CI with an emulator

## Author

**Sávio Mariguela Decaro** · [GitHub](https://github.com/SavioDec) · [LinkedIn](https://linkedin.com/in/savio-mariguela-decaro-1a06b1279) · [Portfolio](https://saviodecaro.dev)
