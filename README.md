# Mahila-Shakti Unnati 🪷
**Digital Micro-Finance Manager for Women's Self-Help Groups**

---

## Quick Start in Android Studio

### Prerequisites
| Tool | Version |
|------|---------|
| Android Studio | Hedgehog (2023.1.1) or newer |
| JDK | 17 (bundled with Android Studio) |
| Android SDK | API 26+ (min) / API 35 (target) |
| Gradle | 8.9 (auto-downloaded by wrapper) |

### Steps
1. **Open** Android Studio → `File > Open` → select the `MahilaShaktiUnnati` folder
2. Wait for **Gradle sync** to complete (downloads ~300MB on first run)
3. Connect a device or start an emulator (API 26+)
4. Press **▶ Run** (`Shift+F10`)

The app seeds 5 demo members with savings history and one active loan on first launch.

---

## Project Structure

```
app/src/main/java/com/mahila/shakti/
├── MahilaShaktiApp.kt          # @HiltAndroidApp entry point
├── MainActivity.kt             # Single activity host
│
├── data/
│   ├── DatabaseModule.kt       # Hilt DI bindings
│   ├── local/
│   │   ├── AppDatabase.kt      # Room DB + seed data
│   │   ├── dao/                # MemberDao, SavingsDao, LoanDao
│   │   └── entity/             # Room @Entity classes
│   └── repository/
│       └── Repositories.kt     # MemberRepo, SavingsRepo, LoanRepo
│
├── domain/
│   └── model/
│       └── Models.kt           # Pure Kotlin domain models
│
├── ui/
│   ├── navigation/
│   │   └── NavHost.kt          # Compose Navigation graph
│   ├── theme/                  # Material3 color, typography
│   └── screens/
│       ├── onboarding/         # 3-page animated intro
│       ├── dashboard/          # Summary + WhatsApp share
│       ├── members/            # List, Detail, Add/Edit
│       ├── savings/            # Weekly entry with toggles
│       └── loans/              # List (filter chips) + Add form
│
└── util/
    └── Utils.kt                # InterestCalculator, Formatter, Validator
```

---

## Architecture

```
UI (Compose) → ViewModel (StateFlow) → Repository → Room DAO → SQLite
```

- **MVVM** with Kotlin StateFlow + `collectAsState()`
- **Hilt** for dependency injection (zero manual wiring)
- **Room** with FK constraints and reactive Flow queries
- **Offline-first**: all features work without internet
- **Single Activity**: Compose Navigation manages the back stack

---

## Key Features

| Feature | Implementation |
|---------|---------------|
| Onboarding | 3-page animated intro with page indicators |
| Dashboard | Live capital card, active loan progress bars |
| Member Directory | Search/filter with debounce, avatar initials |
| Savings Entry | Per-member toggle (Paid/Pending), batch save |
| Loan Guard | Blocks new loan if active loan exists |
| Interest Calculator | Simple Interest: (P × R × T) / 100 |
| Live Preview | Real-time calculation as you type loan details |
| WhatsApp Share | Android Intent — works offline |

---

## Phase Roadmap

### Phase 1 — MVP ✅ (this ZIP)
- Core screens with Room persistence
- Hilt DI, MVVM, Compose Navigation
- Seed data, loan guard, interest calculator

### Phase 2 — Enhanced UX
- [ ] Photo capture for member profiles (CameraX)
- [ ] Savings history per member with date grouping
- [ ] Repayment recording UI on loan detail screen
- [ ] Dark mode polish + dynamic color (Android 12+)
- [ ] Export PDF summary (iText or Apache PDFBox)

### Phase 3 — Production
- [ ] Biometric app lock (BiometricPrompt)
- [ ] Room database backup to Google Drive
- [ ] Espresso UI test suite
- [ ] GitHub Actions CI (lint + test)
- [ ] Play Store release build + signing

---

## Running Tests

```bash
# Unit tests (JVM — no device needed)
./gradlew test

# Instrumented tests (device/emulator required)
./gradlew connectedAndroidTest
```

---

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Kotlin 2.0 |
| UI | Jetpack Compose + Material 3 |
| Architecture | MVVM + Clean Repositories |
| DI | Hilt 2.52 |
| Database | Room 2.6 |
| Async | Kotlin Coroutines + Flow |
| Navigation | Compose Navigation 2.8 |
| Build | Gradle 8.9 + Version Catalogs |
