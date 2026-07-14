# 🍳 Chef Time
 
A cute kitchen timer app built in Java — because nobody should have to guess when the rice is done.
 
Chef Time started as a project to learn Java from the ground up: variables, methods, classes, enums, constructors, loops, and object-oriented basics. It currently runs as a console app, with a frontend and additional features coming soon.
 
## Features
 
- ⏱ Preset timers for common dishes:
  - White Rice (18 min)
  - Brown Rice (45 min)
  - Quinoa (15 min)
  - Pasta (10 min)
  - Egg Noodles (8 min)
  - Soft-Boiled Egg (6 min)
  - Medium-Boiled Egg (8 min)
  - Hard-Boiled Egg (12 min)
- ⌨️ Custom timer input for any dish not on the list
- ▶️ Start, pause, and restart timer controls
**Coming soon:** a cute graphical frontend and additional features.
 
## Project Structure
 
```
ChefTime/
└── src/
    └── cheftime/
        ├── Main.java          # Console entry point
        ├── Dish.java          # Represents a single dish (name + cook time)
        ├── DishType.java      # Enum of preset dish types and their cook times
        ├── TimerManager.java  # Handles countdown, pause, and restart logic
        └── TimerState.java    # Enum representing timer state (RUNNING, PAUSED, STOPPED)
```
 
## How It Works
 
- `DishType` is an enum holding all preset dishes with their name and cook time in seconds.
- `Dish` represents an individual dish, built either from a `DishType` or a custom name/time.
- `TimerManager` owns the countdown logic — starting, pausing, and restarting a timer for a given `Dish`.
- `TimerState` tracks whether the timer is currently running, paused, or stopped.
- `Main` runs a console menu to choose a preset dish or enter a custom time.
## Getting Started
 
### Requirements
- Java JDK 21+ (or any recent JDK)
- VS Code with the "Extension Pack for Java" (or any Java IDE)
### Running the console version
1. Clone the repo
2. Open the project folder in VS Code
3. Run `Main.java`

## Roadmap
 
- [x] Core backend: Dish, DishType, TimerManager
- [x] Console interface
- [ ] Graphical frontend
- [ ] Additional features (TBD)
