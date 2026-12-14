# 🐍 Snake Game – Java Edition

A classic Snake arcade game developed in **Java** using the **Swing GUI toolkit**. This project demonstrates object-oriented programming concepts, event-driven programming, graphical user interfaces, file handling, and audio integration.

Players control a snake using the arrow keys, collect apples to increase their score and grow longer, and avoid colliding with the walls or their own body.

## 🎮 Features

- **Graphical User Interface:** Welcome screen, gameplay screen, and game-over screen.
- **Keyboard Controls:** Control the snake using the four arrow keys.
- **Dynamic Scoring:** Earn one point for every apple collected.
- **Snake Growth:** The snake grows longer after eating an apple.
- **Progressive Difficulty:** Snake speed increases every five apples collected.
- **Persistent Statistics:** Best score and lifetime total apples are saved between sessions.
- **Sound Effects:** Audio feedback for starting the game, collecting apples, and game over.
- **Restart Functionality:** Restart the game without losing saved statistics.
- **Error Handling:** Handles missing or corrupted statistics files and unavailable audio devices.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java (JDK 11 or later) | Core programming language |
| Java Swing | Graphical user interface |
| Java AWT | Graphics, keyboard events and rendering |
| `javax.swing.Timer` | Game loop and real-time movement |
| `javax.sound.sampled` | Sound effect generation and playback |
| `java.nio.file` | Persistent statistics and file handling |

## 🕹️ How to Play

1. Launch the application.
2. Click **START GAME** on the welcome screen.
3. Use the arrow keys to control the snake.
4. Collect the red apples to increase your score and grow the snake.
5. Avoid hitting the walls or colliding with your own body.
6. Try to beat your previous high score!

### Controls

| Key | Action |
|---|---|
| ⬆️ Up Arrow | Move Up |
| ⬇️ Down Arrow | Move Down |
| ⬅️ Left Arrow | Move Left |
| ➡️ Right Arrow | Move Right |
| RESTART GAME | Restart the current game |

Direct 180-degree reversals are prevented to avoid immediate self-collision.

## ⚙️ Game Mechanics

- **Game Board:** 600 × 550 pixels.
- **Grid Size:** 25 × 25 pixels per cell.
- **Initial Snake Length:** 6 segments.
- **Initial Movement Interval:** 120 milliseconds.
- **Difficulty Scaling:** Movement interval decreases by 10 milliseconds every five apples.
- **Minimum Movement Interval:** 45 milliseconds.

The game uses a timer-driven loop to update snake movement, check apple collection, detect collisions, and repaint the screen.

## 🧠 Object-Oriented Programming Concepts

This project demonstrates the following OOP concepts:

- **Inheritance:** `SnakeGame` extends `JFrame`, while `GamePanel` extends `JPanel`.
- **Polymorphism:** Method overriding through `paintComponent()` and implementation of the `ActionListener` interface.
- **Encapsulation:** Game variables and state are maintained as private members within `GamePanel`.
- **Abstraction:** Game operations are organised into methods such as `move()`, `checkApple()`, `checkCollisions()`, and `playSound()`.
- **Composition:** `SnakeGame` contains a `GamePanel`, `CardLayout`, and other Swing components.
- **Event-Driven Programming:** Keyboard inputs, button clicks, and timer events control application behaviour.

## 💾 Persistent Statistics

The game stores two statistics:
- **Best Score:** Highest number of apples collected in a single game.
- **Total Apples:** Lifetime number of apples collected across game sessions.

Statistics are saved in a plain-text file named `snake_stats.txt` in the user's home directory.

The file stores data in the following format:

```text
highScore,totalApples
```

If the file is missing, corrupted, or unreadable, the game initialises the statistics to zero.

## 🚀 Installation and Execution

### Prerequisites

- Java Development Kit (JDK) 11 or later.
- A desktop environment supporting Java Swing.

### Compile the Source Code

```bash
javac SnakeGame.java
```

### Run the Application

```bash
java SnakeGame
```

## 📂 Project Structure

```text
Snake-Game/
│
├── SnakeGame.java
├── README.md
└── .gitignore
```

## 🧪 Testing

The application was manually tested for the following scenarios:

- Successful application launch and game initialisation.
- Snake movement in all four directions.
- Prevention of opposite-direction movement.
- Apple collection, scoring, and snake growth.
- Wall and self-collision detection.
- Game restart functionality.
- High-score updates and persistence across sessions.
- Handling missing or corrupted statistics files.
- Progressive difficulty and minimum speed limitation.
- Apple placement without overlapping the snake.
- Gameplay when audio hardware is unavailable.

## 🔮 Future Improvements

Potential enhancements include:

- Refactoring the application into separate `Snake`, `Food`, `ScoreManager`, and `SoundPlayer` classes.
- Implementing a Model-View-Controller (MVC) architecture.
- Adding pause and resume functionality.
- Introducing multiple difficulty levels and obstacles.
- Adding a leaderboard with player names.
- Replacing parallel arrays with collections such as `Deque<Point>`.
- Implementing automated unit tests using JUnit.

## 👩‍💻 Author

**Pragati Luhariwala**

Project: Individual Programming Project  
Project Title: Snake Game – Java Edition

---
