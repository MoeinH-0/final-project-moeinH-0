# 🌻🧟 Plants vs. Zombies (JavaFX Clone)

A faithful and fully functional desktop clone of the classic Plants vs. Zombies game, built entirely in **Java** and **JavaFX**. This project was built from scratch without any external game engines, relying strictly on **Object-Oriented Programming (OOP)**, **MVC architecture**, and pure Java capabilities to manage the high complexity of simultaneous game events and UI rendering.

## 🎮 Game Engine & Core Mechanics
The game loop and logic are completely separated from the UI logic, handling real-time interactions flawlessly:
- **Concurrency & Animation:** Utilizes Java's **Thread**, **Runnable**, and JavaFX **Timeline** to smoothly manage simultaneous entity movements (zombies walking, plants shooting) without freezing the UI.
- **Grid & Board Logic:** The lawn is managed via a matrix structure through controllers, accurately tracking cell occupancy and plant placement.
- **Collision Engine:** A dedicated mathematical logic continuously calculates exact distances between moving projectiles and approaching zombies to trigger health deductions in real-time.
- **Wave System:** The game seamlessly transitions between regular zombie spawns and massive final waves based on timed intervals.

## 🌱 Plant Hierarchy & OOP Design
Plants and zombies are heavily categorized utilizing deep OOP principles (Inheritance & Polymorphism):
- **Attackers:** Peashooter, Repeater, SnowPea, FumeShroom, PuffShroom, ScaredyShroom (handles unique projectile firing logic).
- **Defensive:** WallNut (high health blockers).
- **Explosives:** CherryBomb, DoomShroom, IceShroom (instant area-of-effect logic).
- **Sun Producers:** Sunflower, SunShroom (automated recurring sun generation via background threads).

## 🧟 Zombie AI & Day/Night Maps
The game environment dynamically impacts gameplay, fully replicating the original experience:
- **Map Variations:** Features both Day and Night maps, fundamentally altering mechanics (e.g., natural sun generation vs. relying entirely on mushrooms).
- **Diverse Zombies:** Implements various zombie behaviors, speeds, and health states including Normal, ConeHead, ScreenDoor, Flag, and Newspaper zombies.

## 👤 User Accounts & Database
Beyond the core gameplay, the project includes a complete user management system:
- **Authentication & Persistence:** Users can sign up, log in, and save their scores.
- **Database:** Utilizes **MySQL** via standard **JDBC** connection. All database operations are handled using raw SQL queries mapped to Java logic, without relying on external ORMs.
- **Leaderboard:** Dynamically renders a global scoreboard to track top players.
- **Audio Management:** Non-blocking background music and SFX are handled smoothly to prevent gameplay interruption.
