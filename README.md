# Campus360

## Introduction

Navigating inside campus buildings can be confusing, especially when rooms, floors, and directions are not clearly marked. At BTH, many students, staff members, and visitors struggle to locate lecture halls, offices, laboratories, or common facilities on time. To address this challenge, we developed Campus 360, a mobile navigation app that uses a 2D grid-based floor representation to help users understand their position and destination inside campus spaces. Our approach Simplifies indoor navigation by mapping rooms and pathways into a clear, structured grid layout, where each block represents a physical space such as corridors, classrooms, staircases, and entry points. By combining step-by-step movement instructions with this visual grid, users can easily interpret directions without feeling lost or overwhelmed. Whether someone is attending a class, visiting a department, or exploring essential services, the grid system allows them to follow an intuitive route and reach their destination confidently. Campus 360 focuses on clarity, accessibility, and ease of use. The 2D grid model supports both hand-drawn and digitally rendered floor diagrams, allowing users to visualize indoor spaces and navigate smoothly. By providing a friendly and practical solution, Campus 360 enhances the campus experience and helps users move efficiently across BTH buildings with reduced confusion and stress.

![Splash Screen](Images/splash.jpeg)
![Main Menu](Images/menu.jpeg)
![Types Screen](Images/Types.jpeg)
![Types Screen Detail](Images/TypesScreen.jpeg)
![Dialog](Images/Dialog.jpeg)
![Floor 0 Map](Images/Floor0.jpeg)
![Floor 1 Map](Images/Floor1.jpeg)
![From Selection](Images/From.jpeg)
![Points of Interest](Images/Points.jpeg)

## Architecture Overview

![Architechture](Images/architechture360.png)

## Context Diagram

![ContextDiagram](Images/Contextdiagram.png)

## User Stories

| **#** | **As a <type of user>** | **I want/need to <perform a task>**                        | **so that <achieve some goal>**          | **Acceptance Criteria**                                                                                      |
| ----- |-------------------------| ---------------------------------------------------------- | ---------------------------------------- |--------------------------------------------------------------------------------------------------------------|
| US1   | As a user,              | I want to search for a lecture room by name or number,     | so that I can arrive on time without confusion. | -User can input start and end locations, Grid highlights the route,Text instructions are shown               |
| US2   | As a user,              | I want to filter locations based on their type,            | so that I have an overview of all meeting rooms. | -Only relevant rooms are selectable in input, Grid highlights the selected type when showing routes, Invalid types show error messages. |
| US3   | As a user,              | I want visual navigation instructions for a location,      | so that I know in which direction I have to go. | -Grid highlights the shortest path from start to end, Path updates if locations change, Text instructions show step-by-step directions below the grid. |
| US4   | As a user,              | I want to explore points of interest like the library or cafeteria | so that I can experience campus life.    | -Special locations (library, cafeteria) are selectable as start or end, Grid highlights path to them, Text instructions generated for each step along the grid path. |
| US5   | As a user,              | I want clear text and visual guidance                           | so that I can easily follow the correct path                                    | - Path highlighted in a contrasting color, User can match text instructions to highlighted grid cells        |
| US6   | As a user,              | I want a simple and clean interface                               | so that I don’t feel overwhelmed when using it                                    | - Minimal buttons and controls, Clear labels and icons, No clutter or unnecessary elements                   |
| US7   | As a user,              | Can I get directions if I want to go somewhere I’ve never been?                                                           | So that I don’t get lost                                         | - Grid and instructions generated for any valid start and end location, Highlights path clearly, Step-by-step instructions provided. |
| US8   | As a user,              | I want to know estimated walking time to my destination                                                           | So that I can plan my visit                                         | - Instructions include estimated number of steps or time, Updates if route changes, Path reflects shortest available route |

### Development Status

Track the development status of the app.

Use
[ ] for not implemented
[x] for implemented.

[x] US1

[x] US2

[x] US3

[x] US4

[x] US5

[x] US6

[x] US7

[ ] US8

## How to Use

### Build

To build the Campus 360 application, open the project in Android Studio and allow Gradle to sync.  
You can also build the debug APK using the command line:

```bash
./gradlew assembleDebug
```

### Test

```sh
./gradlew test --rerun-tasks
```

### Run


To run the application, open the project in Android Studio, select an emulator or connect a physical Android device (Android 8.0 or higher), and click the Run button.  
The app will launch and display the Campus 360 splash screen followed by the main menu.

## License

This project is licensed under the MIT License.

© 2026 Campus360 Team16  
Developed by Vyshnavi Rami, Dheeraj and Sameera