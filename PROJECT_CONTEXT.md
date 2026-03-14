# Project Context

## Overview

**Lapka (Лапка)** is an Android application that helps stray animals find homes. It targets volunteers, shelters, and people who want to adopt or help. The app provides:

- **Onboarding** — 3-step intro with animations, then "Start helping" or "Login"
- **Feed** — list of animal cards, search, categories, urgent help section, bottom navigation (Feed / Map / Report / Favorites / Profile)
- **Animal detail** — hero image, tags (e.g. "Нужна помощь", "СРОЧНО"), name, location, age, info cards (Age, Species, Shelter), History, Health chips, Shelter block, fixed bottom action buttons (Take home, Help, Volunteer)
- **Report** — screen to report an animal
- **Navigation** — single-Activity, Compose NavHost; routes defined in `core-navigation`; tab bar for main tabs

The app uses **Clean Architecture** with **MVI** in feature modules where ViewModels exist (e.g. feature-login). Other screens are presentational Compose only.

---

## Tech Stack

- **Kotlin** 2.0
- **Jetpack Compose** + Material 3 (no XML UI)
- **Coroutines** + Flow / StateFlow
- **Hilt** for dependency injection
- **Retrofit** + OkHttp + Kotlin Serialization for networking
- **Room** (core-database) for local persistence
- **Navigation Compose** for in-app navigation
- **Compose BOM** for Compose versions
- **Gradle Kotlin DSL** + version catalog (`gradle/libs.versions.toml`)

---

## Architecture

High-level flow:

```
UI (Compose Screens)
    ↓ events (Intent / callbacks)
ViewModel (MVI: Intent → State / Effect)
    ↓
UseCase (Domain)
    ↓
Repository (interface in domain, impl in data)
    ↓
Data sources (API via Retrofit, DB via Room)
```

- **UI layer**: Composable screens; send intents or callbacks to ViewModel; observe `StateFlow<State>` and `Flow<Effect>`.
- **ViewModel**: Extends `BaseViewModel<State, Intent, Effect>`; implements `onIntent()`; uses `updateState {}` and `sendEffect()`; calls UseCases from `viewModelScope.launch`.
- **UseCase**: Extends `BaseUseCase<P, R>`; runs on IO via `DispatcherProvider`; returns `Result<D, E>` (Success / Error).
- **Repository**: Interface in `domain.repository`; implementation in `data`; can use Retrofit services and Room DAOs.
- **Data**: Remote (Retrofit), local (Room); errors represented as `DataError.Network` / `DataError.Local`.

---

## Module Structure

| Module | Responsibility |
|--------|-----------------|
| **app** | Application class (`@HiltAndroidApp`), `MainActivity`, `LapkaNavHost`, `MainScreen`, placeholder screens for Map/Favorites/Profile. Depends on all feature and core modules. |
| **base** | Shared foundations: `BaseViewModel` (MVI), `UiState`/`UiIntent`/`UiEffect`, `Result`/`DataError`, `BaseUseCase`, `DispatcherProvider`, Hilt `DispatchersModule`. No Android UI. |
| **core:core-model** | Shared data models (minimal or empty so far). No dependencies on other core modules. |
| **core:core-network** | `NetworkModule` (OkHttp, Retrofit, Json), `AuthInterceptor`. Used by app and features that need API. |
| **core:core-database** | Room database (setup; may have DAOs/entities). Depends on core-model. |
| **core:core-ui** | Theme (Color, Type, Theme), dimensions, strings, colors in `res/values`. Used by app and features for `R` and theming. |
| **core:core-navigation** | `NavRoutes` (string routes), `NavigationDestination` (typed destinations). No Compose dependency; app and features depend on it. |
| **feature:feature-login** | Onboarding UI, login flow; MVI with `LoginState`/`LoginIntent`/`LoginEffect`, `LoginViewModel`, `LoginUseCase`, `LoginRepository`, `DefaultLoginRepository`, `LoginModule` (Hilt binds). |
| **feature:feature-feed** | Feed screen, animal cards, search, categories, urgent section, bottom navigation bar. Composable-only; receives callbacks (e.g. `onAnimalClick`). |
| **feature:feature-animal** | `AnimalDetailScreen`, `ReportAnimalScreen`. Composable-only; callbacks for back, share, favorite, actions. |
| **feature:feature-profile** | Profile (placeholder or minimal). |

