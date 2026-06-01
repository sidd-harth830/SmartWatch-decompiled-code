# Titan Reflex 3 Smartwatch Core SDK

This directory contains the decompiled core implementation files for the **Reflex 3** smart wearable product within the Titan ecosystem. It handles communication, feature management, and command execution between the Android application and the Reflex 3 smartwatch over Bluetooth Low Energy (BLE).

## Overview

The `titan.core.products.reflex_3` package maps generalized SDK commands into device-specific byte arrays to control the Reflex 3 hardware. It parses raw byte responses back into application-level models and uses an event bus to trigger real-time actions.

## Key Components

### 1. Main Device Handler
* **`Reflex3.java`**: Implements the `TitanDevice` interface. This is the central hub for BLE communication. It routes incoming byte packets from the watch to specific command parsers and broadcasts real-time events like *Find Phone*, *Camera Trigger*, *Music Controls*, and *Call Handling*.

### 2. Command Implementations
* **`Reflex3CommandsImpl.java`**: Implements global SDK interfaces (`SDKCommandInterface`, `Goals`, `AutoHealthSettings`). Acts as a bridge, translating high-level app commands (like setting step goals, querying DND status, or enabling Auto HR) to Reflex 3-specific implementations.

### 3. Feature Discovery & Modeling
* **`R3SupportedFeaturesCommand.java`** & **`R3ExtendedFeaturesCommand.java`**: Retrieve the watch's capability bits (such as supported alarms, languages, and core features) directly from the hardware.
* **`R3SupportedFeatures.java`**: The parsed data model that stores the watch's capabilities.
* **`MainFunction.java`** & **`OtherFunction.java`**: Hold binary capabilities derived from the watch (e.g., whether the watch supports blood pressure, heart rate monitoring, weather forecasts, dial settings, etc.).

### 4. Watch Face & File Transfer
* **`R3FileTransferModeCommand.java`**: Configures the connection speed to handle fast or slow file transfers (crucial for custom watch faces or OTA updates).
* **`R3CheckFastFileTransferStatusCommand.java`**: Queries whether the watch is currently in a state ready to accept high-speed data transmission.

### 5. Binding & Pairing
* **`R3SetBindCode.java`**: Manages the binding state, confirming if the device is currently bound, unbound, or requires re-binding to the application.

## Usage

This package relies heavily on the `CommManagerKt` for dispatching BLE commands and the `EventBusFactory` for publishing real-time states (e.g., `WatchFaceItemReceiver`, `CameraStatus`). Data is primarily translated using byte manipulations (bitwise operations) derived from the Reflex 3 proprietary protocol.