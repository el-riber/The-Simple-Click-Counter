# The Simple Click Counter

A small Java Swing application that counts how many times a button is clicked.

## Overview

- **Goal:** Build a window that counts how many times a user clicks a button.
- **Technologies:** Java, Java Swing (`JFrame`, `JButton`, `JLabel`, `ActionListener`).

## Requirements Implemented

- Window class `ClickCounter` that extends `JFrame`.
- Window title set to **"My Click Counter"**.
- Window size: **300 pixels width x 200 pixels height**.
- Layout manager: `FlowLayout`.
- Components:
  - `JLabel` initially displaying: **"Number of clicks: 0"**.
  - `JButton` with text: **"Click Me!"**.
- Logic:
  - An `ActionListener` increments an `int count` variable each time the button is clicked.
  - The label text is updated to show the new count.

## How to Run

1. Make sure you have **Java JDK 8+** installed.
2. Clone or download this repository.
3. Open a terminal in the project folder.
4. Compile:

   ```bash
   javac ClickCounter.java