Feature modules depend on `base`, `core:core-ui`, `core:core-navigation`; feature-login also on `core:core-network` and uses Hilt.

---

## UI Layer

- **100% Jetpack Compose**; no XML layouts for screens.
- **Navigation**: Single `NavHost` in `LapkaNavHost`; routes from `NavRoutes`; `composable()` for Login, Main, Report, Animal Detail. Main screen holds tab state and shows Feed / Map / Favorites / Profile; Report opens as a separate route.
- **UI state**: In MVI features (e.g. login), UI observes `viewModel.uiState` and `viewModel.effect` and sends `viewModel.onIntent(...)`. Other screens use local `remember`/`mutableStateOf` or callback parameters.
- **Events**: User actions → callbacks (e.g. `onBackClick`, `onAnimalClick`) or intents (e.g. `LoginIntent.OnLoginClicked`). Effects (e.g. navigation, errors) handled in the Composable via `LaunchedEffect(effect)`.

---

## State Management

- **MVI** where used: **Intent → ViewModel.onIntent() → updateState() / sendEffect() → StateFlow/Flow → UI**.
- **BaseViewModel** holds `MutableStateFlow(initialState)` and `Channel<Effect>`; exposes `uiState` and `effect`; subclasses implement `onIntent()` and call `updateState { }` and `sendEffect()`.
- **Stateless UI**: Screens receive state and callbacks; no business logic in Composables. Tab state lives in `MainScreen`; navigation in `NavController`.

---

## Data Layer

- **Repositories**: Defined as interfaces in feature `domain.repository`; implementations in feature `data` (e.g. `DefaultLoginRepository`). Can return `Result<D, DataError>`.
- **Remote**: Retrofit with Kotlin Serialization; base URL in `NetworkModule`; `AuthInterceptor` for auth header. API interfaces can live in core-network or feature modules.
- **Local**: Room in core-database; entities/DAOs can live there or be referenced from features. core-model can hold shared DTOs/entities.
- **Caching**: Not explicitly implemented yet; can be added in repositories (e.g. Room first, then API).

---

## Dependency Injection

- **Hilt** everywhere: `@HiltAndroidApp` on `LapkaApplication`, `@AndroidEntryPoint` on `MainActivity`.
- **Modules**: `NetworkModule`, `DispatchersModule` (base), `LoginModule` (binds `LoginRepository` → `DefaultLoginRepository`). Provided as `@Singleton` or component-scoped.
- **ViewModels**: `@HiltViewModel` + `@Inject constructor` (e.g. `LoginViewModel`). In Compose, use `hiltViewModel()` where needed.
- **Scopes**: SingletonComponent for app-wide; ViewModelComponent for ViewModels via `@HiltViewModel`.

---

## Networking

- **Retrofit** + **OkHttp**; **Kotlin Serialization** (`Json`) for JSON. Configured in `core-network` `NetworkModule`: OkHttp (timeouts, `AuthInterceptor`, logging), Retrofit with `json.asConverterFactory`.
- **Auth**: `AuthInterceptor` adds auth header; token source can be DataStore or repository. Errors can be mapped to `DataError.Network`.
- **Calls**: UseCases or repositories call Retrofit services on IO dispatcher; results wrapped in `Result.Success` / `Result.Error`.

---

## Folder Structure (Key Packages)

- **app**: `com.lapka.app` — MainActivity, LapkaApplication, LapkaNavHost, MainScreen, PlaceholderScreens.
- **base**: `com.lapka.base` — mvi (BaseViewModel, UiState/Intent/Effect), result (Result, DataError), usecase (BaseUseCase), dispatchers (DispatcherProvider, DispatchersModule).
- **core-navigation**: `com.lapka.core.navigation` — NavRoutes, NavigationDestination (LoginDestination, MainDestination, etc.).
- **core-network**: `com.lapka.core.network` — di (NetworkModule), interceptor (AuthInterceptor).
- **core-ui**: `com.lapka.core.ui` — theme (Color, Type, Theme), res/values (dimens, colors, strings).
- **feature-login**: `com.lapka.feature.login` — presentation (LoginContract, LoginViewModel, OnboardingScreen, view), domain (usecase, repository), data (DefaultLoginRepository), di (LoginModule).
- **feature-feed**: `com.lapka.feature.feed.presentation` — screen (FeedScreen), view (AnimalCard, LapkaBottomNavigation, etc.).
- **feature-animal**: `com.lapka.feature.animal.presentation` — AnimalDetailScreen, ReportAnimalScreen.

