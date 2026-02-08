# 🕹️ Whac-A-Mole (Java Swing)

A fun **Whac-A-Mole–style desktop game** built with **Java Swing**, featuring sound effects, background music, and custom graphics inspired by classic arcade gameplay.

---

## 🎮 Gameplay Overview

* A **mole** appears randomly on a 3×3 grid
* A **piranha plant** also appears randomly
* Click the **mole** to gain points
* Click the **plant** and the game is over 💀
* Background music plays continuously
* Sound effects trigger on jumps and game over

---

## 🧮 Scoring Rules

* ✅ Hit a mole: **+10 points**
* ❌ Hit a plant: **Game Over**

---

## 🛠️ Technologies Used

* **Java (JDK 8+)**
* **Java Swing (GUI)**
* **javax.sound.sampled** for audio
* **AWT** for layout and graphics

---

## 📂 Project Structure

```
WhacAMole/
│
├── src/
│   └── WhacAMole.java
│
├── resources/
│   ├── monty.png        # Mole image
│   ├── piranha.png      # Plant image
│   ├── bgmi.wav         # Background music
│   ├── jump.wav         # Click / jump sound
│   └── brass.wav        # Game over sound
│
└── README.md
```

> ⚠️ All image and audio files **must be inside the classpath** (e.g., `resources` folder) so `getResource()` can load them correctly.

---

## ▶️ How to Run

1. Make sure you have **Java JDK 8 or later** installed
2. Place all `.png` and `.wav` files in the `resources` folder
3. Compile the program:

```bash
javac WhacAMole.java
```

4. Run the game:

```bash
java WhacAMole
```

Or run directly from **VS Code / IntelliJ IDEA**.

---

## 🔊 Audio Features

* 🎵 Looping background music (`bgmi.wav`)
* 🦘 Jump sound on every click (`jump.wav`)
* 💥 Game over sound (`brass.wav`)

All sounds are loaded using `AudioSystem` and `Clip`.

---

## 🧠 Game Logic Highlights

* Uses **Swing Timers** for mole and plant appearance
* Ensures mole and plant never overlap
* Automatically stops timers and music on game over
* Disables all buttons after losing

---

## 🚀 Possible Improvements

* Difficulty levels (faster timers)
* High-score saving
* Restart button
* Animated sprites
* Mouse cursor hammer effect 🔨

---

## 👤 Author

**Marion**

---

## 📜 License

This project is for **educational and personal use**. Feel free to modify and expand it.

Have fun whacking! 🐹💥

