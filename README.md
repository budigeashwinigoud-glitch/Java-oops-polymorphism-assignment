# Java OOP Assignments

A collection of four Java programs demonstrating the four core pillars of Object-Oriented Programming: **Encapsulation**, **Inheritance**, **Abstraction**, and **Polymorphism**.

---

## Programs Overview

### 1. Bank Account Management (`Encapsulation & Inheritance`)
* **Classes:** `BankAccount` and derived account subclasses
* **Description:** Models core banking operations—such as deposits, withdrawals, and balance checks—inside a base `BankAccount` class. Demonstrates data hiding through controlled field access and extends shared functionality to specialized account types.

### 2. Real Estate Property Hierarchy (`Inheritance`)
* **Classes:** `Property`, `ResidentialProperty`, `CommercialProperty`, `RealEstateTest`
* **Description:** Implements hierarchical inheritance where `Property` holds common real estate attributes and methods, while `ResidentialProperty` and `CommercialProperty` extend the base class with category-specific details. Verified via `RealEstateTest`.

### 3. Vehicle & Course Systems (`Abstraction`)
* **Classes:** Abstract `Vehicle` and `Course` base classes with concrete subclasses
* **Description:** Defines generalized templates using `abstract` classes and methods, requiring concrete subclasses to implement domain-specific behaviors for vehicles and courses.

### 4. Payment System Domain — ASGN402 (`Polymorphism & Method Overriding`)
* **Classes:** `Payment`, `CreditCardPayment`, `PayPalPayment`, `PaymentTest`
* **Description:** Demonstrates runtime polymorphism (dynamic method dispatch) and method overriding:
  * **`Payment` (Base Class):** Defines `process_payment(amount)` and `get_payment_details()`.
  * **`CreditCardPayment`:** Adds `card_number` and overrides payment processing and detail display for card transactions.
  * **`PayPalPayment`:** Adds `email_address` and overrides payment processing and detail display for PayPal accounts.
  * **`PaymentTest`:** Executes overridden methods both through direct subclass instances and via parent `Payment` references.

---

## How to Compile & Run

1. Open a terminal in the repository folder.
2. Compile any program using `javac`:
   ```bash
   javac PaymentTest.java
