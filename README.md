# Savings Goal Tracker

Track your savings goals, add contributions, and view progress. Built with **Kotlin**, **Jetpack Compose**, and **Hilt**. Data is stored locally using **SharedPreferences**.

---

## How to Run the App

1. Clone the repo: `git clone [<repo-url>](https://github.com/JMDev2/Savings-Goal-Tracker.git)`  
2. Open in **Android Studio** and let **Gradle sync**.  
3. Run on an **emulator** or **device**.  
4. Navigate screens:  
   - **Home:** View all goals.  
   - **Add Goal:** Add a new goal (name & amount mandatory).  
   - **Goal Details:** Add contributions, track contributions, see totals - Click on each goal to see the details and to contribute.

---

## Architecture Overview

- **MVVM:**  
  - **Model:** `SavingsGoal`, `Contribution`, `PrefsManager`.  
  - **ViewModel:** `GoalViewModel` (handles saving, refreshing goals).  
  - **View:** Compose screens (`HomeScreen`, `AddGoalScreen`, `GoalDetailsScreen`).  
- **Navigation:** Jetpack Compose `NavHost`.  
- **DI:** Hilt for injecting ViewModel and PrefsManager.

---

## Assumptions
- Offline, single-user app.  

---

## Trade-offs & Limitations

- SharedPreferences may not scale for large datasets.  
- Manual refresh needed to see new goals immediately.  
- Minimal input validation.

