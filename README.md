# MVI Architecture Demo with Jetpack Compose

An educational Android project demonstrating different approaches to implementing the Model-View-Intent (MVI) architecture pattern using Kotlin and Jetpack Compose.

## 🎯 Purpose

This repository serves as a comprehensive guide to MVI architecture, with each branch showcasing a different implementation approach. Perfect for developers learning MVI or comparing different patterns.

## 📚 Branch Overview

Each branch demonstrates a unique MVI implementation:

### `mvi-sealed-uistate-intentstate`
- **Approach**: Dual state pattern with sealed classes
- **Features**: 
  - Separate `UIState` sealed class for UI rendering
  - Separate `IntentState` sealed class for user actions

### `mvi-sealed-uistate-only`
- **Approach**: Single sealed class for UI state
- **Features**:
  - Unified `UIState` sealed class
  - Intents handled as a function call
  - Simplified state management

### `mvi-dataclass-uistate-only`
- **Approach**: Data class for UI state
- **Features**:
  - Single `UIState` data class with properties
  - Easy state updates using `copy()`

### `mvi-side-effects-toast-event`
- **Approach**: Side effects handling with SharedFlow
- **Features**:
  - `StateFlow` for UI state management
  - `SharedFlow` for one-time events (Toast messages)
  - Demonstrates event handling on item clicks

## 🛠 Tech Stack

- **Language**: Kotlin
- **UI**: Jetpack Compose
- **Architecture**: MVI (Model-View-Intent)
- **DI**: Hilt
- **Coroutines**: Flow, StateFlow, SharedFlow

## 🚀 Getting Started

1. Clone the repository:
```bash
git clone https://github.com/maiSamirMohammad/MVI.git
```

2. Checkout the branch you want to explore:
```bash
git checkout mvi-sealed-uistate-intentstate
```

3. Open in Android Studio and run

## 📖 Learning Path

Recommended order for exploring branches:

1. Start with `mvi-sealed-uistate-intentstate` to understand the dual-state approach
2. Move to `mvi-sealed-uistate-only` to see simplified single-state pattern
3. Check `mvi-dataclass-uistate-only` for data class alternative
4. Finally explore `mvi-side-effects-toast-event` to learn about side effects handling

## 🎓 Key Concepts Covered

- **State Management**: Different approaches to modeling UI state
- **Intent Handling**: Processing user actions in MVI
- **Side Effects**: Managing one-time events vs persistent state
- **Sealed Classes vs Data Classes**: When to use each approach
- **Flow Types**: StateFlow vs SharedFlow usage patterns

## 🤝 Contributing

Feel free to open issues or submit PRs to add more MVI pattern variations!

## 👨‍💻 Authors

- **Eslam Basher** - [LinkedIn](https://www.linkedin.com/in/eslam-basher/)
- **Mai Samir** - [LinkedIn](https://www.linkedin.com/in/mai-elbanna/)

---

⭐ Star this repo if you find it helpful for learning MVI architecture!
