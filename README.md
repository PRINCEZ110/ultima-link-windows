<a id="top"></a>

<div align="center">

  <img src="assets/hero.jpg" width="100%" alt="Ultima Link for Windows">

  <br><br>

  <h1>Ultima Link for Windows</h1>

  <p><b>Take control of your listening experience.</b></p>

  <p>
    An independent Windows desktop companion for supported Ultima wireless earbuds,<br>
    delivering native Bluetooth LE audio controls, 10-band equalizer customization, and device management.<br>
    Built with the ALTMA open-source branding.
  </p>

  <p>
    <img src="https://img.shields.io/badge/Platform-Windows%2010%20%2F%2011-0078D4?style=for-the-badge&logo=windows&logoColor=white" alt="Platform">
    <img src="https://img.shields.io/badge/Connectivity-Bluetooth%20LE-0082FC?style=for-the-badge&logo=bluetooth&logoColor=white" alt="Bluetooth LE">
    <img src="https://img.shields.io/badge/Python-3.10%2B-3776AB?style=for-the-badge&logo=python&logoColor=white" alt="Python">
    <img src="https://img.shields.io/badge/UI-PySide6-41CD52?style=for-the-badge&logo=qt&logoColor=white" alt="PySide6">
    <img src="https://img.shields.io/badge/Windows%20App-Tested-198754?style=for-the-badge" alt="Status">
    <a href="https://github.com/PRINCEZ110/ultima-link-windows/releases/latest"><img src="https://img.shields.io/github/v/release/PRINCEZ110/ultima-link-windows?style=for-the-badge&label=Release&logo=github" alt="Latest release"></a>
    <img src="https://img.shields.io/badge/CLI-In%20Development-D97706?style=for-the-badge" alt="CLI">
  </p>

  <p>
    <a href="#download">Download</a> •
    <a href="#overview">Overview</a> •
    <a href="#features">Features</a> •
    <a href="#supported-devices">Supported Devices</a> •
    <a href="#screenshots">Screenshots</a> •
    <a href="#technical-overview">Technical</a> •
    <a href="#testing">Testing</a> •
    <a href="#installation">Installation</a> •
    <a href="#roadmap">Roadmap</a>
  </p>

</div>

---

## Overview

**Ultima Link for Windows** brings mobile-grade wireless earbud customization directly to your Windows desktop over **Bluetooth Low Energy (BLE)**—eliminating the need to reach for your phone while working or gaming.

Built around a reverse-engineered **JieLi RCSP** BLE implementation and a native **PySide6** desktop interface, it gives you real-time control over Active Noise Cancellation (ANC), Transparency mode, Game mode, a 10-band equalizer, key bindings, device renaming, and Find Device.

> [!NOTE]
> The **Windows GUI application** (`main.py`) and the standalone `UltimaLink.exe` are tested and ready to use on real hardware. A dedicated standalone CLI is currently in development.

---

## Download

<a href="https://github.com/PRINCEZ110/ultima-link-windows/releases/download/v1.0.2/UltimaLink.exe">
  <img src="https://img.shields.io/badge/Download-UltimaLink.exe%20v1.0.2-198754?style=for-the-badge&logo=windows&logoColor=white" alt="Download UltimaLink.exe v1.0.2">
</a>

