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

To find the index with the minimum average difference, we need to calculate the average of all elements up to index `i` (left side) and compare it with the average of elements strictly after index `i` (right side). 

Instead of re-calculating the sum of the left and right subarrays from scratch for every index (which would take $O(n)$ time per index and $O(n^2)$ overall), this solution uses a total sum technique. By first calculating the total sum of the entire array, we can dynamically adjust the left sum and right sum in $O(1)$ time as we iterate through the array from left to right.

### 🔍 Approach

1. **Calculate Total Sum (`rightSum`)**:
   - Compute the sum of all elements in `nums` and store it in `rightSum`.
   - Initialize `leftSum` to `0`.

2. **Initialize Best Match Trackers**:
   - `minDiff` is initialized to `Long.MAX_VALUE` to hold the smallest absolute average difference found so far.
   - `bestIndex` is set to `0`.

3. **Iterate Through Array**:
   - Loop through `i` from `0` to `n - 1`.
   - At each step:
     - Shift `nums[i]` from `rightSum` to `leftSum`: `leftSum += nums[i]` and `rightSum -= nums[i]`.
     - Calculate `leftAvg`: `leftSum / (i + 1)`.
     - Calculate `rightAvg`: If `i == n - 1`, there are no elements remaining on the right, so set `rightAvg = 0` per the problem requirements. Otherwise, compute `rightSum / (n - 1 - i)`.
     - Compute absolute difference `diff = Math.abs(leftAvg - rightAvg)`.
     - If `diff < minDiff`, update `minDiff = diff` and `bestIndex = i`.

4. **Return Answer**:
   - Return `bestIndex` after checking all indices.

### 🧩 Algorithm

1. `rightSum = sum(nums)`
2. `leftSum = 0`, `minDiff = ∞`, `bestIndex = 0`
3. For $i = 0$ to $n - 1$:
   - $\text{leftSum} \leftarrow \text{leftSum} + \text{nums}[i]$
   - $\text{rightSum} \leftarrow \text{rightSum} - \text{nums}[i]$
   - $\text{leftAvg} \leftarrow \lfloor \text{leftSum} / (i + 1) \rfloor$
   - $\text{rightAvg} \leftarrow \begin{cases} 0 & \text{if } i = n - 1 \\ \lfloor \text{rightSum} / (n - 1 - i) \rfloor & \text{if } i < n - 1 \end{cases}$
   - $\text{diff} \leftarrow |\text{leftAvg} - \text{rightAvg}|$
   - If $\text{diff} < \text{minDiff}$:
     - $\text{minDiff} \leftarrow \text{diff}$
     - $\text{bestIndex} \leftarrow i$
4. Return `bestIndex`

### ✅ Why This Works

- **Constant-time state transitions**: Shifting `nums[i]` from `rightSum` to `leftSum` maintains the accurate prefix sum (left elements) and suffix sum (right elements) without recalculating sums.
- **Handling division by zero**: The ternary guard `(i == n - 1) ? 0 : rightSum / (n - 1 - i)` prevents dividing by zero on the final element where `n - 1 - i = 0`.
- **Handling integer overflow**: Using `long` for `leftSum`, `rightSum`, `leftAvg`, `rightAvg`, and `minDiff` prevents 32-bit integer overflow during summation (since maximum array sum can reach $10^5 \times 10^5 = 10^{10}$, exceeding `Integer.MAX_VALUE`).
- **Tie-breaking rule**: The condition `diff < minDiff` uses strict inequality. If a new index produces an average difference equal to the current minimum, `bestIndex` is not updated, ensuring the smallest index is preserved.

### ⏱️ Complexity

- **Time Complexity:** $\mathcal{O}(n)$
  - First pass computes total sum in $\mathcal{O}(n)$ time.
  - Second pass evaluates each index from $0$ to $n-1$ performing $\mathcal{O}(1)$ operations per step.
  - Total time complexity is $\mathcal{O}(n) + \mathcal{O}(n) = \mathcal{O}(n)$.

- **Space Complexity:** $\mathcal{O}(1)$
  - The solution only uses a few scalar variables (`leftSum`, `rightSum`, `minDiff`, `bestIndex`, etc.), requiring $\mathcal{O}(1)$ auxiliary space.

### 🧠 DSA Pattern

- **Prefix Sum / Suffix Sum** (Running sum optimization)
- **Array Traversal**

### ⚠️ Common Mistakes

1. **Integer Overflow**: Using `int` instead of `long` for `rightSum` and `leftSum`. The sum of $10^5$ elements each up to $10^5$ can be up to $10^{10}$, which overflows 32-bit signed integers.
2. **Division by Zero**: Forgetting that when $i = n - 1$, the right array has $0$ elements, leading to division by zero if not checked explicitly.
3. **Updating on Equal Differences**: Using `<=` instead of `<` in `diff < minDiff` would cause the algorithm to overwrite `bestIndex` with a larger index when differences are equal, violating the requirement to return the smallest index.

### 🚀 Optimization Notes

- This solution is already optimal in terms of both time complexity ($\mathcal{O}(n)$) and space complexity ($\mathcal{O}(1)$).
- It avoids allocating additional arrays for prefix sums by dynamically updating `leftSum` and `rightSum` in place during traversal.
