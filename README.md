# Babymomo v2

An offline-first AI companion for Android. Flutter for the interface, llama.cpp and LiteRT on the device for inference, a local Stable Diffusion runtime for image generation, and a memory and agent layer underneath. It is the first consumer app built on the MOMO framework.

Latest builds: https://github.com/hamza140202/babymomo-v2/releases

## What it is

Babymomo is a mobile AI companion that runs its models on the phone instead of in a cloud. `applicationId` is `com.momoai.babymomo`, the app version is `2.1.0+66`, and the package name is `babymomo`. Chat, image generation, a model manager and a memory system all run locally; cloud providers are there as an option, not a requirement.

## The stack

- **Interface**: Flutter 3.x with GetX, Hive CE for local storage, Dio for networking.
- **Native Android**: Kotlin, C++17, JNI, and Pigeon-generated channels (`pigeons/*.dart`) for the inference, image generation, device and security APIs.
- **Inference**: llama.cpp for GGUF models (Vulkan, mmap loading, token streaming) and LiteRT-LM for lower-RAM devices.
- **Image generation**: a local stable-diffusion.cpp runtime, built for arm64.
- **Cloud, optional**: OpenAI, Anthropic, Gemini, OpenRouter, Kimi, NVIDIA NIM.
- **Core modules** in `lib/momo_core/`: inference, runtime, agent, memory, multimodal, download, security, storage, plugin, device, bridge.

## What is in the app

`lib/features/` holds the screens: onboarding, home, chat, studio, image generation, the model hub, the lounge, and settings. The shell and splash sit above them.

## Repo layout

```
lib/                 Dart: features and momo_core
android/             Android host project, NDK r27, Kotlin + JNI
pigeons/             Pigeon API definitions for the native bridges
sd_native/           local stable-diffusion.cpp server and build files
assets/              branding, fonts, images, animations
docs/                architecture, inference, native bridge and CI specs
PLAN.md TECHSTACK.md the framework plan and the stack it settled on
worklog.md handover.md  build-by-build notes from the sessions that built it
```

There is a second, older copy of the Flutter project in `babymomo-v2/` inside the repo: 76 Dart files against 85 at the root. The CI workflow builds the root. The nested folder is history, not the app.

## Build it

```bash
flutter pub get
flutter build apk --release        # or: flutter build appbundle --release
```

`.github/workflows/android_release.yml` does this on every push to `main` and on `v*` tags, on Flutter 3.47.1, JDK 17 and NDK r27b. It refuses to build a release without the signing key: `BABYMOMO_KEYSTORE_B64`, `BABYMOMO_STORE_PASSWORD`, `BABYMOMO_KEY_ALIAS` and `BABYMOMO_KEY_PASSWORD` have to be set as repository secrets.

## Install it

Download an APK from the releases page and sideload it. Builds 52 and 53 carry `babymomo-buildNN.apk`; build 54 has release notes but no APK attached, and the `v1.0.0-build-*` releases carry two assets each.

## The models are not in this repo

No model weights are committed. The model hub downloads GGUF models to the device, and the image runtime pulls Stable Diffusion checkpoints and its native `.so` from Hugging Face URLs in `lib/features/model_hub/` and `lib/features/image_gen/sd_models/`. Expect the first run on a device to be a large download.

## What it does not do

- It is not on Google Play. It is a sideloaded APK.
- There is no test suite. The root has no `test/` directory; the only test file is the default widget test in the nested copy.
- It needs a device with RAM and storage to spare, and image generation downloads checkpoints measured in gigabytes.
- `PLAN.md`, `worklog.md`, `handover.md` and `ORIGINAL_REQUEST.md` were written for the agent building the app. They are useful history and poor user documentation.
- No license file, so the default is all rights reserved.
