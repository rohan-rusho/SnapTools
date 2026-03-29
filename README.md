# SnapTools 📱✨

**SnapTools** is a premium, minimal, and highly functional multi-tools application built for Android. It features a clean, light-themed UI following **Material 3** design principles, providing a collection of essential digital instruments in one lightweight package.

---

## 🎨 Design System
- **Premium Light UI**: Soft shadows, 20dp rounded cards, and a clean spacing system.
- **Color Palette**: 
  - Background: `#F2F4F7`
  - Primary Blue: `#2F6BFF`
  - Accent Orange: `#F4A261`
- **Modern Navigation**: ViewPager2 + BottomNavigationView for smooth fragment transitions.
- **Haptic Feedback**: Tactile interaction on all buttons and tool actions.

---

## 🚀 Key Features

### 1️⃣ Dashboard & Navigation
- **Dynamic Categories**: Instant access to Converters, Utilities, and Calculators.
- **Smart Counting**: Category pills show real-time tool counts.
- **Premium Banner**: Direct access to the Color Picker & Palette Generator.
- **Typing Splash Screen**: Animated logo and typewriter-style app name entrance.

### 2️⃣ Advanced Tools Grid
- **Search & Filter**: Real-time filtering of 12+ functional tools.
- **Category Chips**: Quickly toggle between All, Math, and Productivity tools.

### 3️⃣ Digital Instruments
- **Converters**: 
  - **Unit**: Multi-source conversion (Weight, Temperature, Length).
  - **Time**: Global Time Zone converter (GMT-12 to GMT+12).
  - **Currency**: USD, EUR, GBP, and more.
- **Utility**:
  - **QR Generator**: Generate real, scannable QR codes from any text or link.
  - **Stopwatch**: High-precision timer with Lap recording.
  - **Password Generator**: Secure string creator with a length slider (8-64 chars).
  - **Color Picker**: Random and manual HEX code generator with contrast-aware UI.
- **Calculators**:
  - **Percentage & Discount**: Financial logic with savings display.
  - **Tip Calculator**: Precise bill splitting logic.
  - **BMI Calculator**: Body Mass Index calculation with health categories.
- **Productivity**:
  - **Notes**: Persistent scratchpad that auto-saves to your local history.

### 4️⃣ Data & History
- **Room Database**: All notes and tool usages are locally persisted.
- **History Detail**: View full result, timestamp, and metadata for every log.
- **Smart Filters**: Filter logs by "QR Scans" or "Calculations".
- **Safety**: Clear all history with a mandatory confirmation dialog.

### 5️⃣ User Profile
- **Personalization**: Edit your user name and set a profile picture from the gallery.
- **Auto-Crop**: Profile photos are automatically cropped to a circular 1:1 ratio.
- **System Settings**: Toggle haptic feedback and view app installation stats.

---

## 🛠 Tech Stack
- **Language**: Kotlin
- **UI Framework**: XML (Material Design 3)
- **Architecture**: MVVM (Model-View-ViewModel)
- **Binding**: ViewBinding
- **Database**: Room Persistence Library
- **Libraries**:
  - `ZXing`: Professional QR code generation.
  - `Coroutines`: Asynchronous data handling.
  - `Lifecycle`: ViewModel & LiveData.

---

## 📸 UI Showcase

<p align="center">
  <img src="SS/Screenshot_20260329_121121_SnapTools.jpg" width="200" />
  <img src="SS/Screenshot_20260329_121124_SnapTools.jpg" width="200" />
  <img src="SS/Screenshot_20260329_121128_SnapTools.jpg" width="200" />
  <img src="SS/Screenshot_20260329_121131_SnapTools.jpg" width="200" />
</p>

<p align="center">
  <img src="SS/Screenshot_20260329_121142_SnapTools.jpg" width="200" />
  <img src="SS/Screenshot_20260329_121146_SnapTools.jpg" width="200" />
  <img src="SS/Screenshot_20260329_121158_SnapTools.jpg" width="200" />
  <img src="SS/Screenshot_20260329_121202_SnapTools.jpg" width="200" />
</p>

<p align="center">
  <img src="SS/Screenshot_20260329_121209_SnapTools.jpg" width="200" />
  <img src="SS/Screenshot_20260329_121214_SnapTools.jpg" width="200" />
  <img src="SS/Screenshot_20260329_121223_SnapTools.jpg" width="200" />
  <img src="SS/Screenshot_20260329_121234_SnapTools.jpg" width="200" />
</p>

<p align="center">
  <img src="SS/Screenshot_20260329_121245_SnapTools.jpg" width="200" />
  <img src="SS/Screenshot_20260329_121303_SnapTools.jpg" width="200" />
  <img src="SS/Screenshot_20260329_121321_SnapTools.jpg" width="200" />
  <img src="SS/Screenshot_20260329_121338_SnapTools.jpg" width="200" />
</p>

<p align="center">
  <img src="SS/Screenshot_20260329_121345_SnapTools.jpg" width="200" />
  <img src="SS/Screenshot_20260329_121348_SnapTools.jpg" width="200" />
  <img src="SS/Screenshot_20260329_121354_SnapTools.jpg" width="200" />
  <img src="SS/Screenshot_20260329_121359_SnapTools.jpg" width="200" />
</p>

---

## 🏗 Installation
1. Clone the repository.
2. Open in **Android Studio (Ladybug or newer)**.
3. Sync Project with Gradle Files.
4. Run on an Emulator or Physical Device (API 26+).

---

**SnapTools** — *Precision in your pocket.*
