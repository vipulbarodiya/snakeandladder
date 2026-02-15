# Snake and Ladder Game 🐍🪜

A robust, console-based Java implementation of the traditional **Snake and Ladder** board game. This project demonstrates clean Object-Oriented Programming (OOP) principles, focusing on modularity, encapsulation, and game state management.



---

## ## Features
* **Dynamic Board Generation:** Configurable board size (default 100 cells).
* **Custom Entities:** Flexible placement of multiple snakes and ladders.
* **Multiplayer Support:** Supports a turn-based system for 2 or more players.
* **Precise Win Logic:** Players must land exactly on the final square to win.
* **Modular Design:** High separation of concerns between game entities.

---

## ## Project Structure
The code is organized into logical components to ensure the system is easy to extend:

* **`Player`**: Tracks player ID, name, and current position on the board.
* **`Board`**: Manages the grid and the mapping of special entities (Snakes/Ladders).
* **`Snake` / `Ladder`**: Specialized components that define "jump" behavior—moving a player from a start point to an end point.
* **`Dice`**: A utility class providing random number generation (1–6).
* **`Game`**: The central controller that orchestrates the game loop, player turns, and victory checks.

---

## ## How It Works

### ### Movement Logic
1.  **Dice Roll**: A player rolls the dice to determine the number of steps.
2.  **Base Movement**: The player moves forward by the dice value.
3.  **Entity Check**:
    * If the player lands on a **Ladder's base**, they immediately move to the top.
    * If the player lands on a **Snake's head**, they slide down to the tail.

4.  **Boundary Check**: If a roll exceeds the final position (e.g., 100), the player stays in their current spot.

---

## ## Getting Started

### ### Prerequisites
* **Java Development Kit (JDK)** 8 or higher.
* A terminal or an IDE (IntelliJ IDEA, Eclipse, VS Code).

### ### Installation & Execution
1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/vipulbarodiya/snakeandladder.git](https://github.com/vipulbarodiya/snakeandladder.git)
    ```
2.  **Navigate to the folder:**
    ```bash
    cd snakeandladder
    ```
3.  **Compile and Run:**
    ```bash
    javac Main.java
    java Main
    ```

---

## ## Future Enhancements
* **GUI Implementation:** Transition from console-based to a JavaFX or Swing interface.
* **Persistence:** Save game state to a file to resume later.
* **Special Rules:** Add "Extra Turn" rules for rolling a 6.

---

## ## Educational Objectives
This project is designed as a learning resource for:
* **Composition**: Understanding how a `Game` class "has-a" `Board`.
* **Dry Principle**: Avoiding code duplication in movement logic.
* **State Management**: Handling turn-based transitions effectively.

---


![img.png](img.png)

![img_1.png](img_1.png)