# Parameterized Test Verification and Team Contributions

## 1. Verification Overview

Milestone 2 extends the Ticket Booking System with
customer-based discount calculation and model-driven
automated testing.

The verification activities cover the following areas:

- Input Space Partitioning (ISP)
- Feasible pair-wise combinations
- Discount calculation
- Invalid and infeasible inputs
- Maximum discount enforcement
- Discounted payment integration
- Regression testing of Milestone 1 behaviors

JUnit 5 is used for automated testing, Mockito is used
for interaction verification, and Maven is used to
execute the test suite.

## 2. Parameterized Test Design

The DiscountCalculatorTest class uses a single JUnit 5
parameterized test with @CsvSource.

Each CSV row represents one feasible test case and
produces one independent test invocation.

The test receives four parameters:

- Customer type
- Total orders in the last year
- Newsletter subscription status
- Expected discount percentage

The expected results are calculated independently from
the specified discount rules.

The production DiscountCalculator implementation is
not used to generate the expected values.

### 2.1 Parameterized Test Cases

| ID  | Customer Type | Orders | Newsletter | Expected Discount |
| --- | ------------- | -----: | ---------- | ----------------: |
| P1  | NEW           |      0 | false      |                5% |
| P2  | NEW           |      9 | true       |                7% |
| P3  | REGULAR       |      9 | true       |               10% |
| P4  | REGULAR       |     10 | false      |               13% |
| P5  | PREMIUM       |      0 | false      |               10% |
| P6  | PREMIUM       |     10 | true       |               15% |

The six test cases correspond to the feasible pair-wise
model documented in pairwise.md.

They cover all 15 feasible pairs of valid input blocks.

### 2.2 Independent Expected Result Calculation

The expected discount is determined using the following
rules:

| Rule                                 | Discount |
| ------------------------------------ | -------: |
| Base discount                        |       5% |
| Newsletter subscription              |       2% |
| NEW customer bonus                   |       0% |
| REGULAR customer bonus               |       3% |
| PREMIUM customer bonus               |       5% |
| Loyalty bonus for at least 10 orders |       5% |
| Maximum discount                     |      15% |

The maximum discount is applied after calculating all
applicable bonuses.

| ID  | Manual Calculation     | Expected |
| --- | ---------------------- | -------: |
| P1  | 5 + 0 + 0 + 0          |       5% |
| P2  | 5 + 0 + 2 + 0          |       7% |
| P3  | 5 + 3 + 2 + 0          |      10% |
| P4  | 5 + 3 + 0 + 5          |      13% |
| P5  | 5 + 5 + 0 + 0          |      10% |
| P6  | min(15, 5 + 5 + 2 + 5) |      15% |

### 2.3 Manual Calculation Example

Test case P4 represents a REGULAR customer with
10 orders and no newsletter subscription.

- Base discount = 5%
- REGULAR customer bonus = 3%
- Newsletter bonus = 0%
- Loyalty bonus = 5%

Expected discount = 5 + 3 + 0 + 5 = 13%.

The calculated value is below the maximum discount
limit, so the final expected result is 13%.

Test case P6 represents a PREMIUM customer with
10 orders and an active newsletter subscription.

The calculated discount is 17%.

Since the maximum permitted discount is 15%, the
expected result is limited to 15%.

## 3. Focused Test Verification

Additional focused tests verify invalid inputs,
infeasible combinations, and the maximum discount.

These cases are tested separately from the feasible
pair-wise parameterized test.

| Test                     | Input              | Expected Result          |
| ------------------------ | ------------------ | ------------------------ |
| Negative orders          | REGULAR, -1, false | IllegalArgumentException |
| Null customer type       | null, 0, false     | IllegalArgumentException |
| Infeasible customer      | NEW, 10, false     | IllegalArgumentException |
| Above maximum discount   | PREMIUM, 11, true  | 15%                      |
| Exactly maximum discount | PREMIUM, 10, false | 15%                      |

All five focused tests passed after implementation.

## 4. RED and GREEN Verification Evidence

### 4.1 Initial Calculator Contract

Commit: be0e59b

The initial DiscountCalculator contract returned zero.

This allowed the test classes to compile and execute
before the discount calculation rules were implemented.

### 4.2 RED Verification

Parameterized test commit: b58e3b9

Focused test commit: 48d2a9e

Combined RED commit: 726a01e

Compilation command:

```bash
mvn clean test-compile
```

Compilation result: BUILD SUCCESS

Test execution command:

```bash
mvn test "-Dtest=DiscountCalculatorTest,DiscountCalculatorFocusedTest"
```

Observed results:

| Metric         | Result |
| -------------- | -----: |
| Tests executed |     11 |
| Failures       |     11 |
| Errors         |      0 |
| Skipped        |      0 |

The six parameterized test cases failed because the
calculator returned zero instead of the required
discount percentages.

The three exception tests failed because the calculator
did not reject invalid or infeasible input.

The remaining two focused tests failed because the
calculator returned zero instead of 15%.

These results establish a behavioral RED state after
successful compilation.

### 4.3 GREEN Verification

Implementation commit: 47995ea

The discount calculation rules, input validation,
loyalty bonus, newsletter bonus, customer-type bonus,
and maximum discount were implemented.