**Direct download:** [UltimaLink.exe — v1.0.2](https://github.com/PRINCEZ110/ultima-link-windows/releases/download/v1.0.2/UltimaLink.exe) (~57.2 MB) · [Release notes](https://github.com/PRINCEZ110/ultima-link-windows/releases/tag/v1.0.2)

- Standalone **Windows 10/11 x64** application — no Python installation required.

### What's in this build
- v1.0.2 improves charging-case battery tracking: battery status is refreshed every few seconds while connected, the last reported case percentage is kept instead of dropping to `0%` when the case stops reporting, and last-known values are labelled as stale. When no case reading is available, the app shows `Case --%`.
- v1.0.1 fixes connection drops caused by running multiple copies: launching `UltimaLink.exe` again focuses the existing window, and failed first connection attempts are retried automatically.
- v1.0.0 build includes ALTMA open-source branding and real-time case charge in the top bar, My Devices card, and Device page.
- Save the file anywhere and double-click it to run. The executable is currently unsigned, so Windows SmartScreen may show a warning on first launch (**More info → Run anyway**).
- Requires a Bluetooth LE-capable adapter and compatible Ultima earbuds.
- Prefer running from source or building it yourself? See [Installation](#installation) and [Building a Standalone Executable](#building-a-standalone-executable).

---

## Features

<table>
  <tr>
    <td valign="top" width="33%">
      <h3>🎧 Audio Controls</h3>
      <ul>
        <li><b>Active Noise Cancellation (ANC)</b> — Enable noise cancellation on supported models.</li>
        <li><b>Transparency Mode</b> — Hear your surroundings clearly without removing earbuds.</li>
        <li><b>Normal / Off Mode</b> — Disable ANC and transparency processing.</li>
        <li><b>Game Mode</b> — Toggle low-latency Game mode vs. Normal mode.</li>
      </ul>
    </td>
    <td valign="top" width="33%">
      <h3>🎚️ 10-Band Equalizer</h3>
      <ul>
        <li><b>10-Band Precision</b> — Read and tune individual frequency bands (<code>31 Hz</code> – <code>13 kHz</code>).</li>
        <li><b>Built-in Presets</b> — Standard, Rock, Pop, Classical, Jazz, Country, and Custom.</li>
        <li><b>Custom EQ</b> — Apply and persist personalized sound curves.</li>
        <li><b>Preset Management</b> — Read device presets and switch profiles seamlessly.</li>
      </ul>
    </td>
    <td valign="top" width="33%">
      <h3>📡 Device Management</h3>
      <ul>
        <li><b>BLE Discovery</b> — Scan and identify nearby compatible Ultima earbuds.</li>
        <li><b>JieLi Authentication</b> — Mutual challenge-response auth over GATT.</li>
        <li><b>Saved Devices</b> — Remember paired earbuds, reconnect automatically, and switch from My Devices.</li>
        <li><b>Device Renaming</b> — Customize the advertised Bluetooth device name.</li>
        <li><b>Find Device</b> — Ring earbuds remotely to locate them.</li>
        <li><b>Device Telemetry</b> — Read battery status, firmware info, and capabilities.</li>
        <li><b>Multi-Model Catalog</b> — Recognize supported Ultima models with product artwork.</li>
      </ul>
    </td>
  </tr>
</table>

---

## Supported Devices

Ultima Link for Windows supports Ultima audio devices powered by the **JieLi (RCSP) BLE chipset**:

<table>
  <tr>
    <td align="center" width="180">
      <img src="assets/devices/ultima_boom_141.png" width="110" alt="Ultima Boom 141 ANC"><br>
      <b>Ultima Boom 141 ANC</b><br>
      <sub>TWS • ANC • ✅ Verified</sub>
    </td>
    <td align="center" width="180">
      <img src="assets/devices/ultima_prime_1.png" width="110" alt="Ultima Prime 1.0 ANC"><br>
      <b>Ultima Prime 1.0 ANC</b><br>
      <sub>TWS • ANC</sub>
    </td>
    <td align="center" width="180">
      <img src="assets/devices/ultima_boom_181.png" width="110" alt="Ultima Boom 181"><br>
      <b>Ultima Boom 181</b><br>
      <sub>TWS • ANC</sub>
    </td>
    <td align="center" width="180">
      <img src="assets/devices/ultima_boom_311.png" width="110" alt="Ultima Boom 311"><br>
      <b>Ultima Boom 311</b><br>
      <sub>TWS • EQ &amp; Keys</sub>
    </td>
    <td align="center" width="180">
      <img src="assets/devices/ultima_boom_x1.png" width="110" alt="Ultima Boom X1"><br>
      <b>Ultima Boom X1</b><br>
      <sub>TWS • EQ &amp; Keys</sub>
    </td>
  </tr>
  <tr>
    <td align="center" width="180">
      <img src="assets/devices/ultima_n1.png" width="110" alt="Ultima N1"><br>
      <b>N1</b><br>
      <sub>TWS • EQ &amp; Keys</sub>
    </td>
    <td align="center" width="180">
      <img src="assets/devices/ultima_x2.png" width="110" alt="Ultima x2"><br>
      <b>x2</b><br>
      <sub>TWS • ANC</sub>
    </td>
    <td align="center" width="180">
      <img src="assets/devices/ultima_ak.png" width="110" alt="Ultima AK"><br>
      <b>AK</b><br>
      <sub>TWS • EQ &amp; Keys</sub>
    </td>
    <td align="center" width="180">
      <img src="assets/devices/ultima_hnc69mb.png" width="110" alt="HNC69MB"><br>
      <b>HNC69MB</b><br>
      <sub>Headphones • EQ &amp; Keys</sub>
    </td>
    <td align="center" width="180">
      <img src="assets/devices/ultima_melody.png" width="110" alt="Melody"><br>
      <b>Melody</b><br>
      <sub>Speaker • EQ &amp; Keys</sub>
    </td>
  </tr>
</table>

> [!IMPORTANT]
> Models using a non-JieLi chipset (`DeviceChip.BT` in the mobile app—such as **Boom 211**, **XH-68B ANC**, **YT06 Pro**, and **Mega 7**) use a different Bluetooth protocol and are not currently supported by the JieLi RCSP backend.

---

## Screenshots

<div align="center">
  <img src="assets/image4.jpeg" width="840" alt="Ultima Link main interface">
  <p><b>Main Application Interface</b></p>
</div>

<table align="center">
  <tr>
    <td align="center" width="50%">
      <img src="assets/image3.jpeg" width="410" alt="Ultima Link equalizer interface"><br>
      <b>Equalizer &amp; Audio Customization</b>
    </td>
    <td align="center" width="50%">
      <img src="assets/image2.jpeg" width="410" alt="Ultima Link device controls"><br>
      <b>Device &amp; Listening Mode Controls</b>
    </td>
  </tr>
</table>

---

## Technical Overview

Ultima Link communicates directly with compatible earbuds over **Bluetooth Low Energy (BLE)** using JieLi's RCSP framing protocol and mutual challenge-response authentication.

### Core Technologies

| Technology | Role |
| :--- | :--- |
| **Python** | Core backend, RCSP protocol handling, and app orchestration |
| **PySide6** | Native Windows desktop UI and system tray integration |
| **Bleak** | Asynchronous Windows BLE scanning and GATT communication |
| **GATT (`AE01` / `AE02`)** | Write and notification characteristics for RCSP command frames |
| **JieLi Auth (`auth_kat.py`)** | SAFER-based 17-byte mutual challenge-response authentication |

### Communication Workflow

1. **Discover** nearby BLE devices advertising `0000ae00` or matching Ultima device names.
2. **Connect** to the target earbud over GATT and subscribe to `AE02` notifications.
3. **Authenticate** via JieLi's mutual challenge-response handshake on `AE01`.
4. **Query State** for battery, listening modes, work mode, EQ presets, and device info TLVs.
5. **Apply Controls** and verify acknowledgments (`status=0`) directly from the hardware.

---

## Testing

All core Bluetooth, authentication, and control operations have been verified against physical hardware (**Ultima Boom 141 ANC**):

| Test Case | Scope | Result |
| :--- | :--- | :---: |
| BLE device discovery | Live scan (`scan_ble.py`) | ✅ Passed |
| JieLi authentication vectors | 4/4 known-answer tests (`auth_kat.py`) | ✅ Passed |
| Earbud connection & RCSP session | Live GATT + auth handshake | ✅ Passed |
| Read ANC / Transparency settings | Voice mode TLV query (`probe_anc.py`) | ✅ Passed |
| ANC / Transparency / Off switching | Hardware state cycle (`test_controls.py`) | ✅ Passed |
| Game / Normal mode switching | Low-latency toggle (`test_controls.py`) | ✅ Passed |
| Read EQ presets | 7 presets + 10-band frequencies (`probe_eq.py`) | ✅ Passed |
| Custom EQ configuration | Set & restore 10-band gains (`test_eq_set.py`) | ✅ Passed |
| Device renaming | BLE advertising rename + reboot (`ble_apply.py`) | ✅ Verified |
| Find Device command | Start & stop alert (`test_find.py`) | ✅ Tested |
| Windows GUI hardware smoke test | Connect, scan, sound controls, EQ, keys, Find, disconnect, reconnect | ✅ Passed |
| Rename & reboot round-trip | Rename → reboot → reconnect → restore with EQ, voice, and keys intact | ✅ Passed |
| Packaged executable | `UltimaLink.exe` launch, UI render, BLE auto-connect, config persistence | ✅ Passed |
| Single-instance guard | Tray hide → launch second copy → second exits, existing window restored, one BLE session kept | ✅ Passed |
| Case battery tracking | Live update, last-known cache fallback, stale label, and unavailable `--%` state | ✅ Passed |

---

## Installation

### Option 1 — Download the Prebuilt App

1. Download [`UltimaLink.exe` v1.0.2](https://github.com/PRINCEZ110/ultima-link-windows/releases/download/v1.0.2/UltimaLink.exe) (~57 MB).
2. Double-click the file to launch the app — Python is **not** required.
3. Enable Bluetooth on Windows and make sure your earbuds are powered on and out of the charging case.
4. Already using an older version? Replace the old `UltimaLink.exe` with this download and run only the new copy.

### Option 2 — Run from Source

#### Requirements

- **OS:** Windows 10 or Windows 11
- **Runtime:** Python 3.10+ (tested with Python 3.15)
- **Hardware:** Bluetooth adapter with BLE support & compatible Ultima earbuds

#### Setup

1. **Clone the repository:**
   ```bash
   git clone https://github.com/PRINCEZ110/ultima-link-windows.git
   cd ultima-link-windows
   ```

2. **Install dependencies:**
   ```bash
   pip install -r requirements.txt
   ```

3. **Enable Bluetooth** on Windows and ensure your earbuds are powered on and out of the charging case.

#### Running the Windows App

```bat
run.bat
```

Or launch with Python:

```bat
python main.py
```

To launch minimized directly into the Windows system tray:

```bat
python main.py --minimized
```

### Building a Standalone Executable

Install the build dependencies and run the build script:

```powershell
pip install -r requirements-dev.txt
powershell -ExecutionPolicy Bypass -File .\build.ps1
```

The script uses PyInstaller to produce a single self-contained `dist\UltimaLink.exe` with the runtime assets bundled. Python is not required on machines running the built executable.

<details>
<summary><b>Standalone Probe &amp; Test Scripts</b> (for protocol testing without the GUI)</summary>

| Command | Description |
| :--- | :--- |
| `python auth_kat.py` | Run offline JieLi auth known-answer self-tests |
| `python scan_ble.py` | Scan nearby BLE devices for 8 seconds |
| `python probe_anc.py` | Read supported and active ANC / Transparency modes |
| `python probe_eq.py` | Read active EQ mode, frequencies, and presets |
| `python test_controls.py` | Cycle ANC / Transparency / Off and Game / Normal modes |
| `python test_eq_set.py` | Test setting Standard EQ and restoring Custom EQ |
| `python test_find.py` | Trigger Find Device alert briefly, then stop it |

</details>

---

## Project Structure

```text
ultima-link-windows/
├── main.py                # Windows GUI application entry point
├── jieli_ble.py           # JieLi RCSP BLE client library
├── auth_kat.py            # SAFER-based challenge-response auth & KATs
├── ultima_link/           # PySide6 UI, BLE service wrapper, pages & system tray
├── assets/
│   ├── devices/           # Transparent PNG product renders for supported models
│   └── ...                # App icons, UI graphics, and README screenshots
├── tools/
│   └── build_assets.py    # Regenerates app artwork and UI assets
├── requirements.txt       # Runtime dependencies
├── requirements-dev.txt   # Packaging dependencies (PyInstaller)
├── run.bat                # One-click launcher for running from source
├── build.ps1              # Builds the standalone Windows executable
├── scan_ble.py            # Standalone BLE device scanner
├── probe_anc.py           # Read ANC / Transparency state
├── probe_eq.py            # Read EQ presets and custom gains
├── test_controls.py       # Test ANC, Transparency, and Game mode switching
├── test_eq_set.py         # Test EQ preset / custom gain updates
└── test_find.py           # Test Find Device ring command
```

---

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
        D1["CLI Implementation"]:::pending --> D2["CLI Integration & Testing"]:::pending
        D3["Windows App Packaging & v1.0.2 Release"]:::done
        D4["README Download Links & Build Docs"]:::done
    end

    P1 --> P2 --> P3 --> P4
```

### Milestone Checklist

| Phase | Milestone | Status |
| :--- | :--- | :---: |
| **1. BLE Foundation** | Bluetooth LE device discovery | ✅ Done |
| | Device communication & authentication | ✅ Done |
| **2. Device Controls** | ANC and Transparency controls | ✅ Done |
| | Game and Normal mode switching | ✅ Done |
| | Equalizer preset reading | ✅ Done |
| | Custom equalizer adjustments | ✅ Done |
| | Device renaming | ✅ Done |
| | Find Device functionality | ✅ Done |
| **3. Verification** | Windows implementation testing | ✅ Done |
| **4. CLI & Release** | Windows app packaging and v1.0.2 release | ✅ Done |
| | README download links and build documentation | ✅ Done |
| | CLI implementation | ⏳ Planned |
| | CLI integration and testing | ⏳ Planned |

---

## Disclaimer

Ultima Link for Windows is an independent, community-developed project and is **not** affiliated with, endorsed by, or officially supported by Ultima. All product names, logos, and trademarks belong to their respective owners. Compatibility and available features may vary depending on earbud model and firmware version.

## Acknowledgements

Special thanks to the open-source Bluetooth development community and the maintainers of `bleak` and `PySide6` for making cross-platform BLE tooling and desktop UI development possible.

---

<div align="center">
  <b>Ultima Link for Windows</b><br>
  <sub>Built independently • Tested with real hardware • <a href="#top">Back to top ↑</a></sub>
</div>
