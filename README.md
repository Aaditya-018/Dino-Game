# 🦖 Dino Game (Java)

A precise desktop recreation of Google Chrome's classic offline Dinosaur game built from scratch using Java Swing and AWT. The game features real-time rendering, random obstacle spawning, and dynamic clouds.

---

## 🛠️ Built With

- **Language:** Java
- **GUI Framework:** Java Swing & AWT (Abstract Window Toolkit)
- **Editor Configuration:** VS Code (`.vscode` included)

---

## 🚀 Installation & Setup

Follow these simple steps to compile and run the game locally on your machine.

### Prerequisites
Make sure you have the **Java Development Kit (JDK)** installed and configured in your environment variables.

### Setup Commands

1. **Clone the repository:**
   ```bash
   git clone https://github.com/Aaditya-018/Dino-Game.git
   ```

2. **Navigate into the project directory:**
   ```bash
   cd Dino-Game
   ```

3. **Compile the source files into the `bin` directory:**
   ```bash
   javac -d bin src/*.java
   ```

4. **Run the application:**
   ```bash
   java -cp bin App
   ```

---

## 📁 Project Architecture

Based on the repository layout, here is how the project components are organized:

```text
├── .vscode/          # VS Code workspace settings
├── bin/              # Compiled Java class files (.class)
├── lib/              # External dependencies / libraries (if any)
├── src/              # Source code directory
│   ├── App.java      # Main entry point containing the game launcher
│   └── Dinosaur.java # Core gameplay logic, drawing loop, and input handlers
└── img/              # Game assets (Dino, cacti, tracks, clouds)
```

---

## 🎮 Controls

- **Spacebar / Up Arrow:** Jump over incoming obstacles
- **Down Arrow:** Duck under aerial obstacles (if added)

---

## 📄 License

This project is open-source. Feel free to fork, modify, and improve the gameplay mechanics!
