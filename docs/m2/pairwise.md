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

## Limitations
Pair coverage can miss defects triggered only by a specific triple.
Uncovered example in the 6-row table (P1-P6): REGULAR customer, 10 orders, and newsletter=true, with an expected discount of 15% (verified against the calculator rules/cap). A defect triggered only when all three conditions occur together can slip past pairwise tests.
Representatives cannot test every integer in a range. Separate tests
check exceptions and the cap. An incorrect partition could still hide faults.