Test execution command:

```bash
mvn clean test "-Dtest=DiscountCalculatorTest,DiscountCalculatorFocusedTest"
```

Observed results:

| Metric         | Result |
| -------------- | -----: |
| Tests executed |     11 |
| Passed         |     11 |
| Failures       |      0 |
| Errors         |      0 |
| Skipped        |      0 |

Build result: BUILD SUCCESS

The complete test suite at this development stage
contained 43 passing tests, including a supplementary
booking-level test suite that was subsequently removed.

## 5. Booking Integration Verification

The booking integration test verifies that the payment
gateway receives the discounted final amount.

| Stage                            | Commit  |
| -------------------------------- | ------- |
| Integration RED                  | 69cbf57 |
| Supplementary test suite removal | 4ceedc7 |
| Integration GREEN                | d521c8f |
| Refactoring                      | 8f9ee94 |

The integration test uses a NEW customer with zero
orders and an active newsletter subscription.

| Property            |     Value |
| ------------------- | --------: |
| Ticket quantity     |         1 |
| Ticket price        | 505 cents |
| Discount percentage |        7% |
| Discount amount     |  35 cents |
| Expected payment    | 470 cents |

During the RED stage, the actual payment amount was
505 cents instead of 470 cents.

After integrating the discount calculation into
BookingManager, the payment gateway received the
correct discounted amount.

The calculation uses integer division to discard
fractional cents.

## 6. Full Test Suite Verification

Verified implementation commit:

8f9ee94fe3ca61165aee34fcf5a0709e15ed440d

Execution command:

```bash
mvn clean test
```

### 6.1 Test Results by Class

| Test Class                    | Executed | Passed | Failures | Errors | Skipped |
| ----------------------------- | -------: | -----: | -------: | -----: | ------: |
| BookingManagerTest            |       15 |     15 |        0 |      0 |       0 |
| DiscountCalculatorTest        |        6 |      6 |        0 |      0 |       0 |
| DiscountCalculatorFocusedTest |        5 |      5 |        0 |      0 |       0 |
| EvenNumberCheckerTest         |        4 |      4 |        0 |      0 |       0 |
| Total                         |       30 |     30 |        0 |      0 |       0 |

Build result: BUILD SUCCESS

The verified suite contains 26 booking-project tests
and four starter example tests.

The 15 BookingManagerTest invocations include the
original Milestone 1 booking tests and the new
discounted-payment integration test.

The supplementary OmarEncodingTest suite was removed
in commit 4ceedc7.

This removed 14 additional booking-level test
invocations, including additional customer validation
coverage.

The required calculator parameterized tests, focused
discount tests, original Milestone 1 tests, and
discounted payment integration test were retained.

The final submission commit must be verified separately
after all team contributions have been merged.

## 7. Team Contribution Matrix

### 7.1 Milestone 1 Contributions

| Team Member     | Main Responsibilities                                                                                         | Commit Evidence                    |
| --------------- | ------------------------------------------------------------------------------------------------------------- | ---------------------------------- |
| Mohammad Najeeb | System design, request validation, sold-out handling, successful booking workflow and failed payment handling | 6127056, 6dbd4b3, 183de57, e4353f5 |
| Omar Adel       | Initial design, invalid-request parameterized tests, shared assertion refactoring and test verification       | 4a76944, 1e72e65, b1f24b9          |
| Bakr Nidal      | README preparation, project documentation, report review and TDD evidence review                              | 40f78af, Milestone 1 report        |

### 7.2 Milestone 2 Contributions

| Team Member     | Main Responsibilities                                                                                                                                                       | Commit Evidence                                      |
| --------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- |
| Mohammad Najeeb | Extended BookingRequest, defined CustomerType, implemented DiscountCalculator, integrated discounted payments, verified booking behavior and refactored payment calculation | ec998f4, be0e59b, 47995ea, 69cbf57, d521c8f, 8f9ee94 |
| Omar Adel       | Defined ISP characteristics and blocks, designed representative input partitions, implemented the JUnit 5 parameterized discount test and documented expected results       | f67d06a, b58e3b9, verification.md                    |
| Bakr Nidal      | Developed the pair-wise model, documented feasible coverage, implemented focused discount tests and added booking-level customer validation                                 | e8dc85e, 9400b2d, 48d2a9e                            |

### 7.3 Collaboration and Verification

Each team member contributed through Git commits
associated with their assigned responsibilities.

The parameterized and focused test suites were
integrated into the shared development history before
the final discount implementation.

The combined RED state was verified at commit 726a01e.

The discount implementation passed both test suites
at commit 47995ea.

The integrated booking workflow was verified after
refactoring at commit 8f9ee94.

Final documentation, packaging, and submission
responsibilities should be recorded in the final
report after completion.

## 8. Verification Conclusion

The verified implementation passed all 30 automated
test invocations without failures, errors, or skipped
tests.

The six parameterized cases cover all feasible pairs
in the selected input-block model.

Focused tests provide additional verification of
invalid input, infeasible combinations, and discount
cap behavior.

The booking integration test confirms that the
discounted payment amount is passed to the payment
gateway.

Passing these tests provides evidence for the tested
requirements. It does not guarantee the absence of
defects in untested input combinations.
message.txt
