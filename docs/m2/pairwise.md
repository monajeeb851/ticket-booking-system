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
