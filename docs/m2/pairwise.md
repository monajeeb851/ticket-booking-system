# Pairwise design
12 combinations of individually valid blocks minus 2 forbidden rows = 10.
Excluded: NEW with >=10 orders for true and false.
Negative orders and null type are separate invalid-input tests.

ID | Type | Orders | Newsletter | Expected
---|---|---|---|---
P1 | NEW | 0 | false | 5
P2 | NEW | 9 | true | 7
P3 | REGULAR | 9 | true | 10
P4 | REGULAR | 10 | false | 13
P5 | PREMIUM | 0 | false | 10
P6 | PREMIUM | 10 | true | 15

## Coverage witnesses
Type / orders (5)
NEW-O2 P1; REGULAR-O2 P3; REGULAR-O3 P4;
PREMIUM-O2 P5; PREMIUM-O3 P6.
Type / newsletter (6)
NEW-false P1; NEW-true P2; REGULAR-true P3;
REGULAR-false P4; PREMIUM-false P5; PREMIUM-true P6.
Orders / newsletter (4)
O2-false P1; O2-true P2; O3-false P4; O3-true P6.

Each row covers one distinct type/newsletter pair.
All six such pairs are feasible, so fewer than six rows cannot cover them.
The six rows cover 15 of 15 feasible block pairs.

## Limitations
Pair coverage can miss defects triggered only by a specific triple.
Uncovered example in the 6-row table (P1-P6): REGULAR customer, 10 orders, and newsletter=true, with an expected discount of 15% (verified against the calculator rules/cap). A defect triggered only when all three conditions occur together can slip past pairwise tests.
Representatives cannot test every integer in a range. Separate tests
check exceptions and the cap. An incorrect partition could still hide faults.

## Pair-wise Coverage Justification

The model contains three input characteristics:

- Customer type
- Order-count range
- Newsletter subscription

After excluding individually invalid input blocks,
the number of possible combinations is:

3 × 2 × 2 = 12 combinations.

Two combinations are infeasible because NEW
customers cannot have 10 or more previous orders.

The resulting number of feasible combinations is 10.

A set of six test cases was selected to cover every
feasible pair of valid blocks.

### Coverage Summary

| Characteristic Pair | Feasible Pairs | Covered |
|---|---:|---:|
| Customer Type × Order Range | 5 | 5 |
| Customer Type × Newsletter | 6 | 6 |
| Order Range × Newsletter | 4 | 4 |
| Total | 15 | 15 |

Pair-wise coverage = 15 / 15 × 100 = 100%.

This percentage represents feasible input-block pair
coverage within the selected model.

It does not represent source-code coverage or
complete behavioral coverage.

### Redundancy Analysis

The Customer Type and Newsletter characteristics
produce six feasible pairs.

Each selected test case covers exactly one of these
six pairs.

Therefore, at least six test cases are necessary
to achieve complete coverage of this characteristic
pair.

The selected six-row model satisfies this lower
bound while also covering all remaining feasible
pairs.

Removing any selected row would leave at least one
customer-type and newsletter pair uncovered.

## Limitations of Pair-wise Testing

### 1. Higher-Order Interaction Faults

Pair-wise testing guarantees coverage of feasible
two-way interactions.

A defect involving a specific combination of three
or more characteristics may remain undetected.

For example, the selected six-row model does not
include the following exact combination:

- REGULAR customer
- 10 previous orders
- Newsletter subscription enabled

The expected discount for this combination is 15%.

A defect triggered exclusively by this combination
could remain undetected even when all feasible
pairs are covered.

### 2. Boundary Value Limitations

A representative value from an input block cannot
guarantee correct behavior for every value within
that block.

The order-count range from 0 to 9 contains several
different integer values.

Testing selected representatives does not exercise
every possible integer.

Boundary-focused tests can provide additional
confidence around important values such as -1,
0, 9, and 10.

### 3. Dependence on Model Quality

Pair-wise coverage depends on correctly identifying
the input characteristics, blocks, and constraints.

An incomplete partition or an incorrectly excluded
combination may produce misleading coverage results.

The model must therefore be reviewed against the
written requirements.

### 4. Invalid and Infeasible Inputs

The feasible pair-wise table excludes invalid and
infeasible input combinations.

Separate focused tests are required to verify
exception handling and invalid customer information.

The focused test suite verifies negative order
counts, null customer types, and NEW customers with
10 or more previous orders.

### 5. Maximum Discount Behavior

Complete pair-wise coverage alone does not guarantee
that every discount boundary is tested.

Dedicated tests verify both an uncapped calculation
of exactly 15% and a calculation exceeding the
maximum permitted discount.

### Conclusion

Pair-wise testing reduces the number of required
valid test combinations while maintaining coverage
of all feasible two-way interactions.

Its effectiveness improves when combined with
focused exception tests, boundary analysis,
discount-cap verification, and booking integration
testing.
