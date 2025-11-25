# Campus360

## Introduction

Navigating inside campus buildings can be confusing, especially when rooms, floors, and directions are not clearly marked. At BTH, many students, staff members, and visitors struggle to locate lecture halls, offices, laboratories, or common facilities on time. To address this challenge, we developed Campus 360, a mobile navigation app that uses a 2D grid-based floor representation to help users understand their position and destination inside campus spaces.
 Our approach Simplifies indoor navigation by mapping rooms and pathways into a clear, structured grid layout, where each block represents a physical space such as corridors, classrooms, staircases, and entry points. By combining step-by-step movement instructions with this visual grid, users can easily interpret directions without feeling lost or overwhelmed. Whether someone is attending a class, visiting a department, or exploring essential services, the grid system allows them to follow an intuitive route and reach their destination confidently.
  Campus 360 focuses on clarity, accessibility, and ease of use. The 2D grid model supports both hand-drawn and digitally rendered floor diagrams, allowing users to visualize indoor spaces and navigate smoothly. By providing a friendly and practical solution, Campus 360 enhances the campus experience and helps users move efficiently across BTH buildings with reduced confusion and stress.

TODO: Add one or more screenshots of the app, when you finalized the UI.

## Architecture Overview

## System Flow Diagram

![Flowchart](https://raw.githubusercontent.com/bth-dipt-pa1469/h25-team16-campus360/main/flowchart.png)


## User Stories

| **#** | **As a <type of user>** | **I want/need to <perform a task>**                                | **so that <achieve some goal>**                  | **Acceptance Criteria** |
| ----- | ----------------------- | ------------------------------------------------------------------ | ------------------------------------------------ | ----------------------- |
| US1   | As a user,              | I want to search for a lecture room by name or number,             | so that I can arrive on time without confusion.  | -User can input start and end locations, Grid highlights the route, Text instructions show each step (Up, Down, Left, Right)                   |
| US2   | As a user,              | I want to filter locations based on their type,                    | so that I have an overview of all meeting rooms. | -Only relevant rooms are selectable in input, Grid highlights the selected type when showing routes, Invalid types show error messages.                   |
| US3   | As a user,              | I want visual navigation instructions for a location,              | so that I know in which direction I have to go.  | -Grid highlights the shortest path from start to end, Path updates if locations change, Text instructions show step-by-step directions below the grid.                   |
| US4   | As a user,              | I want to explore points of interest like the library or cafeteria | so that I can experience campus life.            | -Special locations (library, cafeteria) are selectable as start or end, Grid highlights path to them, Text instructions generated for each step along the grid path.                   |
| US5   | As a user,                   | I want clear text and visual guidance                                                               | so that I can easily follow the correct path                                             | - Path highlighted in a contrasting color, Text instructions clearly show directions step by  step, User can match text instructions to highlighted grid cells                    |
| US6   | As a user,                  | I want a simple and clean interface                                                               | so that I don’t feel overwhelmed when using it                                            | - Minimal buttons and controls, Clear labels and icons, No clutter or unnecessary elements                   |
| US7   | As a user,                    | Can I get directions if I want to go somewhere I’ve never been?                                                               | So that I don’t get lost                                             | - Grid and instructions generated for any valid start and end location, Highlights path clearly, Step-by-step instructions provided.                    |
| US8   | As a visitor                    | I want to know estimated walking time to my destination                                                               | So that I can plan my visit                                             | - Instructions include estimated number of steps or time, Updates if route changes, Path reflects shortest available route.                    |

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

The Campus360 app can be packaged and deployed as an Android Package (APK) using standard Android development tools. The process begins with setting up the development environment by installing Android Studio, which includes the Android SDK, build tools, and emulator for testing, ensuring the SDK version is set to API 26 or higher. A new Android project is then created in Android Studio using an appropriate template, such as an Empty Activity, and the app package name, minimum SDK version, and other metadata are defined. The user interface is designed to allow entry of start and destination rooms, and a custom view or canvas is implemented to render the 2D floor grid, highlight predefined routes, and display step-by-step navigation instructions. Floor layouts, predefined routes, and POI information are stored locally or bundled as assets, and methods are implemented to read from local storage and display cached diagrams. Optional external services, such as campus POI updates, can be integrated using REST API calls if needed. The app is tested on an Android emulator or physical device to ensure that routes display correctly, instructions match the grid path, and the app handles different screen sizes and orientations. Once development and testing are complete, the APK is built in Android Studio, which compiles the code, packages resources, and generates a signed or unsigned APK file. The resulting APK can be installed directly on Android devices for testing or distribution, and for official release, it can be signed with a release key and uploaded to the Google Play Store or shared through other distribution methods. By following these steps, the Campus360 app, including its 2D grid navigation and highlighted route features, can be successfully compiled and deployed as a functional APK.
### Test

```sh
./gradlew test --rerun-tasks
```

### Run

To run the Campus360 app on an Android device or emulator, first ensure that Android Studio and the required SDKs are set up properly. For testing on an emulator, a virtual device can be created in the AVD Manager with the desired screen size and Android version. After selecting the emulator as the target and clicking Run in Android Studio, the app launches, displaying the 2D floor grid with the highlighted route. For a physical device, Developer Options and USB Debugging need to be enabled, and the device connected via USB. Android Studio detects the device, and the app can then be installed and launched directly on it. Once running, users can enter start and destination rooms, view the grid layout, follow the highlighted route, and read the step-by-step instructions. The app can also be tested across different screen sizes and orientations to ensure proper display and functionality.

## License

TODO: Add license and copyright notice. If you are not sure which license you should chose, have a look at [Choose a License](https://choosealicense.com).
