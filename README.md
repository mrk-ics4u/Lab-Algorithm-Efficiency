# ICS 4U0 — Lab: Algorithm Efficiency

## Exercise

Which algorithm is fastest? It depends on how much data there is and what order it's in. In this lab you measure it.

The sorts, the searches and the timing program are already written. You will add counters, run the experiments, and explain what you see.

Open the whole lab folder in VS Code (not just one file) so the programs can find the `data` folder.

## Step 1: Add the counters

You only edit `src/Sorts.java` and `src/Searches.java`. 

Each algorithm **compares values** inside an `if`. Add `comparisons++;` in each algorithm just above where the comparison takes place.

## Step 2: Check your counters

Run `src/CheckCounts.java`. Every line should say **PASS**. A FAIL line shows the expected and actual count, so you can tell whether you're counting too much or too little.

## Step 3: Run the experiments

Run `src/EfficiencyLab.java` (about 15 seconds). It prints three tables:

- **A:** the four sorts on random data, as `n` grows from 1,250 to 20,000
- **B:** each sort on random vs nearly sorted data (`n` = 20,000)
- **C:** linear vs binary search, as `n` grows

Sort times are in milliseconds (ms). Search times are in microseconds (us), which are 1,000 times smaller.

### How the timing works

`EfficiencyLab` reads the clock with `System.nanoTime()` just before and just after each sort or search, then subtracts to get the time in between. To make the times fair:

- Every run gets a fresh copy of the data, so no sort is handed an array that's already sorted.
- Everything runs once before measuring, because Java speeds up after code has run a few times.
- Each time shown is the median of 5 runs.
- A single search is too fast to measure, so the searches run 2,000 times and the total is divided by 2,000.

Counts are exact and the same on every computer. Times vary a little from run to run and from machine to machine.

## Step 4: Answer the questions

Answer in a document. Use at least one comparison count and one time from your own output in every answer.

1. **Table A.** When `n` doubles, about how many times bigger do each sort's comparisons get? Which sort is different from the other three?
2. **Table B.** Which sort gets much faster on nearly sorted data, and which doesn't change at all? Use the code to explain why.
3. **Table C.** From `n` = 1,250 to `n` = 20,000 the data is 16 times bigger. How much did each search's comparisons grow? What does binary search need that linear search doesn't?

## AP Extension

1. Without running any code, use the loop bounds in `selectionSort` to write a formula for its comparisons on `n` items. Check it against your output for `n` = 1,250 and `n` = 20,000.
2. For each code segment, how many times does `count++` run in terms of `n`?

```java
for (int i = 0; i < n; i++) {
    for (int j = i; j < n; j++) {
        count++;
    }
}
```

```java
for (int i = 1; i < n; i *= 2) {
    count++;
}
```
