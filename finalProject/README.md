# 314 Programming Languages Final Project

## Application Overview

This application is meant to create both a scoreboard for a high school football stadium and its operator console. Both windows should pull from the same model and display information relevant to their respective audiences such as only the operator seeing input fields and buttons.

## Architecture and MVC

My model is the freestanding file `Scoreboard.java`. It can run completely independently of all other components for development, debugging, and testing, as well as or swapping out the view and controller. My controller is located in `App.java` and defines all handlers and helper functions for handlers. While it is specific to JavaFX and is designed for my specific view's components, any view could call the handlers defined there with the same fx:ids and component types. This is also where both windows receive their data. These remain synchronized by sending all inputs to the model and setting each windows variables that that same output at the same time. One extra feature I added here was a refresh of the last error and the scene sizes each time an operation was performed. This ensured that operator feedback was current and that windows were expanded or contracted when contained elements changed size to ensure things like centering and that elements were not cut off. As for the view this is centered around `operator.fxml` and `scoreboard.fxml` but contains many supporting files such as fonts, CSS, and an image file. The fxml files pull the image and CSS directly, while the CSS pulls the fonts.

## Design Decisions

Model, view, and controller are each separated into their own folder along with their respective resources. This is most evident in `view/` where there are also `fonts/` and `images/` folders. These separations allow a future developer to identify quickly what each component is and where related pieces are while keeping the overall view clean. One tradeoff of this is the ease with which a file path can get long or be invalidated by a small change. This also makes setting up build and run commands a bit more complicated as there are so many different paths to follow.

## Testing

Testing was done using JUnit for unit testing to automate the sandboxing and give more readable output. I wrote tests for each valid input as well as many types of invalid input including edge cases that could be reached by different types of views. While I believe I have tests for most forms of accidental invalid inputs and edge cases, I have not included tests for extreme or malicious misuse like storing a team score larger than `MAX_INTEGER`.

## CSS and Usability

I have designed the Scoreboard to be as clean as possible, with autosizing for inputted team names and visual separation between teams in spacing, alignment, and using a logo as a divider. One tradeoff was wiring the classes for the stadium name, team designation, team name, and score to the same classes in both the scoreboard and operator panel. This ensures that the formatting is consistent, but also prevents setting things like font size to be different for the two views in the CSS itself. As for usability I added hover and focus effects so the operator can tell what is clickable in a manner other than just the tooltip and which button is focused for keyboard controls such as tabbing through. I also added physical separation between the buttons so any buttons that would change the scoreboard view are separated from each other. I chose to use spinners for the score inputs because it bounds the inputs, enforces integers, and I believe, since the operator is most likely using a keyboard because of things like inserting team names from this terminal, keyboard control should be the optimized. I would have liked to separate the spinner arrows from their `Add` buttons more, but that would either vastly increase the dead space or make keyboard controls worse.

## Build and Run Instructions

Build and run have been configured in `.vscode/`. By navigating to the `Run and Debug` tab in VSCode and selecting either `Run Scoreboard` or `Run JUnit Tests` both tasks can be done by pressing the play button next to the dropdown.

## Known Limitations

As this project does not require all scoreboard features, many are missing that would exist on a real scoreboard such as a clock, possession, etc. In order to prevent exorbitently long team names, names are truncated to a max of 20 characters while scrolling would be more optimal.

## External References and AI Use

Stack Overflow and Reddit were used for CSS and fxml references. AI was used for debugging and import resolution where needed as well as the setup of the files in `.vscode/`.