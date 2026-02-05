# 📝 Modern To-Do List App (Jetpack Compose + Room)

A modern, professionally architected Android application built with **Kotlin**, **Jetpack Compose (Material 3)**, and **Room Database**. This project demonstrates Clean Architecture principles, reactive data flow, and modern UI design with gradient aesthetics.

## 📱 Screenshots

<p align="center">
  <img src="screenshots/tickdone_s1.png" width="250"/>
  <img src="screenshots/todo_add_task.png" width="250"/>
  <img src="screenshots/todo_comlete_task.png" width="250"/>
</p>

## ✨ Features

* **Modern UI/UX:** Built entirely with **Jetpack Compose** using Material 3 components.
* **Custom Aesthetics:** Features a custom linear gradient background and glassmorphism-style cards for completed tasks.
* **Local Persistence:** Uses **Room Database** for offline data storage.
* **Reactive Data Layer:** Real-time UI updates using **Kotlin Flows** and **StateFlow**.
* **MVVM Architecture:** Clean separation of concerns between UI, ViewModel, and Data layers.
* **Task Prioritization:** Auto-sorting based on completion status.

---

## 🛠 Tech Stack & Libraries

* **Language:** [Kotlin](https://kotlinlang.org/)
* **UI Toolkit:** [Jetpack Compose](https://developer.android.com/jetpack/compose) (Material 3)
* **Database:** [Room Database](https://developer.android.com/training/data-storage/room) (SQLite abstraction)
* **Architecture:** MVVM (Model-View-ViewModel)
* **Concurrency:** Coroutines & Flow
* **Dependency Injection:** Manual DI (Demonstrating core understanding) / *Ready for Hilt migration*

---

## 🏗 Architecture

The app follows the **MVVM (Model-View-ViewModel)** architectural pattern to ensure code testability and maintainability.

1.  **Data Layer (`data/`)**:
    * **Entity:** Defines the `Todo` table structure.
    * **DAO:** Defines database operations (Insert, Delete, Query) returning `Flow`.
    * **Database:** Room database instance management.
2.  **UI Layer (`ui/`)**:
    * **ViewModel:** Holds `StateFlow` for the UI, handles business logic, and communicates with the Repository/DAO.
    * **Composables:** Stateless UI components (`TodoItem`) and Screens (`TodoListScreen`) that react to state changes.
  
  
## 🚀 How to Run

1.  Clone the repository:
    ```bash
    git clone https://github.com/Cloud-Skylark/TickDone
    ```
2.  Open the project in **Android Studio**.
3.  Sync the project with Gradle files.
4.  Run on an Emulator or Physical Device.

---

## 👤 Author

**Badal Ahire**
* **Role:** Android Developer / BCA Student
* **Email:** badalahire19@gmail.com
* **LinkedIn:** https://www.linkedin.com/in/badal-ahire-45977b294
* **GitHub:**  https://github.com/Cloud-Skylark 

---

> *This project was built to demonstrate proficiency in modern Android development standards.*

