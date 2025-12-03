# Campus360

[![Android CI](https://github.com/bth-dipt-pa1469/h25-team06-campus360/actions/workflows/android.yml/badge.svg)](https://github.com/bth-dipt-pa1469/h25-team06-campus360/actions/workflows/android.yml)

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
Generate a debug APK:

``` bash
./gradlew assembleDebug
```
### Test
```sh
./gradlew test --rerun-tasks
```


### Run
```sh
./gradlew installDebug
```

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

