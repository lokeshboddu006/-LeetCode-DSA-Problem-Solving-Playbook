<h2><a href="https://leetcode.com/problems/sort-an-array">Sort an Array</a></h2> <img src='https://img.shields.io/badge/Difficulty-Medium-orange' alt='Difficulty: Medium' /><hr><p>Given an array of integers <code>nums</code>, sort the array in ascending order and return it.</p>

<p>You must solve the problem <strong>without using any built-in</strong> functions in <code>O(nlog(n))</code> time complexity and with the smallest space complexity possible.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> nums = [5,2,3,1]
<strong>Output:</strong> [1,2,3,5]
<strong>Explanation:</strong> After sorting the array, the positions of some numbers are not changed (for example, 2 and 3), while the positions of other numbers are changed (for example, 1 and 5).
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> nums = [5,1,1,2,0,0]
<strong>Output:</strong> [0,0,1,1,2,5]
<strong>Explanation:</strong> Note that the values of nums are not necessarily unique.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= nums.length &lt;= 5 * 10<sup>4</sup></code></li>
	<li><code>-5 * 10<sup>4</sup> &lt;= nums[i] &lt;= 5 * 10<sup>4</sup></code></li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

The solution implements **QuickSort**, a classic divide-and-conquer sorting algorithm. 

The core idea is to pick an element as a **pivot**, rearrange the array so that all elements smaller than or equal to the pivot move to its left, and all elements larger than the pivot move to its right. Once the pivot is in its correct final position, the algorithm recursively sorts the left and right sub-arrays.

To prevent poor performance on already sorted or nearly sorted arrays, this implementation selects the middle element as the pivot and swaps it to the front (`low`) before starting the partitioning process.

---

### 🔍 Approach

1. **Main Entry Point (`sortArray`)**:
   - Accepts the array `nums` and initiates the recursive QuickSort helper `qs(nums, 0, nums.length - 1)`.
   - Returns the modified array in-place once sorting completes.

2. **Recursive Structure (`qs`)**:
   - Takes the array `arr` and current subarray bounds `low` and `high`.
   - **Base Case**: If `low >= high`, the sub-array has 0 or 1 element, which is naturally sorted, so recursion stops.
   - **Partition & Recurse**:
     - Calls `function(arr, low, high)` to partition the array and receive the final index of the pivot `pIdx`.
     - Recursively sorts the left partition: `qs(arr, low, pIdx - 1)`.
     - Recursively sorts the right partition: `qs(arr, pIdx + 1, high)`.

3. **Partition Logic (`function`)**:
   - **Pivot Selection**: Calculates `mid = low + (high - low) / 2` to prevent overflow and swaps `arr[low]` with `arr[mid]`. Now `pivot = arr[low]`.
   - **Two Pointers**:
     - `i` starts at `low` and moves rightwards.
     - `j` starts at `high` and moves leftwards.
   - **Scanning**:
     - `i` advances as long as `arr[i] <= pivot` and `i <= high - 1`.
     - `j` retreats as long as `arr[j] > pivot` and `j >= low + 1`.
   - **Swapping Out-of-Order Elements**:
     - If `i < j`, `arr[i]` (an element $> \text{pivot}$) and `arr[j]` (an element $\le \text{pivot}$) are swapped.
   - **Placing the Pivot**:
     - Once `i` and `j` cross (`i >= j`), the loop terminates. `j` now points to the last element that is $\le \text{pivot}$.
     - `arr[low]` (the pivot) is swapped with `arr[j]`.
     - Returns `j` as the final index `pIdx`.

4. **Swap Helper (`swap`)**:
   - Simple utility function that exchanges values at two indices `i` and `j` using a temporary variable `temp`.

---

### 🧩 Algorithm

#### Divide and Conquer / Two-Pointer Partitioning

- **Pivot Selection**:
  $$\text{mid} = \text{low} + \frac{\text{high} - \text{low}}{2}$$
  $$\text{Swap}(\text{arr}[\text{low}], \text{arr}[\text{mid}])$$
  $$\text{pivot} = \text{arr}[\text{low}]$$

- **Partition Invariant**:
  - All elements in $\text{arr}[\text{low}\dots j]$ are $\le \text{pivot}$.
  - All elements in $\text{arr}[j+1\dots \text{high}]$ are $> \text{pivot}$.

- **Recurrence Relation**:
  $$T(N) = 2 \cdot T\left(\frac{N}{2}\right) + O(N) \quad \text{(Average Case)}$$

---

### ✅ Why This Works

1. **Pivot Placement Correctness**:
   - Moving the middle element to `low` ensures that structured input (like pre-sorted arrays) doesn't default to choosing the minimum or maximum element.
   - Pointer `i` stops at elements strictly greater than `pivot`, while pointer `j` stops at elements less than or equal to `pivot`.
   - Swapping `arr[i]` and `arr[j]` ensures all elements to the left of `i` are $\le \text{pivot}$ and elements to the right of `j` are $> \text{pivot}$.
2. **Termination & Partition Completion**:
   - When the outer loop ends ($i \ge j$), pointer `j` marks the boundary between elements $\le \text{pivot}$ and elements $> \text{pivot}$.
   - Swapping `arr[low]` with `arr[j]` places the pivot at index `j`, ensuring `arr[j]` is in its strictly correct position in the sorted array.

---

### ⏱️ Complexity

- **Time Complexity**:
  - **Average Case**: $O(N \log N)$ — The middle pivot choice tends to divide the array into roughly equal halves.
  - **Worst Case**: $O(N^2)$ — Can occur if the array contains many identical elements or if the middle element repeatedly produces highly unbalanced partitions (e.g., $1$ element vs $N-1$ elements).

- **Space Complexity**:
  - **Average Case**: $O(\log N)$ — Memory spent on the recursive call stack.
  - **Worst Case**: $O(N)$ — Occurs when recursion depth reaches $N$ due to severely unbalanced partitions.

---

### 🧠 DSA Pattern

- **QuickSort**
- **Divide and Conquer**
- **Two Pointers**
- **Recursion**

---

### ⚠️ Common Mistakes

1. **Array Index Out of Bounds Risk**:
   - Inside the inner while loops, checking bounds (`i <= high - 1` and `j >= low + 1`) prevents `i` or `j` from walking past array boundaries. Missing these conditions causes `ArrayIndexOutOfBoundsException`.
2. **Handling Duplicate Elements**:
   - Using `arr[i] <= pivot` (inclusive) and `arr[j] > pivot` (strict) means identical values are all pushed to one side of the pivot. If an array contains all identical elements, `j` will decrement all the way to `low`, producing unbalanced partitions of size $0$ and $N-1$, leading to $O(N^2)$ time complexity.
3. **Incorrect Pivot Placement**:
   - Swapping `arr[low]` with `arr[i]` instead of `arr[j]` after the main loop ends would put the pivot in the wrong position because `i` may point to an element strictly greater than `pivot`.

---

### 🚀 Optimization Notes

- **Pivot Selection**: Selecting `mid = low + (high - low) / 2` protects against the typical $O(N^2)$ worst case on already sorted or reverse-sorted input arrays.
- **In-place Operations**: Swapping elements directly within `nums` avoids allocating extra arrays for intermediate partitions, keeping space complexity limited to the call stack depth.
