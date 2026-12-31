# Input space partitioning

- C1 NEW, C2 REGULAR, C3 PREMIUM, C4 null (invalid).
- O1 < 0 (invalid), O2 0..9, O3 >= 10.
- N1 true, N2 false (primitive boolean).
- Representatives: -1, 0, 9, 10, 11.
- C1 with O3 is infeasible for both N1 and N2.
- C4, O1 and C1/O3 are checked separately from valid rows.

## Coverage and disjointness

All integers belong to exactly one range because the cut points are 0 and 10.
The three enum constants and null cover all customer inputs in this API.
The two boolean blocks are mutually exclusive and complete.
Feasibility is checked across characteristics after partitioning.
