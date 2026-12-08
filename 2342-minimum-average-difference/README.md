<h2><a href="https://leetcode.com/problems/minimum-average-difference">Minimum Average Difference</a></h2> <img src='https://img.shields.io/badge/Difficulty-Medium-orange' alt='Difficulty: Medium' /><hr><p>You are given a <strong>0-indexed</strong> integer array <code>nums</code> of length <code>n</code>.</p>

<p>The <strong>average difference</strong> of the index <code>i</code> is the <strong>absolute</strong> <strong>difference</strong> between the average of the <strong>first</strong> <code>i + 1</code> elements of <code>nums</code> and the average of the <strong>last</strong> <code>n - i - 1</code> elements. Both averages should be <strong>rounded down</strong> to the nearest integer.</p>

<p>Return<em> the index with the <strong>minimum average difference</strong></em>. If there are multiple such indices, return the <strong>smallest</strong> one.</p>

<p><strong>Note:</strong></p>

<ul>
	<li>The <strong>absolute difference</strong> of two numbers is the absolute value of their difference.</li>
	<li>The <strong>average</strong> of <code>n</code> elements is the <strong>sum</strong> of the <code>n</code> elements divided (<strong>integer division</strong>) by <code>n</code>.</li>
	<li>The average of <code>0</code> elements is considered to be <code>0</code>.</li>
</ul>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> nums = [2,5,3,9,5,3]
<strong>Output:</strong> 3
<strong>Explanation:</strong>
- The average difference of index 0 is: |2 / 1 - (5 + 3 + 9 + 5 + 3) / 5| = |2 / 1 - 25 / 5| = |2 - 5| = 3.
- The average difference of index 1 is: |(2 + 5) / 2 - (3 + 9 + 5 + 3) / 4| = |7 / 2 - 20 / 4| = |3 - 5| = 2.
- The average difference of index 2 is: |(2 + 5 + 3) / 3 - (9 + 5 + 3) / 3| = |10 / 3 - 17 / 3| = |3 - 5| = 2.
- The average difference of index 3 is: |(2 + 5 + 3 + 9) / 4 - (5 + 3) / 2| = |19 / 4 - 8 / 2| = |4 - 4| = 0.
- The average difference of index 4 is: |(2 + 5 + 3 + 9 + 5) / 5 - 3 / 1| = |24 / 5 - 3 / 1| = |4 - 3| = 1.
- The average difference of index 5 is: |(2 + 5 + 3 + 9 + 5 + 3) / 6 - 0| = |27 / 6 - 0| = |4 - 0| = 4.
The average difference of index 3 is the minimum average difference so return 3.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> nums = [0]
<strong>Output:</strong> 0
<strong>Explanation:</strong>
The only index is 0 so return 0.
The average difference of index 0 is: |0 / 1 - 0| = |0 - 0| = 0.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= nums.length &lt;= 10<sup>5</sup></code></li>
	<li><code>0 &lt;= nums[i] &lt;= 10<sup>5</sup></code></li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

To compute the average difference at index `i`, you need the sum of elements from index `0` to `i` (left side) and the sum of elements from index `i + 1` to `n - 1` (right side).

Instead of re-calculating the sum of both sides from scratch for every index—which would take $O(n^2)$ time—your solution precomputes the total sum of the array first. As you iterate through the array, you maintain a running `left` sum. The right sum is always simply `total - left`. This allows you to evaluate the average difference for every split in $O(1)$ time per index.

### 🔍 Approach

1. **Calculate Total Sum:**
   - Initialize `total` to `0` and iterate through `nums` to sum up all elements. `total` and `left` are declared as `long` to prevent integer overflow since array elements can sum up to $10^{10}$.

2. **Iterate and Evaluate Split Points:**
   - Initialize `left = 0`, `best = Long.MAX_VALUE`, and `ans = 0`.
   - Loop `i` from `0` to `n - 1`:
     - Add `nums[i]` to `left`. Now `left` holds the sum of the first `i + 1` elements.
     - The sum of the remaining `n - i - 1` elements is `total - left`.
     - Compute the average of the left part: `left / (i + 1)`.
     - Compute the average of the right part: `(total - left) / Math.max(n - i - 1, 1)`.
       - Using `Math.max(n - i - 1, 1)` prevents a division-by-zero error when `i = n - 1` (when there are 0 elements on the right). Since `total - left` is `0` when `i = n - 1`, `0 / 1` correctly evaluates to `0`.
     - Calculate the absolute difference `diff` between these two averages.

