MAX AI Android Starter Project

Features in this starter:
- Hindi speech recognition after pressing the microphone button
- Hindi text-to-speech where supported by the device
- Open YouTube, Instagram, WhatsApp website, Facebook and Google/Chrome browser
- Tell the current time
- Open Android Dialer for a spoken 10-digit phone number (the user confirms the call)

Not yet included: always-on background listening, automatic calling, WhatsApp message sending, AI API, or unrestricted phone control. Android permissions and user confirmation remain required.

Build is configured through GitHub Actions in .github/workflows/build.yml. It installs Gradle and Android SDK on the runner and uploads app-debug.apk as an Actions artifact.
