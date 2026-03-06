# App 2 - App-to-App Navigation

This is the second application in the **App-to-App Navigation** project. It demonstrates how to navigate from one Android application to another using explicit Intents.

## Features
- Displays a simple UI with a button.
- Navigates back to **App 1** when the button is clicked.

## How it Works
The navigation to App 1 is performed using an explicit `Intent` by specifying the target package name and the target activity class:

```kotlin
val intent = Intent().apply {
    setClassName("com.stewardapostol.app1", "com.stewardapostol.app1.MainActivity")
}
startActivity(intent)
```

## Requirements
- **App 1** must be installed on the device for the navigation to succeed.
- Both apps use the same shared logic for explicit intent-based navigation.

## Installation
1. Build and install **App 1**.
2. Build and install **App 2**.
3. Launch **App 2** and click "Go to App 1".

https://github.com/user-attachments/assets/d35590e4-4dc2-44df-9cb5-0fc39598645c

