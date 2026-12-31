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

Milestone 2 - Model-Driven Test Design

Milestone 2 extends the Ticket Booking System with customer-based discounts and model-driven automated testing.

The extension introduces Input Space Partitioning (ISP), constrained pair-wise coverage, parameterized testing, and focused exception testing.

Technologies
- Java 17
- Maven
- JUnit 5
- Mockito
- JaCoCo
- Git and GitHub

System Components
- BookingManager: Coordinates the booking workflow
- BookingRequest: Contains booking and customer information
- BookingResult: Represents the booking outcome
- Booking: Represents a successful booking
- CustomerType: Defines customer categories
- DiscountCalculator: Calculates discount percentages
- IPaymentGateway: Processes customer payments
- IEventRepository: Checks availability and records bookings
- INotificationService: Sends booking confirmations

Customer Information
BookingRequest contains three additional customer characteristics:
- customerType
- totalOrdersInLastYear
- subscribedToNewsletter

Supported customer types:
- NEW
- REGULAR
- PREMIUM

Legacy four-argument requests default to a NEW customer with zero previous orders and no newsletter subscription.

Discount Rules
- Base discount: 5%
- Newsletter subscription: +2%
- NEW customer: +0%
- REGULAR customer: +3%
- PREMIUM customer: +5%
- 10 or more previous orders: +5%
- Maximum discount: 15%

Invalid and Infeasible Inputs
DiscountCalculator throws IllegalArgumentException for the following cases:
- Null customer type
- Negative order count
- NEW customers with 10 or more orders

BookingManager also validates customer information before accessing external dependencies.

Payment Calculation
subtotalInCents = ticketQuantity * pricePerTicketInCents
discountInCents = subtotalInCents * discountPercentage / 100
finalAmountInCents = subtotalInCents - discountInCents

Integer division discards fractional cents from the discount amount. For example, a subtotal of 505 cents with a 7% discount produces a discount of 35 cents and a final payment of 470 cents.

Running the Project
Ensure that Java 17 and Maven are installed. Run the following commands from the project root:
- java -version
- mvn -version
- mvn clean test

Running Individual Test Suites
- Parameterized discount tests: mvn clean test "-Dtest=DiscountCalculatorTest"
- Focused discount tests: mvn clean test "-Dtest=DiscountCalculatorFocusedTest"
- Booking workflow tests: mvn clean test "-Dtest=BookingManagerTest"
- Discount integration test: mvn clean test "-Dtest=BookingManagerTest#shouldChargeDiscountedAmount"

Automated Testing Strategy
The automated test suite includes:
- Milestone 1 regression tests
- Input Space Partitioning
- Feasible pair-wise combinations
- JUnit 5 parameterized tests
- Invalid and infeasible input tests
- Maximum discount tests
- Discounted payment integration testing
- Mockito interaction verification

Verified Test Results
Verified implementation commit: 8f9ee94
- BookingManagerTest: 15
- DiscountCalculatorTest: 6
- DiscountCalculatorFocusedTest: 5
- EvenNumberCheckerTest: 4
- Total: 30

The verified implementation produced zero failures, zero errors, and zero skipped tests. The count includes four starter example tests.

Coverage Report
After executing the Maven test command, the configured JaCoCo plugin generates an HTML report. The report can be viewed locally at target/site/jacoco/index.html.

Milestone 2 Documentation
- docs/m2/design.md: System design and development evidence
- docs/m2/isp.md: Input space partitioning
- docs/m2/pairwise.md: Pair-wise model and coverage evidence
- docs/m2/verification.md: Test results and team contributions
- docs/m2/report.pdf: Final cumulative milestone report

Project Scope
The project focuses on software testing and testable design. External payment, notification, and repository dependencies are replaced with test doubles during unit testing. No real payment gateway, database, web application, or deployment environment is required.
