# Discrete math in Java

Small terminal programs from a discrete mathematics course.

| Folder | What it does | Example |
|---|---|---|
| `Lab-1/Part 1` | Works out a logic expression once you give each letter a value | `(P ^ Q) v ~R` |
| `Lab-1/Part 2` | Takes two statements and says what follows from them, and by which rule | `P > Q` and `P` give `Q` (Modus Ponens) |
| `Lab-2` | Checks primes, factorises numbers, and finds GCD and LCM in two ways | `120 = 2^3*3*5` |
| `Lab-3` | Union, intersection, complement and difference of sets, stored as bits | `[a, b]` union `[b, c]` gives `[a, b, c]` |

In logic expressions, `^` is and, `v` is or, `~` is not, and `>` is implies.

## Run one

```bash
cd "Lab-1/Part 1/src"
javac *.java
java App
```

The other folders work the same way. Lab 2 runs a fixed set of examples. The rest ask you for input.

## Made by

Badr Elsayed and Adham Anas, at Alexandria University.
