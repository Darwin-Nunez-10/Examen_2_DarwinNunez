# Panini Tickets

Mobile proof of concept (PoC) for managing **internal support tickets** related to the distribution of the official **FIFA World Cup 2026** sticker album (providers, inventory, distribution and logistics).

The app centralizes the registration and tracking of incidents that today are handled through email, spreadsheets and informal messages, reducing loss of follow-up and duplicate requests.

## General Overview

Native Android app built with **Jetpack Compose**, using an **MVVM** architecture with a layered structure (domain / data / ui). It has no backend: it works with **realistic mock data**, but the entire networking layer (Retrofit, DTOs, contracts) is left ready for a future integration without reorganizing the project.

Features:

- Simulated authentication (login).
- Ticket list with `LazyColumn` (title, priority, status, provider, category and creation date).
- Ticket detail.
- Ticket creation.
- **Status** and **priority** updates.
- **Reactive**, event-based UI updates.
- **Feature Flags** to enable/disable functionality.

## Technologies

- **Kotlin** + **Jetpack Compose** (Material 3)
- **MVVM** with `ViewModel` + `StateFlow` + `UiState`
- **Navigation Compose**
- **Kotlin Coroutines / Flow** (reactive communication)
- **Retrofit + Gson + OkHttp logging** (networking layer prepared)
- **Manual** dependency injection (no Hilt, matching the scope of a PoC)

## Repository Structure

```
/app          Android project (Jetpack Compose)
/contracts    API Contracts in YAML format (tickets-api.yaml)
/docs         Technical documentation and architecture decisions
/video        Link to the demo video
README.md
```

### Android module organization (`/app`)

```
com.moviles.paninitickets/
  core/         Constants, UI strings and Feature Flags
  data/
    mock/       Simulated data (MockTicketDataSource)
    remote/     Retrofit, ApiService, DTOs (prepared for backend)
    repository/ TicketRepository (single reactive source of truth)
  domain/model/ Domain models (Ticket, Priority, TicketStatus, TicketCategory)
  di/           AppContainer (manual injection)
  navigation/   Routes and NavHost
  ui/           Screens (login, list, detail, create), components and theme
```

## How to Run

1. Open the **`/app`** folder as a project in **Android Studio** (Koala/Ladybug or newer).
2. Wait for the Gradle sync (the `local.properties` with the SDK path is generated automatically).
3. Select an emulator or device (minimum **Android 7.0 / API 24**).
4. Press **Run ▶**.

Credentials: since authentication is simulated, any non-empty email and password will grant access.

## Technical Notes for Other Developers

- **Single reactive source of truth:** `TicketRepository` exposes a `StateFlow<List<Ticket>>` that acts as an event bus. Creating a ticket or changing its priority/status emits a new list, and all subscribed screens update automatically (no manual refresh). The list is always sorted by descending priority (High → Medium → Low).
- **Backend-ready:** to migrate to a real API, `TicketRepository` only needs to use `TicketApiService` (already defined) instead of `MockTicketDataSource`. The DTOs and the `toDomain()/toDto()` mappers isolate the network from the domain, so ViewModels and UI remain unchanged.
- **API Contracts:** the integration contract lives in [`/contracts/tickets-api.yaml`](contracts/tickets-api.yaml) (OpenAPI 3.0) and is consistent with `TicketApiService` and the DTOs.
- **Feature Flags:** centralized in `core/FeatureFlags.kt` (`ENABLE_CREATE_TICKET`, `ENABLE_PRIORITY_UPDATE`).
- **Priorities:** Low, Medium, High. **Statuses:** Open, In progress, Resolved, Closed.
