# ClickQuest

A small arcade reaction game in Java (Swing), built as a solo project for an object-oriented programming course at HWR Berlin.

## Gameplay
- Log in with a player name, choose a difficulty (Easy, Medium, Hard) and press PLAY.
- A CLICK button appears at random positions. Hit it before it disappears, otherwise you lose a life.
- The difficulty changes how long the button stays visible and how quickly the next one spawns.
- When all lives are gone, the score is saved and shown in a ranking per difficulty.

## Structure
| File | Purpose |
|---|---|
| `ArcadeGameApp.java` | Entry point, window and screen switching |
| `LoginPanel.java`, `MenuPanel.java` | Player name, difficulty selection |
| `GamePanel.java` | Game screen, spawn and timeout timers |
| `GameLogic.java` | Lives, points, difficulty rules, saving scores |
| `GameOverPanel.java`, `RankingPanel.java` | Result screen and high-score table |
| `DBUtil2.java`, `AppConfig2.java` | SQLite connection and table setup |
| `UITheme.java` | Shared colours, fonts and button styles |

Code comments are in German.

## Run
Requires a JDK (17 or newer) and the [SQLite JDBC driver](https://github.com/xerial/sqlite-jdbc) on the classpath.

```bash
javac -d out src/*.java
java -cp "out:sqlite-jdbc.jar" ArcadeGameApp
```

The database file `clickquest.db` is created automatically on first start.
