# Rick & Morty

An Android app for browsing characters from the [Rick and Morty API](https://rickandmortyapi.com/documentation), with a paginated character list, offline cache, and a character details screen including the episodes each character appears in.

📦 **[Download the APK](https://github.com/hussaintt/rick-and-morty/releases/latest/download/rick-and-morty.apk)** (debug build, ready to install)

## Screenshots

| Characters List | Character Details + Episodes | Status Filter |
|---|---|---|
| ![Characters list](screenshots/characters_list.png) | ![Character details](screenshots/character_details.png) | ![Status filter](screenshots/status_filter.png) |

## Setup

### Requirements

- Android Studio Otter (2025.2.1) or newer (project uses AGP 9.2.1)
- JDK 17+ (to run Gradle; the project compiles with Java 11 compatibility)
- Android SDK 36 installed
- No API key needed — the Rick and Morty API is public

### Versions

| | |
|---|---|
| Kotlin | 2.2.10 |
| AGP | 9.2.1 |
| Compile SDK | 36 |
| Target SDK | 36 |
| Min SDK | 26 |

### Build & Run

```bash
# build
./gradlew assembleDebug

# install on a connected device/emulator
./gradlew installDebug

# run unit tests
./gradlew testDebugUnitTest
```

Or open the project in Android Studio and press Run.

## Architecture

The app follows **Clean Architecture** with an **MVI** presentation layer.

```
app/src/main/java/com/hussaintt55/rickmorty/
├── core/network/          # Retrofit client, Resource wrapper, safeApiCall
├── data/
│   ├── local/             # Room database, DAO, CharacterEntity
│   ├── remote/            # ApiService, CharacterRemoteMediator, DTOs
│   ├── mapper/            # DTO / entity → domain mappers
│   └── repo/              # Repository implementation
├── domain/
│   ├── model/             # Domain models (Character, Episode, Location)
│   ├── repository/        # Repository interface
│   └── use_case/          # Use cases
├── di/                    # Hilt module
├── presentation/
│   ├── characters_list/   # List screen: Screen, ViewModel, Intent/UiState
│   ├── character_details/ # Details screen: Screen, ViewModel, Intent/UiState
│   └── components/        # Reusable composables (CharacterCard, EpisodeItem, ...)
└── ui/theme/
```

### Data flow

**Characters list** — Paging 3 with a `RemoteMediator` backed by Room:

```
API (page N) → RemoteMediator → Room (single source of truth) → PagingSource
    → Repository (Entity → Domain) → GetCharactersUseCase → ViewModel → Compose
```

The repository maps Room entities to domain models inside the paging stream, so the presentation layer only ever sees domain `Character` objects — never DTOs or entities.

Room acts as the offline cache: previously loaded pages are shown instantly (and without network), duplicates are prevented by the entity's primary key, and pull-to-refresh clears and reloads the table in one transaction.

**Character details** — MVI: the screen sends `Load`/`Retry` intents, the ViewModel emits a single `UiState` (Loading / Success / Error). On success it lazily enriches the state with two follow-up calls:
1. Full location info from `/location/{id}`
2. Episodes in **one batched request** (`/episode/1,2,3,...`) instead of one request per episode URL

### Dependency Injection

Hilt with a single `SingletonComponent` module providing the Retrofit `ApiService`, Room database, the Paging 3 `Pager`, and the repository. ViewModels are injected via `@HiltViewModel`.

### Error handling

All network calls go through `safeApiCall`, which maps failures to a `Resource.Error` with a user-friendly message: timeouts and no-internet (`IOException`), HTTP errors (`HttpException`, with status code), malformed responses (`SerializationException`), and a catch-all for unexpected errors. The list screen additionally surfaces Paging `LoadState` errors with a Retry button.

## Testing

24 unit tests (`./gradlew testDebugUnitTest`) covering:

- **Repository** (`MainRepoImplTest`) — paged entity→domain mapping (via `paging-testing`'s `asSnapshot()`), DTO→domain mapping, error mapping (no internet / HTTP code / parsing), and the episode batching strategy (no call for empty ids, single endpoint for one id, one batched call for many)
- **Use cases** (`UseCasesTest`) — delegation to the repository, including the paged characters stream
- **CharacterDetailsViewModel** — success/error states, location merge, episode loading/error, retry
- **CharactersViewModel** — status filtering over the domain paging stream, verified over a fake `PagingSource` with `asSnapshot()`

## Assumptions

- Character details are always fetched fresh from the network so status/location are up to date; the Room cache backs the paginated list.
- The episode endpoint returns a JSON **object** for one id and an **array** for multiple ids — the repository handles both shapes.
- Character ids are sequential and the API serves fixed 20-item pages; the `RemoteMediator` derives the next page key from the last cached id.
- The status filter is applied client-side on cached pages, not via the API's `?status=` query param.

---

Note: the unit tests in this project were generated with AI assistance (Claude Opus 4.8).