3. **Track Minimum Difference:**
   - If `diff < best`, update `best = diff` and `ans = i`.
   - The strict less-than comparison (`<`) automatically preserves the smallest index in case of a tie.

4. **Return Result:**
   - Return `ans`.

### 🧩 Algorithm

1. **Sum Precomputation:**
   $$\text{total} = \sum_{k=0}^{n-1} \text{nums}[k]$$

2. **Running Split Calculation:**
   For $i = 0$ to $n - 1$:
   - $\text{left}_i = \text{left}_{i-1} + \text{nums}[i]$
   - $\text{right}_i = \text{total} - \text{left}_i$
   - $\text{avg\_left} = \lfloor \frac{\text{left}_i}{i + 1} \rfloor$
   - $\text{avg\_right} = \begin{cases} \lfloor \frac{\text{right}_i}{n - i - 1} \rfloor & \text{if } i < n - 1 \\ 0 & \text{if } i = n - 1 \end{cases}$
   - $\text{diff}_i = |\text{avg\_left} - \text{avg\_right}|$

3. **Update Rule:**
   $$\text{best} = \min(\text{best}, \text{diff}_i)$$
   Update index `ans` whenever a strictly smaller `diff_i` is found.

### ✅ Why This Works

- **Correct Split Totals:** Because $\text{right} = \text{total} - \text{left}$, the sum of the remaining elements is always accurate without needing explicit sub-array iterations.
- **Handling Zero-Length Right Subarray:** When $i = n - 1$, $n - i - 1 = 0$. The expression `Math.max(n - i - 1, 1)` uses `1` as the denominator. Since $\text{total} - \text{left} = 0$, $0 / 1 = 0$, which matches the problem requirement that the average of 0 elements is 0.
- **Integer Division:** Java's `/` operator on integer types naturally performs integer division (truncating/rounding down), matching the problem specification.
- **Tie-Breaking:** Using `if (diff < best)` ensures that if two indices produce the same minimum average difference, the smaller index `ans` is retained.

### ⏱️ Complexity

- **Time Complexity:** $\mathcal{O}(n)$
  - First loop computes `total` sum in $\mathcal{O}(n)$ time.
  - Second loop iterates $n$ times, doing $\mathcal{O}(1)$ arithmetic operations per index.
  - Overall time complexity is $\mathcal{O}(n)$.

- **Space Complexity:** $\mathcal{O}(1)$
  - Only a few primitive variables (`n`, `ans`, `total`, `left`, `best`, `diff`) are used.
  - No auxiliary arrays or extra data structures are allocated.

### 🧠 DSA Pattern

- **Prefix Sum (In-Place / Running Variable):** Instead of storing a prefix sum array, the running prefix sum is computed on the fly using a single variable `left`, while using the precalculated total to derive suffix sums.

### ⚠️ Common Mistakes

1. **Integer Overflow:** Using `int` instead of `long` for `total` or `left`. With $n = 10^5$ and $\text{nums}[i] = 10^5$, the sum can reach $10^{10}$, which exceeds 32-bit `Integer.MAX_VALUE` ($2 \times 10^9$). Your code correctly uses `long`.
2. **Division by Zero:** Forgetting that at $i = n - 1$, $n - i - 1 = 0$. Executing `(total - left) / 0` would throw an `ArithmeticException`. Your code avoids this using `Math.max(n - i - 1, 1)`.
3. **Incorrect Tie-Breaking:** Using `<=` instead of `<` in `if (diff < best)` would overwrite earlier indices with later indices that have the same difference, violating the requirement to return the smallest index.

### 🚀 Optimization Notes

- Your solution is already **time-optimal** ($\mathcal{O}(n)$) and **space-optimal** ($\mathcal{O}(1)$).
- Avoiding an explicit prefix sum array `long[] prefix` saves $\mathcal{O}(n)$ extra space, keeping memory consumption minimal.
