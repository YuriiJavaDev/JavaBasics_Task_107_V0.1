# Personal Greeter (JavaBasics_Task_107_V0.1)

## 📖 Description
This project simulates a personal greeting feature for an interactive application. It focuses on creating a specialized function that addresses users by their name, demonstrating how to implement static methods with parameters to enhance user interaction.

## 📋 Requirements Compliance
**Create a personalized greeting function and verify its output.**

**Requirements:**
- Create a class `PersonalGreeter`.
- Implement a static method `welcomeNewUser` that accepts a `String userName`.
- The method must print: "We welcome you, " followed by the name.
- Call `welcomeNewUser` from `main` with the name "Anna".

## 🚀 Architectural Stack
- **Static Method Logic**: Using the `static` keyword to allow method invocation without class instantiation.
- **Parametric Input**: Passing dynamic string data into a method to process specific user information.

## 🏗️ Implementation Details
- **Static Invocation**: The `welcomeNewUser` method is called directly within the `main` block, showcasing simple procedural execution within a class.
- **String Handling**: The logic uses console output combined with string variables to form a complete greeting.

## 📋 Expected result
```text
We welcome you, Anna!
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── PersonalGreeter.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

public class PersonalGreeter {
    public static void main(String[] args) {
        welcomeNewUser("Anna");
    }

    public static void welcomeNewUser(String userName) {
        System.out.println("We welcome you, " + userName + "!");
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
