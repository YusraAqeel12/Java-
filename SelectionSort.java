

/* 0th position waali element sab sai compare hoga , Oth position waala element 
 * asjacent sai comapare hoga gar bara hai toh it will be swapped
 * 
 * When first iteration is completed will move to 1st Position 
 */
/* i = 0, j runs 0..4

//j=0: compare arr[0] vs arr[0] → 9 > 9? no → no swap
array: [9, 1, 4, 2, 8]

j=1: 9 > 1? yes → swap indices 0 & 1 → [1, 9, 4, 2, 8]

j=2: 1 > 4? no → [1, 9, 4, 2, 8]

j=3: 1 > 2? no → [1, 9, 4, 2, 8]

j=4: 1 > 8? no → [1, 9, 4, 2, 8]

After i=0: [1, 9, 4, 2, 8] (smallest value 1 moved to front)

//i = 1, j runs 1..4

j=1: 9 > 9? no

j=2: 9 > 4? yes → swap 1 & 2 → [1, 4, 9, 2, 8]

j=3: 4 > 2? yes → swap 1 & 3 → [1, 2, 9, 4, 8]

j=4: 2 > 8? no

After i=1: [1, 2, 9, 4, 8] (second smallest 2 now at index 1)

i = 2, j runs 2..4

j=2: 9 > 9? no

j=3: 9 > 4? yes → swap 2 & 3 → [1, 2, 4, 9, 8]

j=4: 4 > 8? no

After i=2: [1, 2, 4, 9, 8]

i = 3, j runs 3..4

j=3: 9 > 9? no

j=4: 9 > 8? yes → swap 3 & 4 → [1, 2, 4, 8, 9]

After i=3: [1, 2, 4, 8, 9]

i = 4, j runs 4..4

j=4: 9 > 9? no (no-op)

Final: [1, 2, 4, 8, 9]

So the program ends with the array sorted ascending.


 * 
 */
