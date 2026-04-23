# OnSite Toolkit

OnSite Toolkit is an Android app built for field techs and network engineers who need quick access to practical tools while working onsite.

## Overview

This app was created as a lightweight mobile toolkit for common onsite support and networking tasks. The current version includes a CIDR calculator, a searchable ports reference, and troubleshooting checklists for common issues.

## Features

### CIDR Calculator
- Enter an IPv4 address and CIDR prefix
- View subnet mask
- View network address
- View broadcast address
- View first and last usable addresses
- View total addresses and usable hosts

### Common Ports Reference
- Search common network ports and services
- Browse a clean card-based list
- Expand entries to view descriptions

### Troubleshooting Checklists
- View common onsite issue categories
- Expand a checklist to see troubleshooting steps
- Check off steps during troubleshooting

## Screenshots

### CIDR Calculator
![CIDR Calculator](screenshots/calculator.jpg)

### Common Ports Reference
![Common Ports Reference](screenshots/ports.jpg)

### Troubleshooting Checklists
![Troubleshooting Checklists](screenshots/checklists.jpg)

## Built With
- Kotlin
- Jetpack Compose
- Material 3
- Android Studio

## Why This Project
This project was built to create something practical, relevant, and easy to demo for real-world field support and network engineering work. The goal was to make a simple app that could actually be useful during onsite troubleshooting.

## Getting Started

### Prerequisites
- Android Studio
- Android device or emulator
- Minimum SDK supported by the project

### Run Locally
1. Clone the repository
2. Open the project in Android Studio
3. Allow Gradle to sync
4. Run the app on an emulator or connected Android device

## Current Screens
- Calculator
- Ports
- Checklists

## Future Improvements
- Copy results to clipboard
- Save favorite ports
- Persist checklist progress
- Add more troubleshooting categories
- Add launcher icon polish
- Improve adaptive layouts for more screen sizes

## Repository Structure

```text
app/src/main/java/com/koltfisher/onsitetoolkit
├── data
├── model
├── ui
│   ├── navigation
│   └── screens
└── util
```

# Author

## Kolton Fisher