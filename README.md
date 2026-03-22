# Flightscry ✈️

**Flightscry** is an Android proof-of-concept (PoC) mobile flight itinerary application built as part of the [Skyscanner Software Engineering Virtual Work Experience](https://www.theforage.com/virtual-experience/p3xGFkpdot5H8NBih/skyscanner/software-engineering-cm01) on Forage — **Task 3: Create a Mobile Flight Itinerary**.

---

## Overview

The application demonstrates a clean, user-friendly flight itinerary UI using **[Backpack](https://backpack.github.io/)**, Skyscanner's custom Android UI design library. It displays dummy data for a hypothetical user's upcoming flight, showcasing how Backpack components can be composed to create a polished mobile experience.

---

## Tech Stack

| Technology | Version | Purpose |
|---|---|---|
| Kotlin | 1.9.0 | Primary language |
| Android SDK | API 33 (Tiramisu) | Target platform |
| Backpack Android | 43.0.0 | Skyscanner UI library |
| Gradle | 8.0 | Build system |
| ConstraintLayout / LinearLayout | — | UI structure |

---

## Features

The app displays a complete flight itinerary across five information cards:

### 1. Flight Information Card
- **Flight Number:** SK 4821
- **Airline:** Skyscanner Air
- **Date:** 25 Mar 2026
- **Class:** Economy

### 2. Route Overview Card
- Visual route display: **LHR → CDG**
- Flight duration: 2h 45m
- Direct flight indicator

### 3. Departure Card
- **Airport Code:** LHR (London Heathrow Airport)
- **Departure Time:** 08:30
- Terminal: Terminal 2
- Gate: Gate B14

### 4. Arrival Card
- **Airport Code:** CDG (Paris Charles de Gaulle Airport)
- **Arrival Time:** 11:15
- Terminal: Terminal 2E
- Baggage Belt: Belt 7

### 5. Passenger Card
- Passenger Name: Alex Johnson
- Seat: 22A (Window)
- Booking Reference: SKY7X2Q

---

## Backpack Components Used

The following Backpack Android components are used in this project:

- **`BpkCardView`** — Card containers with `cornerStyle="large"` for each information section
- **`BpkText`** — All text elements with appropriate Backpack text styles:
  - `heading1` — Airport codes and main headings
  - `heading3` — Times and flight numbers
  - `bodyDefault` — Standard information labels and values
  - `label2` — Section labels
  - `caption` — Supplementary small text
- **`BpkTheme`** — Base application theme from Backpack

---

## Project Structure

```
Flightscry/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/skyscanner/flightscry/
│   │       │   └── MainActivity.kt          # Main activity
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   └── activity_main.xml    # Flight itinerary UI layout
│   │       │   └── values/
│   │       │       ├── strings.xml          # String resources
│   │       │       └── themes.xml           # App theme (BpkTheme)
│   │       └── AndroidManifest.xml
│   └── build.gradle                         # App-level Gradle config (includes Backpack dep)
├── build.gradle                             # Root Gradle config
├── settings.gradle                          # Project settings
└── README.md
```

---

## Getting Started

### Prerequisites

- [Android Studio](https://developer.android.com/studio) (Electric Eel or later recommended)
- Android SDK API 33 (Tiramisu)
- Internet connection (for Gradle dependency resolution)

### Setup & Run

1. **Clone the repository:**
   ```bash
   git clone https://github.com/afollytimi/Flightscry.git
   cd Flightscry
   ```

2. **Open in Android Studio:**
   - Launch Android Studio
   - Select **File → Open** and navigate to the cloned directory
   - Wait for Gradle sync to complete

3. **Run the application:**
   - Click the **Run** button (green arrow) in the toolbar
   - Select an emulator (API 33 recommended) or a connected physical device
   - The Flightscry app will launch displaying the flight itinerary

---

## Adding Backpack as a Dependency

The Backpack dependency is already included in `app/build.gradle`:

```groovy
dependencies {
    // Backpack Android UI Library by Skyscanner
    implementation 'net.skyscanner.backpack:backpack-android:43.0.0'
}
```

After opening the project, Android Studio will prompt you to **Sync Now** — click it to download the Backpack library.

---

## Task Requirements Fulfilled

| Requirement | Status | Details |
|---|---|---|
| Flight Information card with flight number | ✅ | SK 4821 displayed in `BpkCardView` |
| Departure card with 3-digit airport code | ✅ | LHR displayed with `bpkTextHeading1` style |
| Departure card with departure time | ✅ | 08:30 displayed |
| Arrival card with 3-digit airport code | ✅ | CDG displayed with `bpkTextHeading1` style |
| Arrival card with arrival time | ✅ | 11:15 displayed |
| Backpack `BpkCardView` with `cornerStyle="large"` | ✅ | Applied to all cards |
| Backpack `BpkText` components | ✅ | Used throughout with appropriate styles |
| Kotlin language | ✅ | `MainActivity.kt` |
| Minimum SDK API 33 | ✅ | Set in `app/build.gradle` |

---

## References

- [Backpack Android Documentation](https://backpack.github.io/components/card?platform=android)
- [Skyscanner Forage Virtual Experience](https://www.theforage.com/virtual-experience/p3xGFkpdot5H8NBih/skyscanner/software-engineering-cm01)
- [Android Developer Documentation](https://developer.android.com/docs)

---

## Author

**Timilehin Afolayan** — Skyscanner Software Engineering Virtual Work Experience, Task 3
