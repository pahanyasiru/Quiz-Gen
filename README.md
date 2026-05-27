# Quiz-Gen 🚀

Quiz-Gen is a robust, full-stack desktop application designed to dynamically generate, manage, and evaluate customized educational quizzes. Originally engineered as an integrated subsystem for the commercial tuition platform **GeniusGen.lk**, this standalone desktop utility provides educators with an automated workflow to manage question banks and assess student performance.

---

## 🛠️ Tech Stack & Architecture

* **Language:** Java (JDK 22)
* **GUI Framework:** Java Swing
* **Database:** MySQL (Relational Database Management)
* **Architecture Pattern:** Modular Object-Oriented Design (OOP)
* **Build Tool:** NetBeans Ant Build System

---

## ✨ Key Features

* **Dynamic Quiz Generation:** Automated randomization algorithms to compile unique quiz variants based on difficulty and topic categories.
* **Diverse Question Structures:** Built-in panels supporting Multiple Choice Questions (MCQs), Essay submissions, True/False evaluation, and Short Answer parsing.
* **Relational Database Backend:** Secure storage of persistent question pools, user credentials, and historical quiz attempts using optimized MySQL structures.
* **Modern UI/UX UI:** Fully themed desktop interface utilizing `FlatIntelliJLaf` for a clean, sleek, and streamlined user layout.
* **Real-time Evaluation Engine:** Instant grading pipelines for objective question formats with automated results compilation panels.

---

## 📂 Project Structure

```text
Quiz Gen/
│
├── src/
    └── lk/geniusgen/quizgen/
        ├── connection/      # Database driver connectivity managers
        ├── dialogs/         # Custom UI popups and modal alerts
        ├── entity/          # Object-relational data models (POJOs)
        ├── gui/             # GUI of the application
        ├── panels/          # Dynamic dashboard view states (MCQ, Essay, Results)
        ├── util/            # Helper classes and application constants
        └── validation       # Validates the inputs while logging in.
