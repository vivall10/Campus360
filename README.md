# Campus360

## Introduction
Campus360 is an Android app that helps students, staff, and visitors at the Blekinge Institute of Technology (BTH) navigate the campus with ease. Finding the right lecture hall or office in large buildings can be difficult, especially since services like Google Maps do not offer indoor directions.

With Campus360, we want to make navigating the campus simple and stress-free. The app provides clear indoor directions. Users can search for rooms, check floor levels, and explore points of interest like cafeterias or study areas. It also offers routes that are accessible for everyone, including those with mobility needs.

Through Campus360, we aim to reduce the frustration of getting lost, help people arrive at their destinations on time, and create a more welcoming and enjoyable campus experience.
TODO: Add brief introduction to the apps goal. 

TODO: Add one or more screenshots of the app, when you finalized the UI.

## Architecture Overview

![Alt Text](https://github.com/bth-dipt-pa1469/h25-team06-campus360/blob/main/mad%20diagram.jpg)


## User Stories

| **#** | **As a <type of user>** | **I want/need to <perform a task>**                                | **so that <achieve some goal>**                  | **Acceptance Criteria** |
| ----- | ----------------------- | ------------------------------------------------------------------ | ------------------------------------------------ | ----------------------- |
| US1   | As a user,              | I want to search for a lecture room by name or number,             | so that I can arrive on time without confusion.  | Search box on home screen. Results show building block, floor, room number. For each room: text directions and floor diagram present. Invalid search shows friendly hint.                   |
| US2   | As a user,              | I want to filter locations based on their type,                    | so that I have an overview of all meeting rooms. | Filter options available and persistent. Results update in place. Each result shows a one-line description and room metadata.                    |
| US3   | As a user,              | I want visual navigation instructions for a location,              | so that I know in which direction I have to go.  | Directions include nearest entrance, required stairs, left or right hints, and a simple landmark sentence. Static floor sketch highlights the room and key landmarks.                    |
| US4   | As a user,              | I want to explore points of interest like the library or cafeteria | so that I can experience campus life.            | POIs grouped by category. Each POI shows short description and opening hours (if available).                    |
| US5   | As a user,              |I want to Save frequently visited rooms,                            |so that I can access them quickly.      |Save button on room pages. Saved rooms list is accessible from the main menu.  Items removable.                   |
| US6   | As a User,                    |I want to View opening hours or typical busy times for POIs           | so that I can plan my visit                                         | POI page shows static opening hours or typical busy times notes.                |
| US7 | As a user with accessibility needs, | I want to get accessibility friendly directions, | so that I can avoid stairs and navigate using lifts. | Accessibility toggle in filters. When active, directions avoid stairs and prioritize lifts. Floor diagram highlights accessible paths and labels lifts. |
| US8 | As a visitor, | I want to switch the app language (English/Swedish), | so that I can use the app comfortably. | Language selector available in Settings. All UI text updates immediately after selecting a language. Preference is saved for future app launches. |

### Development Status

Track the development status of the app.

Use
[ ] for not implemented
[x] for implemented.

[ ] US1

[ ] US2

[ ] US3

[ ] US4

[ ] US5

[ ] US6

[ ] US7

[ ] US8

## How to Use

### Build

Building the Campus360 application as an APK uses the Android build system, which Gradle powers. When you open the project in Android Studio, all necessary dependencies sync automatically. This allows the app to be compiled for both debug and release modes. You can generate the APK either through the Android Studio interface by selecting Build → Build APK(s) or by using Gradle commands in the command line. For a debug build, use ./gradlew assembleDebug; for a production-ready build, use ./gradlew assembleRelease. To create a release APK, you also need to generate or provide a secure keystore for signing the application.

Once the APK is built, Android Studio saves it in the project’s app/build/outputs/apk/ directory. You can install debug APKs immediately. Signed release APKs are ready for distribution. The build process ensures the app is packaged with all necessary resources, compiled code, and configuration files, making it suitable for installation on any compatible Android device.

You can run the application in two ways: using an emulator or a physical Android device. Android Studio includes a Device Manager where developers can create virtual devices with different models and Android versions. After launching the emulator, you can deploy the app directly with the Run button. This automatically installs and launches the app on the virtual device.

You can also run the app on a physical device for real-world testing. This requires enabling Developer Mode and USB Debugging on the phone, connecting it via USB, and checking the connection with the adb devices command. Once the device is recognized, you can deploy the APK using Android Studio or the adb install app-debug.apk command. This setup lets developers assess performance, navigation, and UI behavior on actual hardware.

These steps simplify the build and deployment workflow. They allow for seamless testing across both emulators and real devices and provide a reliable process for producing distributable APK files.

### Test

```sh
./gradlew test --rerun-tasks
```

### Run

The Campus360 app can be executed either on an Android emulator or a physical Android device. When running the app on an emulator, Android Studio’s Device Manager is used to create and start a virtual device. Once the emulator is active, selecting the Run option in Android Studio automatically builds and launches the application on that virtual device. This approach is helpful for quickly testing layouts, features, and navigation across different screen sizes.

The application can also be run on a real Android phone. To enable this, the device must have Developer Options and USB Debugging activated. After connecting the phone to a computer via USB, Android Studio detects it as a deployment target. Choosing the device and pressing Run installs the app directly onto the phone, allowing testing in a real-world environment.

Running the app on both an emulator and a physical device provides a complete understanding of its performance, behavior, and usability before final deployment.

## License
MIT License

Copyright (c) 2025
Campus360 Team — Raparthi Swaroop, Allu Yasoda Kishore,
Kotha Suvarna, Dunna Gowtham, Merugu Vivall

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.

