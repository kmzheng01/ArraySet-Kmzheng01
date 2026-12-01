# S3.23 -- Sets Lab

**IB Computer Science 2 (HL) · Unit 11 · B4.1.5, B4.1.6 · 100 points · set Day 55 (Tuesday 1 December) · due Day 58 (Monday 7 December)**

You are building a SET on an ArrayList: `ArraySet<E>`. A set has no order and no
duplicates. Then, in Part C, you use Java's own `HashSet` and `HashMap`.

## The files

| File | Status |
|---|---|
| `ArraySet.java` | **yours (Part A)** -- `size`, `isEmpty`, `toList`, `toString` and `load` are given. Every other method throws "not written yet" until you write it. |
| `WordStats.java` | **yours (Part C, Day 57)** -- four static methods using `HashSet` and `HashMap`. |
| `SetTester.java` | **given** -- PASS/FAIL and your automatic mark (80 of 100). |

## Run the tester

```
javac *.java
java SetTester
```

At the start you will see `AUTOMATIC TOTAL: 0 / 80`. That is expected.

## The parts

| Part | Day | Methods | Marks |
|---|---|---|---|
| A1 | 55 | `contains`, `add`, `remove` | 22 |
| A2 | 55-56 | `isSubsetOf`, `isSupersetOf` | 10 |
| A3 | 56 | `union`, `intersection`, `difference` | 24 |
| A | -- | no built-in shortcuts in `ArraySet.java` | 4 |
| B | -- | written, on the lab sheet | 20 |
| C | 57 | `distinctWords`, `countWords`, `mostCommon`, `sharedWords` | 20 |
| Extension | -- | `symmetricDifference` -- optional, not marked | -- |

## The rule for Part A

Paper 2 can ban built-in methods, so in `ArraySet.java` you write the loops yourself.
You may use only `items.get(i)`, `items.set(i, v)`, `items.add(v)`, `items.remove(i)`
(i is an INDEX) and `items.size()`. No `items.contains`, `indexOf`, `addAll`,
`retainAll`, `removeAll`, `removeIf`, and no `HashSet`. The tester checks.
Calling your OWN methods is fine: `add` should call `contains`.

- **Compare with `equals`, never `==`.** The tester uses new `Integer` and `String`
  objects on purpose.
- **`union`, `intersection` and `difference` return a NEW set.** Neither set you
  started with may change.
- **Your `contains` is used by Parts A2 and A3** -- get it right first.
- In Part C you SHOULD use `HashSet` and `HashMap`.

## Opening this lab

1. On the template repository's page, click **Use this template -> Create a new
   repository**. Make it yours (your account), then create it.
2. In IntelliJ: **File -> New -> Project from Version Control**, paste YOUR new
   repository's URL, **Clone**. The project is already set up: there is nothing to
   configure. If IntelliJ says the project SDK is missing, pick any Java 17 or newer
   from the list it offers.
3. Open `SetTester.java` and click the green run arrow next to `main`.

Commit and push when you are done -- **Git -> Commit**, then **Git -> Push**. Pushing is
what submits it.
