# JetpackCompose101RoomDatabaseMVVMCleanExample
- JetpackCompose101RoomDatabaseMVVMCleanExample

## Main ScreenShot
<img width="234" height="501" alt="image" src="https://github.com/user-attachments/assets/5966e544-fb99-4127-a50c-b93a4d4a18e3" />

---

# 🧱 Jetpack Compose MVVM Clean Architecture – Room Database Example

- This project demonstrates a **Jetpack Compose** Android application integrated with the **Room Persistence Library** for local data storage, following the **MVVM (Model-View-ViewModel) + Clean Architecture** architectural pattern, leveraging Kotlin Coroutines, Flows, and State management for a responsive and modern Android experience.
- It uses **Room Database**, **Hilt for Dependency Injection**, **Coroutines + Flow** for data operations, and a **modern Compose UI** to manage user data.

---

## 📱 Overview

- The app displays a list of users stored in a **Room Database**.  
- You can **add**, **update**, and **delete** users directly from the Compose UI.  
- **MainScreen(viewModel)** is the central composable where all user interactions take place.

---

## 🧩 Features

- 💾 **Room Database Integration** – Stores and retrieves user data locally.  
- 🧠 **MVVM + Clean Architecture** – Clear separation of UI, domain, and data layers.  
- 🔄 **Reactive UI Updates** – User list updates in real time when the database changes.  
- ✅ **Data Persistence** – Data remains intact across configuration changes and app restarts.
- ✨ **Jetpack Compose UI** – Fully declarative UI using Material3 components.  
- 🧵 **Coroutines & Flow Support** – Asynchronous and reactive data updates.  
- 🧰 **Dependency Injection with Hilt** – Provides ViewModels and UseCases cleanly.  
- 🧹 **Single Source of Truth** – Data flows from repository to UI through ViewModel.
- 🚀 **Clean Update Logic** – Automatically updates user age if a user with the same first and last name exists.
- 🧱 **Dynamic List Rendering** – Displays the list of users using a **`LazyColumn`**.

---

## 🧱 Architecture Overview diagram (flow)
This app follows the **MVVM + Repository Pattern**, ensuring clean separation between UI, logic, and data persistence.

```
Presentation Layer (UI + ViewModel)
↓
Domain Layer (Use Cases + Models + Repository Interface)
↓
Data Layer (Room Database + DAO + Repository Implementation)
```
---

### 🧱 **Layers Explained**

#### 🖼️ **1. Presentation Layer**
- Built entirely with **Jetpack Compose**.
- **`MainScreen(viewModel)`** is the main composable that shows users and accepts input.
- **`UserViewModel`** uses **StateFlow** to expose live data updates to Compose.

#### ⚙️ **2. Domain Layer**
- **`UserModel`** represents user data.
- **`UserRepository`** defines abstract operations.
- **`UserUseCases`** groups all CRUD operations into modular, reusable classes.

#### 🗂️ **3. Data Layer**
- **`UserDao`** defines Room database queries.
- **`UserRepositoryImpl`** maps data between **`UserModel`** and database entities.
- **`UserRoomDatabase`** provides the Room database instance.

---

## ⚙️ Key Components

#### 🖼️ **1. Presentation Layer**

| Component | Purpose |
|------------|----------|
| **MainActivity** | Hosts the Compose UI and initializes Hilt ViewModel. |
| **MainScreen()** | Displays all users and provides controls to add, update, or delete. |
| **UserItem()** | A composable card showing user info with a delete button. |
| **UserViewModel** | Handles all logic between UI and domain layer. |

#### ⚙️ **2. Domain Layer**

| Component | Purpose |
|------------|----------|
| **UserUseCases** | Encapsulates business logic for CRUD operations. |
| **UserRepository** | Interface file to define various apis to be implemented in the Data layer in **UserRepositoryImpl** |
| **UserModel** | Data Model to be displayed onto the Screen. |


#### 🗂️ **3. Data Layer**

| Component | Purpose |
|------------|----------|
| **UserRepositoryImpl** | Implementation of various apis which are defined in the Domain layer in **UserRepositoryImpl**. Bridges DAO and UseCases. |
| **UserDao** | Defines Room database queries. |
| **UserRoomDatabase** | Abstract class that provides DAO instance. |
| **User** | Data Model to be stored in the database translates to various columns in the table |

---

## 🧠 How It Works


1. User enters **first name**, **last name**, and **age**.  
2. Press **“Add / Update User”**:
   - If user exists (same first + last name) → updates age.
   - Else → creates new user.
3. Data automatically updates through **Flow** and reflects in the UI.
4. **“Delete All Users”** clears all entries.
5. Each user card includes a **“Delete”** button for individual removal.

---

## 🛠️ Dependencies Used

Add these dependencies in your **`build.gradle.kts`** (Module: app):

```kotlin
// Jetpack Compose
implementation("androidx.compose.ui:ui")
implementation("androidx.compose.material3:material3")
implementation("androidx.activity:activity-compose")

// Lifecycle & ViewModel
implementation("androidx.lifecycle:lifecycle-runtime-ktx")
implementation("androidx.lifecycle:lifecycle-viewmodel-compose")

// Room Database
implementation("androidx.room:room-runtime")
kapt("androidx.room:room-compiler")
implementation("androidx.room:room-ktx")

// Dependency Injection (Hilt)
implementation("com.google.dagger:hilt-android")
kapt("com.google.dagger:hilt-android-compiler")

// Kotlin Coroutines
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android")

// Other
implementation("androidx.navigation:navigation-compose")
```

Also enable **KAPT** in your **`build.gradle.kts`**:

```
plugins {
	alias(libs.plugins.hilt)
    kotlin("kapt")
}
```
---

## 📱 UI Preview
| Action | Description |
|---------|-------------|
| ➕ Add User | Adds a new user to the Room database. |
| 🔁 Update User | Updates the age if a user with the same name exists. |
| ❌ Delete | Removes an individual user. |
| 🧹 Delete All | Clears all users from the database. |

---

## 🧾 Example Workflow

| Action | Result |
|---------|---------|
| Add `John Doe, 25` | Adds new user |
| Add `Sarah Lee, 30` | Adds another user |
| Add `John Doe, 26` | Updates John’s age to 26 |
| Press `Delete All Users` | Clears all users |

---

## 🛠️ Tech Stack
- **Platforms:** Android [![Android](https://img.shields.io/badge/Android-13%2B-brightgreen?logo=android)](https://developer.android.com/)
- **Languages:** Kotlin [![Kotlin](https://img.shields.io/badge/Kotlin-1.9.0-blue?logo=kotlin)](https://kotlinlang.org/)
- **UI Framework:** Jetpack Compose [![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-UI-orange?logo=jetpackcompose)](https://developer.android.com/jetpack/compose)
- **Dependency Injection:** Dagger Hilt [![Hilt](https://img.shields.io/badge/Hilt-DI-9cf?logo=dagger)](https://dagger.dev/hilt/)
- **Architecture:** MVVM + Clean Architecture
- **Database:** Room [![Room](https://img.shields.io/badge/Room-Database-yellow?logo=android)](https://developer.android.com/training/data-storage/room)
- **Async Handling:** Coroutines & Flow
- **State Management:** StateFlow, remember, mutableStateOf

[![License: MIT](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)

---

## 🧠 UML Diagram (To be updated)
<img width="1175" height="1458" alt="image" src="https://github.com/user-attachments/assets/24819922-8aa0-45cf-b2eb-c146f51e242d" />

