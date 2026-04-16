# Universal Payment System: Polymorphic Processing (JavaBasics_Task_335_V0.1)

## 📖 Description
Modern retail requires the ability to process multiple payment methods seamlessly. This project implements a **Flexible Payment System** leveraging Java's polymorphic capabilities. By defining an abstract `Payment` class, we establish a common contract for all financial transactions. The `CashPayment` and `OnlinePayment` subclasses provide specific implementations of the `process()` method. The project highlights the use of a base-type array to store and iterate through different payment objects, triggering their unique behaviors through a single unified loop.

## 📋 Requirements Compliance
- **Abstract Foundation**: Created a `Payment` class to serve as a template for all payment logic.
- **Method Implementation**: Realized specific processing messages for both Cash and Online methods.
- **Polymorphic Array**: Utilized a `Payment[]` array to manage diverse transaction types.
- **Iterative Logic**: Proven that a single `for` loop can coordinate specialized behaviors across multiple subclasses.

## 🚀 Architectural Stack
- Java 8+ (Abstract Classes, Inheritance, Polymorphism, Arrays)

## 🏗️ Implementation Details
- **Payment**: The abstract base defining the transaction contract.
- **CashPayment**: A concrete class for physical currency processing.
- **OnlinePayment**: A concrete class for digital transaction processing.
- **PaymentLauncherApp**: Entry point. The system orchestrator demonstrating the polymorphic array.

## 📋 Expected result
```text
Cash Payment
Online Payment
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_335/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── PaymentLauncherApp.java
    │                 └── payment/
    │                     ├── methods/
    │                     │   ├── CashPayment.java
    │                     │   └── OnlinePayment.java
    │                     └── Payment.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.payment.Payment;
import com.yurii.pavlenko.payment.methods.CashPayment;
import com.yurii.pavlenko.payment.methods.OnlinePayment;

public class PaymentLauncherApp {

    public static void main(String[] args) {

        Payment[] payments = new Payment[] {
                new CashPayment(),
                new OnlinePayment()
        };

        for (Payment payment : payments) {
            payment.process();
        }
    }
}
```
```java
package com.yurii.pavlenko.payment;

public abstract class Payment {
    public abstract void process();
}
```
```java
package com.yurii.pavlenko.payment.methods;

import com.yurii.pavlenko.payment.Payment;

public class CashPayment extends Payment {

    @Override
    public void process() {
        System.out.println("Cash Payment");
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
