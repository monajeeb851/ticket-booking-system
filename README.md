# Software Testing Semester Project Starter

This repository contains the setup and templates for the semester Ticket Booking System project. It provides configuration and guidance only. It does **not** provide solutions to the assessed requirements.

## Quick start

### Requirements

- Java 17 or later
- Maven 3.9 or later
- Git

Check your installation:

```bash
java -version
mvn -version
git --version
```

Run all tests:

```bash
mvn clean test
```

Generate the optional JaCoCo report:

```bash
mvn clean test jacoco:report
```

The HTML report will be available at `target/site/jacoco/index.html`.

## Where to work

- Production code: `src/main/java/edu/course/booking/`
- Test code: `src/test/java/edu/course/booking/`
- Report and submission templates: `docs/templates/`
- Student guides: `docs/guides/`

You may add small supporting classes and packages when needed. Do not add a GUI, database, REST API, or real external integrations.

## Suggested workflow

1. Read `PROJECT_SPECIFICATION.md`.
2. Add all team members to the repository.
3. Complete `docs/templates/TEAM_CONTRIBUTION_MATRIX.md` as work progresses.
4. For TDD work, commit the failing test, the minimum implementation, and any meaningful refactoring.
5. Run `mvn clean test` before pushing.
6. Complete the report, manifest, AI declaration/log, and checklist.
7. Create the Moodle submission using the script in `scripts/` or the equivalent commands in the submission guide.

## Important

- Do not commit passwords, tokens, private data, or build output.
- All group members must make meaningful commits from their own accounts.
- AI-assisted work must be reviewed, verified, and disclosed as required by the specification.
- The submitted commit hash must match the assessed repository state.

Ticket Booking System
Project Overview
This project is developed for the Software Testing course at The Hashemite University. It implements a simple ticket booking system to demonstrate software testing concepts, including Test-Driven Development (TDD), Dependency Injection, unit testing, and mocking.

## Milestone 1 Features

    Successful ticket booking.
    Invalid booking request handling.
    Sold-out event handling.
    Payment failure handling.


## Technologies

    Java 17
    Apache Maven
    JUnit 5
    Mockito
    Git and GitHub


## System Design
- The BookingManager receives its dependencies through constructor dependency injection:

    IPaymentGateway
    IEventRepository
    INotificationService


- These dependencies are mocked during unit testing.

- Running the Tests
- Run the following command from the project root:

Milestone 1 Test Results
| Test Suite | Tests | Passed |
|---|---:|---:|
| BookingManagerTest | 14 | 14 |
| EvenNumberCheckerTest | 4 | 4 |
| Total | 18 | 18 |

- Failures: 0

- Errors: 0

- Skipped: 0

## Project Scope
The project focuses on booking logic and software testing. External services are simulated using Mockito. No graphical user interface, database, or real payment integration is included as requested.

## Milestone 2
Requires JDK 17 and Maven. Run from the directory containing pom.xml.

    mvn clean test
    mvn test "-Dtest=DiscountCalculatorTest,DiscountCalculatorFocusedTest"
    mvn test "-Dtest=BookingManagerTest#shouldChargeDiscountedAmount"

Discounts are integer percentages capped at 15. Fractional cents are
discarded from the discount before subtraction. For example 505 at 7%
costs 470 cents. The four-argument request uses NEW, 0 orders and false.
Design and coverage evidence: docs/m2/.

## Milestone 2
Requires JDK 17 and Maven. Run from the directory containing pom.xml.

    mvn clean test
    mvn test "-Dtest=DiscountCalculatorTest,DiscountCalculatorFocusedTest"
    mvn test "-Dtest=BookingManagerTest#shouldChargeDiscountedAmount"

Discounts are integer percentages capped at 15. Fractional cents are
discarded from the discount before subtraction. For example 505 at 7%
costs 470 cents. The four-argument request uses NEW, 0 orders and false.
Design and coverage evidence: docs/m2/.

## Milestone 2
Requires JDK 17 and Maven. Run from the directory containing pom.xml.

    mvn clean test
    mvn test "-Dtest=DiscountCalculatorTest,DiscountCalculatorFocusedTest"
    mvn test "-Dtest=BookingManagerTest#shouldChargeDiscountedAmount"

Discounts are integer percentages capped at 15. Fractional cents are
discarded from the discount before subtraction. For example 505 at 7%
costs 470 cents. The four-argument request uses NEW, 0 orders and false.
Design and coverage evidence: docs/m2/.
