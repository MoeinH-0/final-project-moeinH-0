# Plants vs. Zombies (JavaFX Clone) 🌻🧟

A faithful and fully functional desktop clone of the classic **Plants vs. Zombies** game, built entirely in **Java 23** and **JavaFX**. This project strictly utilizes the **Model-View-Controller (MVC)** architecture to manage the high complexity of simultaneous game events, animations, and entity interactions without over-engineering the logic.

## 🎮 Game Engine & Core Mechanics

The game loop and logic are completely separated from the UI logic, handling real-time interactions flawlessly:
*   **Grid & Board Logic:** The lawn is managed via a 5x9 matrix structure through `MapController` and `GameController`, accurately tracking cell occupancy and plant placement.
*   **Collision Engine:** A dedicated mathematical engine (`Distance.java`) continuously calculates exact distances between moving projectiles (like peas) and approaching zombies to trigger health deductions and animations in real-time.
*   **Wave & Spawn System:** Managed by controllers like `FinalWaveZombieController`, the game seamlessly transitions between regular zombie spawns and massive final waves based on timed intervals.

## 🌱 Plant Hierarchy & Card System

Plants are heavily categorized utilizing OOP principles, with a global `PlantCard` system managing sun costs and cooldowns:
*   **Attackers:** `Peashooter`, `Repeater`, `SnowPea`, `FumeShroom`, `PuffShroom`, `ScaredyShroom` (handles projectile firing logic).
*   **Defensive:** `WallNut` (high health blockers).
*   **Explosives:** `CherryBomb`, `DoomShroom`, `IceShroom` (instant area-of-effect damage/status alterations).
*   **Sun Producers:** `Sunflower`, `SunShroom` (automated recurring sun generation via `SunProducer` tasks).

## 🧟 Zombie AI & Day/Night Maps

The game environment dynamically impacts gameplay, fully replicating the original experience:
*   **Map Variations:** Features both `DayMap` and `NightMap` (3 levels each), fundamentally altering mechanics (e.g., natural sun generation vs. relying entirely on mushrooms).
*   **Diverse Zombies:** Implements various zombie behaviors and health states including `NormalZombie`, `ConeHeadZombie`, `ScreenDoorZombie`, `FlagZombie`, and the speed-altering `NewspaperZombie`.

## 👤 User Accounts & Persistence

Beyond the core gameplay, the project includes a complete user management system:
*   **Authentication:** Dedicated `SignupController` and `LoginController` for player access.
*   **Database & Leaderboard:** Utilizes `DataBase.java` to persist player data (Score, Accounts) and dynamically renders a global scoreboard via `ScoreboardController`.
*   **Audio Management:** Non-blocking background music and SFX are handled by the `SoundController` to prevent UI freezing during gameplay.