---

## Key Components

- **LapkaApplication** — `@HiltAndroidApp`; custom uncaught exception handler.
- **MainActivity** — `@AndroidEntryPoint`, `setContent { LapkaTheme { LapkaNavHost(...) } }`.
- **BaseViewModel** — MVI base: StateFlow state, Channel effects, `onIntent()`, `updateState()`, `sendEffect()`.
- **LoginViewModel** — MVI for login; uses `LoginUseCase`; emits `NavigateToFeed` / `ShowError`.
- **LoginUseCase** — `BaseUseCase<Params, Result<Unit, DataError.Network>>`; delegates to `LoginRepository`.
- **LoginRepository** — interface `login(email, pass)`; `DefaultLoginRepository` stub returns Success.
- **NavRoutes** — constants and `animalDetail(id)`; single source of route strings.
- **NavigationDestination** — sealed types (LoginDestination, MainDestination, etc.) for type-safe navigation arguments.

---

## Coding Conventions

- **Kotlin-first**; Compose for all UI.
- **MVI** for features with non-trivial state (State/Intent/Effect contracts in `*Contract.kt` or alongside ViewModel).
- **Result** for use case/repository outcomes; `DataError` for error taxonomy.
- **Resources**: Colors and dimensions in `core-ui` `res/values`; use `colorResource`/`dimensionResource` and `R` from core-ui in features.
- **Navigation**: Routes only from `NavRoutes`; navigation targets from `NavigationDestination`.
- **DI**: Constructor injection; interfaces for repositories; Hilt modules in `di` package.
- **Naming**: Screens `*Screen`; ViewModels `*ViewModel`; UseCases `*UseCase`; Repositories `*Repository`; state/intent/effect in `*Contract` or next to ViewModel.

---

## Development Workflow

1. **New feature**: Add or use a feature module; depend on base, core-ui, core-navigation; add route in `NavRoutes` and `LapkaNavHost` if needed.
2. **New screen**: Add Composable in the right feature; use `NavHost.composable()` and optional ViewModel (with MVI if needed).
3. **New use case**: Add in feature `domain.usecase`, inject repository; call from ViewModel on IO.
4. **New repository**: Interface in `domain.repository`, impl in `data`, bind in feature `di` module.
5. **Resources**: Add strings/colors/dimens in core-ui; reference via `com.lapka.core.ui.R` in features.
6. **Build**: `./gradlew assembleDebug`; run from Android Studio on device/emulator.

---

## Build System

- **Root** `build.gradle.kts`: plugins (androidApplication, androidLibrary, kotlinAndroid, kotlinSerialization, hilt, composeCompiler) applied false; subprojects set compileSdk 35, minSdk 26, targetSdk 34, JVM 17.
- **Version catalog**: `gradle/libs.versions.toml` — agp, kotlin, compose BOM, hilt, retrofit, room, etc.
- **App** depends on base, core-*, all feature modules; applies application + Hilt + Compose; has Retrofit/Gson and OkHttp explicitly.
- **Features** depend on base, core-ui, core-navigation; feature-login adds core-network and Hilt.

---

## Testing

- **JUnit runner** set in defaultConfig; base and app reference it. No test source sets were inspected; tests can live under `src/test` and `src/androidTest` per module. Conventions: unit tests for ViewModels/UseCases; UI tests for critical flows with Compose testing if needed.

---

## Future Improvements

- Add **unit tests** for ViewModels, UseCases, and repository implementations.
- Add **Compose UI tests** for main flows (onboarding → feed, animal detail).
- Unify **Retrofit usage**: prefer version catalog and Kotlin Serialization everywhere; remove duplicate Gson from app if possible.
- Introduce **core-data** or **data** layer module for shared repository implementations and API services if multiple features share the same backend.
- Consider **saved state** for ViewModels (e.g. process death) and **navigation back stack** handling for deep links using `NavigationDestination`.
- Add **DataStore** or **SharedPreferences** for onboarding completed flag and auth token, consumed by AuthInterceptor and navigation start destination.
- Document **error handling** strategy (UI messages, retries) and align all features with Result + Effect patterns.
