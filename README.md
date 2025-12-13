# Campus360

## Introduction

Navigating inside campus buildings can be confusing, especially when rooms, floors, and directions are not clearly marked. At BTH, many students, staff members, and visitors struggle to locate lecture halls, offices, laboratories, or common facilities on time. To address this challenge, we developed Campus 360, a mobile navigation app that uses a 2D grid-based floor representation to help users understand their position and destination inside campus spaces. Our approach Simplifies indoor navigation by mapping rooms and pathways into a clear, structured grid layout, where each block represents a physical space such as corridors, classrooms, staircases, and entry points. By combining step-by-step movement instructions with this visual grid, users can easily interpret directions without feeling lost or overwhelmed. Whether someone is attending a class, visiting a department, or exploring essential services, the grid system allows them to follow an intuitive route and reach their destination confidently. Campus 360 focuses on clarity, accessibility, and ease of use. The 2D grid model supports both hand-drawn and digitally rendered floor diagrams, allowing users to visualize indoor spaces and navigate smoothly. By providing a friendly and practical solution, Campus 360 enhances the campus experience and helps users move efficiently across BTH buildings with reduced confusion and stress.

TODO: Add one or more screenshots of the app, when you finalized the UI.

## Architecture Overview

TODO: Add simple diagram that explains the architecture.

## User Stories

| **#** | **As a <type of user>** | **I want/need to <perform a task>**                        | **so that <achieve some goal>**          | **Acceptance Criteria**                                                                                                                                     |
| ----- |-------------------------| ---------------------------------------------------------- | ---------------------------------------- |-------------------------------------------------------------------------------------------------------------------------------------------------------------|
| US1   | As a user,              | I want to search for a lecture room by name or number,     | so that I can arrive on time without confusion. | -User can input start and end locations, Grid highlights the route, Text instructions show each step (Up, Down, Left, Right)                                |
| US2   | As a user,              | I want to filter locations based on their type,            | so that I have an overview of all meeting rooms. | -Only relevant rooms are selectable in input, Grid highlights the selected type when showing routes, Invalid types show error messages.                     |
| US3   | As a user,              | I want visual navigation instructions for a location,      | so that I know in which direction I have to go. | -Grid highlights the shortest path from start to end, Path updates if locations change, Text instructions show step-by-step directions below the grid.      |
| US4   | As a user,              | I want to explore points of interest like the library or cafeteria | so that I can experience campus life.    | -Special locations (library, cafeteria) are selectable as start or end, Grid highlights path to them, Text instructions generated for each step along the grid path. |
| US5   | As a user,              | I want clear text and visual guidance                           | so that I can easily follow the correct path                                    | - Path highlighted in a contrasting color, Text instructions clearly show directions step by step, User can match text instructions to highlighted grid cells |
| US6   | As a user,              | I want a simple and clean interface                               | so that I don’t feel overwhelmed when using it                                    | - Minimal buttons and controls, Clear labels and icons, No clutter or unnecessary elements                                                                  |
| US7   | As a user,              | Can I get directions if I want to go somewhere I’ve never been?                                                           | So that I don’t get lost                                         | - Grid and instructions generated for any valid start and end location, Highlights path clearly, Step-by-step instructions provided.                                                                                                                                                            |
| US8   | As a user,              | I want to know estimated walking time to my destination                                                           | So that I can plan my visit                                         | - Instructions include estimated number of steps or time, Updates if route changes, Path reflects shortest available route                                                                                                                                                            |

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

TODO: Explain how the whole app can be build as an APK.

### Test

```sh
./gradlew test --rerun-tasks
```

### Run

TODO: Explain how to run the app on device or emulator.

## License

TODO: Add license and copyright notice. If you are not sure which license you should chose, have a look at [Choose a License](https://choosealicense.com).
