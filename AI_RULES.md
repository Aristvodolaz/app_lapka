# AI Rules — Lapka Android Project

This file describes how AI coding assistants (Cursor, Claude, GPT, etc.) should write and modify code in this Android project so that changes stay consistent with the existing architecture and conventions.

---

## 1. Architecture

- **Follow MVI** for any feature that has non-trivial UI state and side effects:
  - Define `*State`, `*Intent`, `*Effect` (e.g. in a `*Contract.kt` or next to the ViewModel).
  - ViewModel extends `BaseViewModel<State, Intent, Effect>` and implements `onIntent()`.
  - UI sends intents to the ViewModel and observes `uiState` and `effect`; handle effects (e.g. navigation, toasts) in the Composable with `LaunchedEffect(effect)`.
- **Use cases** live in `domain.usecase`; they extend `BaseUseCase<P, R>` and run on `DispatcherProvider.io`. Return `Result<D, E>` (Success/Error).
- **Repositories** are interfaces in `domain.repository`; implementations in `data`. Inject interfaces; bind in Hilt modules in `di`.
- **Do not** put business logic or repository/API calls inside Composables or Activities. Keep UI stateless and driven by state from ViewModels or parent.

---

## 2. Dependency Injection (Hilt)

- Prefer **constructor injection** for all dependencies. Use `@Inject constructor` for ViewModels and `@HiltViewModel` on the class.
- **Repository**: define interface in domain, impl in data; provide via `@Binds` in a `@Module` `@InstallIn(SingletonComponent::class)` (or appropriate scope).
- **New Hilt modules** should live in the `di` package of the module they belong to (e.g. `feature.login.di`).
- Do **not** use `@AndroidEntryPoint` or Hilt in code that does not require it (e.g. pure Compose previews or standalone utilities).

---

## 3. UI (Compose)

- **All new screens** must be written in **Jetpack Compose**; do not introduce XML layouts for screens.
- Use **Material 3** and existing theme from `core-ui` (`LapkaTheme`, `MaterialTheme`). Use `colorResource` and `dimensionResource` with `com.lapka.core.ui.R` for colors and dimensions; add new values to `core-ui` `res/values` (colors.xml, dimens.xml) when needed.
- **Screens** are Composable functions named `*Screen` and accept callbacks (e.g. `onBackClick`, `onAnimalClick`) rather than NavController or other framework types when the screen is in a feature module.
- **Navigation**: use only routes from `com.lapka.core.navigation.NavRoutes`. Add new routes in `NavRoutes` and, if needed, new `NavigationDestination` types in `Routes.kt`. Register new screens in `LapkaNavHost` with `composable(route)`.
- Prefer **single responsibility** per Composable; extract reusable pieces (e.g. cards, buttons, sections) into separate `@Composable` functions in the same file or in a `view` package.

---

## 4. State and Data

- **Result type**: use `com.lapka.base.result.Result` (Success / Error) and `DataError` (Network / Local) for use case and repository results. Do not use nullable exceptions or custom sealed classes for the same purpose unless agreed.
- **Errors**: map network/DB errors to `DataError`; in ViewModel, map `Result.Error` to UI state or effects (e.g. `ShowError(message)`).
- **Coroutines**: use `viewModelScope.launch` in ViewModels; run IO work in UseCases with `withContext(dispatcherProvider.io)`. Do not use `GlobalScope` or unmanaged coroutine scope in production code.
- **Flow**: prefer `StateFlow` for UI state and `Channel`/`Flow` for one-off effects, as in `BaseViewModel`. Do not expose `MutableStateFlow` from ViewModels; expose read-only `StateFlow`.

---

## 5. Networking and Data Layer

- **API**: use Retrofit interfaces; keep base URL and OkHttp/Retrofit setup in `core-network` `NetworkModule`. Use Kotlin Serialization for JSON where possible (align with existing `Json` and converter in NetworkModule).
- **Repositories** that need the API should receive Retrofit service(s) via constructor and call them from suspend functions; handle errors and return `Result`.
- **Room**: entities and DAOs can live in `core-database` or in feature modules depending on ownership. Expose data via repositories, not DAOs, to the domain layer.

---

## 6. Naming and Packages

- **Packages**: `presentation` (UI + ViewModel + Contract), `domain` (usecase, repository interfaces), `data` (repository implementations, optional local/remote sources), `di` (Hilt modules).
- **Files**: ViewModels `*ViewModel`, UseCases `*UseCase`, Repositories `*Repository`, state/intent/effect `*Contract` or next to ViewModel. Screens `*Screen`, reusable UI `*Card`, `*Section`, etc.
- **Resources**: use `core-ui` for shared strings, colors, dimensions. Name new resources with a clear prefix (e.g. `animal_detail_*`, `feed_*`) to avoid clashes.

---

## 7. Code Quality

- Prefer **readable, simple** code; avoid over-engineering. Add short, single-line comments for non-obvious logic.
- **No hardcoded** API keys, tokens, or secrets; use build config or a secure storage mechanism.
- **Minimal diffs**: change only what is necessary for the requested feature or fix; do not refactor unrelated code unless explicitly asked.
- **Lint**: after edits, ensure there are no new lint/compile errors in the modified module and that existing conventions (imports, formatting) are preserved.

---

## 8. When Adding a New Feature Module

1. Add the module to `settings.gradle.kts` and create a `build.gradle.kts` with the correct plugins (androidLibrary, kotlin, optionally Hilt and Compose).
2. Depend on `:base`, `:core:core-ui`, `:core:core-navigation`; add `:core:core-network` or `:core:core-database` if needed.
3. Add routes in `NavRoutes` and register the screen(s) in `LapkaNavHost`.
4. Follow the package structure (presentation / domain / data / di) and MVI + UseCase + Repository pattern if the feature has stateful logic.
5. Add the feature module as a dependency of the `:app` module.

---

## 9. References

- **Architecture and module layout**: [PROJECT_CONTEXT.md](PROJECT_CONTEXT.md)
- **User-facing overview**: [README.md](README.md)

By following these rules, AI-generated code will align with the project’s architecture and stay maintainable for the team.
