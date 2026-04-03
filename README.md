https://github.com/user-attachments/assets/4f330aaf-502f-4e72-b712-bb91d34e1b4c
# Tic-Tac-Toe Android App (Kotlin) (XO)
A modern, lightweight mobile implementation of the classic Tic-Tac-Toe (XO) game. This project focuses on clean UI/UX design using XML layouts and robust game logic handled in Kotlin.

## 🎮 Features
- Two-Player Gameplay: Classic **X** and **O** turns with a **local** friend.

- Dynamic Turn Indicator: Real-time text updates showing whose turn it is.

- Victory Detection: Logic to instantly recognize horizontal, vertical, and diagonal wins.

- Draw Handling: Detects when the board is full without a winner.

- Score Tracking: Keeps a running tally of wins for both players.

- Reset Functionality: An integrated alert dialog to reset the board and start a new round.

## 🛠️ Technical Highlights
-  Language: Kotlin
 
- UI Layout: ConstraintLayout and LinearLayers for a responsive 3x3 grid.

- View Binding: Utilizes Android's ViewBinding for safe and efficient interaction with UI components.

- Modular Code: Separated logic for board initialization, victory checking, and UI updates.

### 📱 How to Run
1. Clone the repo:
git clone `https://github.com/YRefaey/TicTacToe-Android-Kotlin.git`
3. Open in Android Studio: Select "Open an Existing Project" and navigate to the folder.
4. Sync Gradle: Let Android Studio download the necessary dependencies.
5. Run: Click the "Run" button to launch the app on an Emulator or a physical Android device.

### 📂 Project Structure
MainActivity.kt: Contains the game engine and button click logic.

activity_main.xml: The layout file defining the grid and styles.

build.gradle: Project configuration and ViewBinding enablement.
