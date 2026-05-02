Working Logic
Bubble Sort 🫧

Compares adjacent elements.

Swaps them if they are in the wrong order.

After each pass, the largest element bubbles up to the end.

Selection Sort 🏹

Finds the minimum element from the unsorted part.

Swaps it with the first unsorted element.

After each pass, the smallest element is placed in its correct position at the start.

Bubble Sort (Adjacent Swaps)
(We’ll do the standard version without early stopping)

Pass 1

Compare 5 & 3 → swap → [3, 5, 8, 4]

Compare 5 & 8 → no swap → [3, 5, 8, 4]

Compare 8 & 4 → swap → [3, 5, 4, 8]

Pass 2

Compare 3 & 5 → no swap → [3, 5, 4, 8]

Compare 5 & 4 → swap → [3, 4, 5, 8]

Compare 5 & 8 → no swap → [3, 4, 5, 8]

Pass 3

Compare 3 & 4 → no swap → [3, 4, 5, 8]

✅ Sorted: [3, 4, 5, 8]

Selection Sort (Select Minimum, Then Swap Once)
Pass 1

Find min in [5, 3, 8, 4] → 3

Swap with first element → [3, 5, 8, 4]

Pass 2

Find min in [5, 8, 4] → 4

Swap with first element of unsorted part → [3, 4, 8, 5]

Pass 3

Find min in [8, 5] → 5

Swap with first element of unsorted part → [3, 4, 5, 8]

✅ Sorted: [3, 4, 5, 8]