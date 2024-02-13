# Country Info: Multi-Activity App (Android)

***Country Info*** is an Android app in Java with two activities. The user picks one of five countries from a spinner and presses Overview or Details; a second screen opens with a picture of the country and a text about it.

- **Course:** CSCI 6060 Mobile Software Development, University of Georgia (UGA), Spring 2024 (Project 2), part of my M.S. in Computer Science
- **Stack:** Java, Android SDK 34 (minSdk 24), Intents, raw resources
- **Team:** individual project

## Features

- **Start screen:** a spinner with Greece, Sweden, India, the Netherlands and Japan, and the Overview and Details buttons.
- **Overview and Details:** each button opens a second activity for the chosen country, with an image and a text. Overview gives general information; Details goes deeper.
- **Back navigation:** Back returns from the second activity to the start screen, which the manifest declares as its parent.

## Screenshots

<table>
  <tr>
    <td align="center"><img src="docs/screenshots/01-start.png" width="220" alt="Start screen"><br><sub>Start screen</sub></td>
    <td align="center"><img src="docs/screenshots/02-country-list.png" width="220" alt="Choosing a country"><br><sub>Choosing a country</sub></td>
    <td align="center"><img src="docs/screenshots/03-overview.png" width="220" alt="Overview"><br><sub>Overview</sub></td>
    <td align="center"><img src="docs/screenshots/04-details.png" width="220" alt="Details"><br><sub>Details</sub></td>
  </tr>
</table>

## Architecture

- **Two activities, one Intent:** `MainActivity` passes the chosen country and the pressed button as Intent extras; `ChildActivity` reads both and selects the image and the text.
- **Content as resources:** the ten texts are plain files in `res/raw`, read with `openRawResource`, and the images are drawables. One child activity serves all ten pages.
- **Parent activity:** `ChildActivity` declares `MainActivity` as its parent in the manifest, so an up button appears as soon as the theme has an app bar (the app's theme has none).

## Run it

1. Open the project in Android Studio (built with Hedgehog, Android Gradle Plugin 8.2.1).
2. Run it on an emulator or a phone with API 24 or newer.

## Key takeaways

- Starting one activity from another and handing it data through Intent extras.
- Keeping long texts and images out of the code by loading them from resources.
- The next project rebuilds this app with fragments: [Country Explorer](https://github.com/adityadeval/uga-ms-android-master-detail-fragments).
