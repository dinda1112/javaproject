# Java Language Learning App

A desktop app (Java Swing) that teaches the basics of Java programming. Users read short lessons, take a quiz, earn points and badges, and compare their scores on a leaderboard.

## Features

- **Home screen**: greets the user by name, shows Java tips and links to every other screen.
- **Learn screen**: 12 lessons with explanations, code examples and pictures:
  1. What is Java?
  2. Variables & Data Types
  3. Operators
  4. If / Else and Switch
  5. Loops
  6. Arrays
  7. Methods
  8. Classes & Objects
  9. Interfaces
  10. Inheritance
  11. Polymorphism & Overriding
  12. Encapsulation
- **Quiz screen**: 20 questions of three kinds:
  | Type | Points per correct answer |
  |---|---|
  | Multiple choice | 10 |
  | True / False | 5 |
  | Fill in the blank | 15 |

  Each question is linked to a lesson. After a wrong answer, a **Review Lesson** button opens that lesson.
- **Result screen**: shows the score, points, badge and rank.
- **Badges & Leaderboard screen**: top scores, saved in `scores.txt`.

### Badges (score of one quiz)

| Score | Badge |
|---|---|
| 90% and above | Gold (\*\*\*) |
| 75–89% | Silver (\*\*) |
| 60–74% | Bronze (\*) |
| 40–59% | Beginner |
| Below 40% | Keep Trying |

### Ranks (average of all saved scores)

| Average | Rank |
|---|---|
| 85% and above | Java Master |
| 70–84% | Java Expert |
| 50–69% | Java Coder |
| 25–49% | Java Apprentice |
| Below 25% | Novice |

## How to run

You need the Java JDK (version 8 or newer).

```bash
git clone https://github.com/dinda1112/javaproject.git
cd javaproject
javac *.java
java Main
```

Run the app from the project folder so it can find the `images/` folder and `scores.txt`. When the app starts, it asks for your name. If you leave it empty, your name is "Guest".

## Project structure

| File | What it does |
|---|---|
| `Main.java` | Main window. Each screen is a panel in a `CardLayout`. |
| `LearningModule.java` | Lesson titles, text, code examples and images. Implements `Browsable`. |
| `JavaContent.java` | Java tips shown on the home screen. |
| `QuizModule.java` | The 20 quiz questions, answer checking and scoring. Implements `Assessable`. |
| `Question.java` | Abstract base class for all questions. |
| `MultipleChoiceQuestion.java` | Multiple choice question (extends `Question`). |
| `TrueFalseQuestion.java` | True / False question (extends `MultipleChoiceQuestion`). |
| `FillBlankQuestion.java` | Fill in the blank question (extends `Question`). |
| `StudentProgress.java` | Points, badges, rank, and saving/loading scores. Implements `Gamifiable`. |
| `ScoreRecord.java` | One quiz attempt (one line in `scores.txt`). Implements `Comparable` to sort the leaderboard. |
| `Browsable.java`, `Assessable.java`, `Gamifiable.java` | Interfaces for lessons, the quiz and gamification. |
| `images/` | Lesson pictures and the background image. |

Saved scores go to `scores.txt` (one line per attempt: `name,score,points,badge`). The file is created on the first save and is ignored by git.

## OOP concepts used

- **Interfaces**: `Browsable`, `Assessable`, `Gamifiable`
- **Inheritance**: `Question` → `MultipleChoiceQuestion` → `TrueFalseQuestion`, and `Question` → `FillBlankQuestion`
- **Polymorphism**: the quiz handles every question as a `Question`
- **Abstraction**: `Question` is an abstract class
- **Encapsulation**: private fields with getters
- **Overloading**: `addPoints(int)` and `addPoints(int, int)` in `StudentProgress`
- **File I/O**: scores are saved to and loaded from `scores.txt`

## Team

| Member | Student ID | Part |
|---|---|---|
| Pauland Ipa Philip | 97768 | Home screen, Learn screen |
| Dinda Shalfa | 98731 | Quiz screen |
| Charleston Campbell | 97313 | Result screen, Badges & Leaderboard screen |

All three members tested the app.
