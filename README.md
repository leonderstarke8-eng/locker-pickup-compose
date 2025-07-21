# Jetpack compose ui for the locker bank

A small Compose app that walks a recipient through pick, check and result, with the state held in one ViewModel.

## When to use this

- Opens the right locker for the person it was sent to, without a code.
- You want everything on the phone, with no server round trip
- You are happy to read and change about a dozen small Kotlin files

## When not to

- You need to check ID documents as well. Use https://github.com/faceonlive/idv-agent instead.
- You need central matching across many sites. This keeps its data on one device.
- You need a security-certified product. This is example code.

## Setup

- **SDK:** The SDK is not in this repo. Get it from FaceOnLive (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and put the aar in `app/libs/`.
- **Licence:** You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`.
- **Build:** Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
- **Device:** Deploy to a phone, not an emulator.
- **Try it:** Pick a photo of someone already enrolled (enrol with the gallery project first, or add records another way).

## Under the hood

`CheckViewModel` exposes a `StateFlow<CheckState>` (Idle, Working, Passed, Failed). The Compose screen renders each state, and the engine call runs on `FaceEngine.worker`, posting back to the flow.

Uses the FaceOnLive Android SDK for detection, templates, liveness and the on-device gallery. SDK repo: https://github.com/FaceOnLive/Face-Recognition-SDK-Android
