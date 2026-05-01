# Smart Device Firmware: Static Method References (JavaBasics_Task_369_V0.1)

## 📖 Description
Efficiency and readability are crucial in firmware development. This project explores **Method References**, a shorthand notation for a lambda expression that executes a single method. Instead of writing a manual transformation logic, we use a reference to the static `Integer.toHexString` method. This demonstrates how to leverage existing Java Standard Library functions within a functional programming context to produce clean, maintainable code.

## 📋 Requirements Compliance
- **Standard Tooling**: Utilized `java.util.function.Function<Integer, String>` to define the conversion contract.
- **Method Reference**: Applied the `Class::staticMethod` syntax (`Integer::toHexString`) for maximum conciseness.
- **Data Transformation**: Converted a decimal integer into its hexadecimal string equivalent.
- **Validation**: Verified the converter using the value 255 (expected "ff").

## 🚀 Architectural Stack
- Java 8+ (Functional Interfaces, Static Method References)

## 🏗️ Implementation Details
- **Function<Integer, String>**: The converter interface.
- **FirmwareLauncherApp**: The entry point simulating device diagnostic logging.

## 📋 Expected result
```text
ff
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_369/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── FirmwareLauncherApp.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import java.util.function.Function;

public class FirmwareLauncherApp {

    public static void main(String[] args) {

        Function<Integer, String> hexConverter = Integer::toHexString;

        String hexCode = hexConverter.apply(255);

        System.out.println(hexCode);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
