# Blood Bank & Donor Matcher

A Java Swing GUI desktop application built with Object-Oriented Programming (OOP) principles to manage blood donors and find eligible, blood-group-compatible donors for patients.

## Features
- Add blood donors with name, blood group (`O-`, `O+`, `A-`, `A+`, `B-`, `B+`, `AB-`, `AB+`), and days since last donation.
- Automatic 90-day donation eligibility check.
- Blood group compatibility matcher for recipients.
- Custom exception handling and input validation with GUI dialogs.

## OOP Pillars Implemented
- **Abstraction:** `Person` abstract class defines `getSummary()` and `isReady()`.
- **Encapsulation:** Private fields in `Person` and `Donor` accessed and validated through getters/setters.
- **Inheritance:** `Donor` extends `Person` and reuses parent initialization via `super(...)`.
- **Polymorphism:** `BloodBankService` stores `Person` references in a `List<Person>` and invokes overridden methods at runtime.

## Project Structure
- `src/exception/InvalidInputException.java` — Custom checked exception for invalid inputs.
- `src/model/Person.java` — Abstract base class with encapsulated fields and validation.
- `src/model/Donor.java` — Concrete subclass implementing eligibility and summary logic.
- `src/service/BloodBankService.java` — Donor storage, eligibility filtering, and compatibility rules.
- `src/gui/BloodBankApp.java` — Swing GUI entry point (`main` method).

## How to Run (Eclipse / Command Line)
1. Import or open the project in Eclipse (without `module-info.java`, or add `requires java.desktop;` if using a module).
2. Run `gui.BloodBankApp`.
