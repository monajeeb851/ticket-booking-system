# System Design and Testing Evidence

## 1. System Overview

The Ticket Booking System processes booking requests,
validates input, checks event availability, processes
payments, records successful bookings, and sends
confirmation notifications.

Milestone 2 extends the existing system by introducing
customer-based discounts before payment processing.

The implementation retains the original Milestone 1
booking workflow and external dependency interfaces.

## 2. System Design and Testability

BookingManager coordinates the booking workflow through
three constructor-injected dependencies:

- IPaymentGateway
- IEventRepository
- INotificationService

Constructor dependency injection allows these external
dependencies to be replaced with Mockito test doubles
during unit testing.

This design supports isolated testing of successful
bookings, invalid requests, sold-out events, and failed
payments without requiring real external services.

DiscountCalculator encapsulates the discount calculation
rules in a separate class that can be tested independently.

## 3. Revised Milestone 1 TDD Evidence

### Cycle 1: Invalid Booking Request

| Stage | Commit | Description |
|---|---|---|
| RED | 1e72e65 | Added invalid-request parameterized tests |
| GREEN | 6127056 | Implemented request validation |
| REFACTOR | b1f24b9 | Extracted a shared failure assertion helper |

The refactoring commit also introduced a sold-out test
after the sold-out behavior had already been implemented.
Therefore, that additional test is treated as regression
coverage and is not claimed as independent test-first
evidence.

### Cycle 2: Successful Booking

| Stage | Commit | Description |
|---|---|---|
| RED attempt | 32ca540 | Added successful booking test |
| Correction | 268228e | Corrected BookingRequest fields |
| GREEN | 183de57 | Implemented successful booking workflow |
| REFACTOR | 2ab7e60 | Extracted booking completion logic |

The original RED commit contained a BookingRequest field
mismatch that could prevent compilation.

Consequently, commit 32ca540 does not independently
establish a behavioral test failure.

The correction was recorded separately in commit 268228e.
The original history is preserved, and this limitation is
explicitly acknowledged.

## 4. Mocking Limitations

Mockito enables controlled simulation of payment,
repository, and notification behavior.

However, mocked dependencies may behave differently from
real external services.

For example, a mocked payment gateway may return a valid
transaction ID immediately, while a real payment provider
could experience network delays, timeouts, or unexpected
responses.

Therefore, successful unit tests demonstrate correctness
under the configured assumptions. Additional integration
testing would be necessary to verify interaction with
real external services.

## 5. Milestone 2 Discount Integration

BookingRequest was extended with three additional
customer characteristics:

- customerType
- totalOrdersInLastYear
- subscribedToNewsletter

An overloaded constructor preserves compatibility with
existing four-argument booking requests.

Legacy requests use NEW as the customer type, zero
previous orders, and no newsletter subscription.

These defaults result in a 5% base discount for valid
legacy requests.

### Discount Rules

| Rule | Discount |
|---|---|
| Base discount | 5% |
| Newsletter subscription | +2% |
| NEW customer | +0% |
| REGULAR customer | +3% |
| PREMIUM customer | +5% |
| At least 10 orders | +5% |
| Maximum discount | 15% |

DiscountCalculator rejects null customer types,
negative order counts, and NEW customers with ten
or more orders by throwing IllegalArgumentException.

BookingManager additionally rejects invalid customer
information before accessing external dependencies.

## 6. Discounted Payment Calculation

The final payment amount is calculated using integer
arithmetic.

```text
subtotalInCents =
    ticketQuantity * pricePerTicketInCents

discountInCents =
    subtotalInCents * discountPercentage / 100

finalAmountInCents =
    subtotalInCents - discountInCents
```

Integer division discards fractional cents from the
discount amount.

For a NEW customer with zero previous orders and an
active newsletter subscription, the discount is 7%.

| Calculation | Amount |
|---|---|
| Subtotal | 505 cents |
| Discount percentage | 7% |
| Discount amount | 35 cents |
| Final payment | 470 cents |

The final amount is passed to the payment gateway
and recorded in the successful booking.

## 7. Milestone 2 Development Evidence

### Discount Calculation

| Stage | Commit | Description |
|---|---|---|
| Contract | be0e59b | Defined the calculator API |
| RED | 726a01e | Combined both discount test suites |
| GREEN | 47995ea | Implemented discount rules and validation |

Compilation was verified successfully before executing
the RED tests.

The RED state produced 11 assertion failures, zero
errors, and zero skipped tests.

The initial calculator returned zero and did not throw
the required exceptions.

After implementing the discount rules, all 11 discount
tests passed.

### Booking Payment Integration

| Stage | Commit | Description |
|---|---|---|
| RED | 69cbf57 | Added discounted payment verification |
| Test scope adjustment | 4ceedc7 | Removed supplementary booking ISP tests |
| GREEN | d521c8f | Integrated discounts and updated payment expectations |
| REFACTOR | 8f9ee94 | Extracted final amount calculation |

The integration RED test compiled successfully and
demonstrated a behavioral mismatch.

The expected payment amount was 470 cents, while the
actual payment amount was 505 cents.

The supplementary booking ISP suite was removed in a
separate commit. This reduced additional booking-level
coverage while retaining the required calculator
parameterized tests, focused tests, original Milestone 1
tests, and discounted payment integration test.

The GREEN implementation applied the calculated discount
before payment processing.

Existing payment expectations were updated where the
new discount affected the expected amount.

During refactoring, the final payment calculation was
extracted into calculateFinalAmount() to improve
readability and separate calculation logic from workflow
coordination.

All 30 tests passed after refactoring.

## 8. Automated Test Verification

Verified implementation commit:

8f9ee94fe3ca61165aee34fcf5a0709e15ed440d

Build command:

```bash
mvn clean test
```

| Test Class | Tests |
|---|---:|
| BookingManagerTest | 15 |
| DiscountCalculatorTest | 6 |
| DiscountCalculatorFocusedTest | 5 |
| EvenNumberCheckerTest | 4 |
| Total | 30 |

| Result | Count |
|---|---:|
| Passed | 30 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |

Build status: BUILD SUCCESS

The final submission commit will be verified separately
after merging all remaining documentation and team
contributions.