 <div align="center">

  <img src="assets/image1.jpeg"
     width="100%"
     alt="Ultima Link for Windows">

  <h1>Ultima Link for Windows</h1>

  **Take control of your listening experience.**

  An independent Windows desktop companion for supported Ultima wireless earbuds, providing Bluetooth-based audio controls, equalizer customization, and device management.

  <br>

  ![Platform](https://img.shields.io/badge/Platform-Windows-0078D4?logo=windows&logoColor=white)
  ![Bluetooth](https://img.shields.io/badge/Connectivity-Bluetooth%20LE-0082FC?logo=bluetooth&logoColor=white)
  ![Python](https://img.shields.io/badge/Backend-Python-3776AB?logo=python&logoColor=white)
  ![Status](https://img.shields.io/badge/Windows%20Version-Tested-success)
  ![CLI](https://img.shields.io/badge/CLI-In%20Development-orange)

  <br>

  [Features](#features) · [Screenshots](#screenshots) · [Installation](#installation) · [Testing](#testing) · [Roadmap](#roadmap)

</div>

---

## Overview

**Ultima Link for Windows** is an independent desktop project developed to explore and provide direct control over supported Ultima wireless earbuds through Bluetooth Low Energy (BLE).

The project focuses on bringing essential earbud customization features to Windows, including active noise cancellation, transparency mode, game mode, equalizer adjustments, and device-related controls.

Rather than relying exclusively on a mobile application, Ultima Link explores communication with compatible earbuds directly from a Windows environment.

## Features

### Audio Controls

- **Active Noise Cancellation (ANC)** — Enable ANC mode on supported earbuds.
- **Transparency Mode** — Switch to transparency mode to hear surrounding sounds.
- **Normal / Off Mode** — Disable ANC and transparency processing.
- **Game Mode** — Switch between Game and Normal operating modes.

### Equalizer

- **10-Band Equalizer** — Read and customize individual frequency-band gain values.
- **Built-in Presets** — Standard, Rock, Pop, Classical, Jazz, Country, and Custom.
- **Custom EQ** — Apply personalized equalizer configurations.
- **Preset Management** — Read existing preset configurations and apply supported settings.

### Device Controls

- **Bluetooth LE Discovery** — Scan for compatible nearby earbuds.
- **Device Authentication** — Implemented JieLi authentication for supported communication.
- **Device Renaming** — Change the advertised device name.
- **Find Device** — Trigger the supported earbud finding functionality.
- **Device Information** — Read available audio settings and device information.

## Screenshots

<!-- Replace these image paths with actual application screenshots. -->

<div align="center">

  <img src="assets/image4.jpeg" width="800" alt="Ultima Link main interface">

  <p><b>Main Application Interface</b></p>

  <br>

  <img src="assets/image3.jpeg" width="800" alt="Ultima Link equalizer interface">

  <p><b>Equalizer & Audio Customization</b></p>

  <br>

  <img src="assets/image2.jpeg" width="800" alt="Ultima Link device controls">

  <p><b>Device & Listening Mode Controls</b></p>

</div>
## Technical Overview

Ultima Link uses Bluetooth Low Energy communication to interact with compatible earbuds.

The development involved examining Bluetooth communication, identifying relevant GATT services and characteristics, understanding the device communication protocol, and implementing the required authentication and control operations.

### Core Technologies

| Technology | Purpose |
|---|---|
| Python | Core backend, protocol handling, and app logic |
| PySide6 | Windows desktop UI and system tray integration |
| Bleak | Bluetooth LE scanning and GATT communication |
| GATT | Service and characteristic communication (`AE01` / `AE02`) |
| JieLi Authentication | SAFER-based challenge-response authentication |

### Communication Workflow

1. Discover nearby Bluetooth LE devices.
2. Identify the compatible earbud.
3. Establish a BLE connection.
4. Perform the required authentication.
5. Access supported device services and characteristics.
6. Read or send commands for audio and device controls.
7. Verify responses from the earbuds.

## Testing

The Windows-side Bluetooth implementation has been tested against real earbuds.

| Test | Result |
|---|---|
| BLE device discovery | Passed |
| JieLi authentication test vectors | 4/4 Passed |
| Earbud connection and communication | Tested |
| Read ANC / Transparency settings | Passed |
| ANC / Transparency / Off switching | Passed |
| Game / Normal mode switching | Passed |
| Read EQ presets | Passed |
| Custom EQ configuration | Passed |
| Device renaming | Verified |
| Find Device command | Tested |

**Authentication verification:** All four known-answer test vectors returned successful results.

**Hardware verification:** Audio mode switching and equalizer operations were tested through actual Bluetooth communication rather than offline simulation alone.

## Installation

### Requirements

- Windows 10 or Windows 11
- Python 3
- Bluetooth adapter with BLE support
- Compatible Ultima wireless earbuds

### Setup

Clone the repository:

```bash
git clone https://github.com/PRINCEZ110/ultima-link-windows.git
```

Navigate into the project:

```bash
cd ultima-link-windows
```

Install the required Python packages:

```bash
pip install PySide6 bleak
```

Turn on Windows Bluetooth and make sure your earbuds are powered on and available for pairing.

### Running the Windows App

```bash
python main.py
```

To start minimized in the Windows system tray:

```bash
python main.py --minimized
```

> The Windows GUI application (`main.py`) is the primary completed component. Detailed CLI instructions will be added when CLI development is complete.

## Project Structure

```text
ultima-link-windows/
├── main.py                # Windows GUI application entry point
├── jieli_ble.py           # JieLi RCSP BLE client library
├── auth_kat.py            # SAFER-based challenge-response authentication & KATs
├── ultima_link/           # PySide6 UI, BLE service wrapper, pages & system tray
├── assets/                # App icons, UI graphics, and README screenshots
├── scan_ble.py            # Standalone BLE device scanner
├── probe_anc.py           # Read ANC / Transparency state
├── probe_eq.py            # Read EQ presets and custom gains
├── test_controls.py       # Test ANC, Transparency, and Game mode switching
├── test_eq_set.py         # Test EQ preset / custom gain updates
└── test_find.py           # Test Find Device ring command
```

## Roadmap

```mermaid
flowchart TB
    classDef done fill:#0f5132,stroke:#198754,color:#ffffff,rx:8,ry:8
    classDef pending fill:#1f2937,stroke:#6b7280,color:#e5e7eb,stroke-dasharray: 5 5,rx:8,ry:8

    subgraph P1["Phase 1 — BLE Foundation"]
        direction LR
        A1["BLE Discovery"]:::done --> A2["RCSP Auth & Session"]:::done
    end

    subgraph P2["Phase 2 — Core Audio & Device Controls"]
        direction LR
        B1["ANC & Transparency"]:::done
        B2["Game / Normal Mode"]:::done
        B3["EQ Presets & Custom EQ"]:::done
        B4["Device Rename"]:::done
        B5["Find Device"]:::done
    end

    subgraph P3["Phase 3 — Platform Verification"]
        direction LR
        C1["Windows End-to-End Testing"]:::done
    end

    subgraph P4["Phase 4 — CLI & Public Release"]
        direction LR
        D1["CLI Implementation"]:::pending --> D2["CLI Integration & Testing"]:::pending --> D3["Docs & Release Packaging"]:::pending
    end

    P1 --> P2 --> P3 --> P4
```

### Milestone Checklist

| Phase | Milestone | Status |
| :--- | :--- | :--- |
| **1. BLE Foundation** | Bluetooth LE device discovery | ✅ Done |
| | Device communication & authentication | ✅ Done |
| **2. Device Controls** | ANC and Transparency controls | ✅ Done |
| | Game and Normal mode switching | ✅ Done |
| | Equalizer preset reading | ✅ Done |
| | Custom equalizer adjustments | ✅ Done |
| | Device renaming | ✅ Done |
| | Find Device functionality | ✅ Done |
| **3. Verification** | Windows implementation testing | ✅ Done |
| **4. CLI & Release** | CLI implementation | ⏳ Planned |
| | CLI integration and testing | ⏳ Planned |
| | Documentation and release packaging | ⏳ Planned |

## Disclaimer

Ultima Link is an independent, community-developed project and is not affiliated with, endorsed by, or officially supported by Ultima.

Ultima and related product names are trademarks of their respective owners. This project is intended for development, research, and personal device customization.

Compatibility and functionality may vary depending on the earbud model and firmware version.

## Acknowledgements

Special thanks to the open-source Bluetooth development community and the developers of tools and libraries that made Bluetooth protocol research and implementation possible.

---

<div align="center">

  **Ultima Link for Windows**

  Built independently. Tested with real hardware.

  <sub>Made for Windows · Independent community project</sub>

</div>
