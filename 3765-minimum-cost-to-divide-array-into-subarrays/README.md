<h2><a href="https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays">Minimum Cost to Divide Array Into Subarrays</a></h2> <img src='https://img.shields.io/badge/Difficulty-Hard-red' alt='Difficulty: Hard' /><hr><p>You are given two integer arrays, <code>nums</code> and <code>cost</code>, of the same size, and an integer <code>k</code>.</p>

<p>You can divide <code>nums</code> into <span data-keyword="subarray-nonempty">subarrays</span>. The cost of the <code>i<sup>th</sup></code> subarray consisting of elements <code>nums[l..r]</code> is:</p>

<ul>
	<li><code>(nums[0] + nums[1] + ... + nums[r] + k * i) * (cost[l] + cost[l + 1] + ... + cost[r])</code>.</li>
</ul>

<p><strong>Note</strong> that <code>i</code> represents the order of the subarray: 1 for the first subarray, 2 for the second, and so on.</p>

<p>Return the <strong>minimum</strong> total cost possible from any valid division.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">nums = [3,1,4], cost = [4,6,6], k = 1</span></p>

<p><strong>Output:</strong> <span class="example-io">110</span></p>

<p><strong>Explanation:</strong></p>
The minimum total cost possible can be achieved by dividing <code>nums</code> into subarrays <code>[3, 1]</code> and <code>[4]</code>.

<ul>
	<li>The cost of the first subarray <code>[3,1]</code> is <code>(3 + 1 + 1 * 1) * (4 + 6) = 50</code>.</li>
	<li>The cost of the second subarray <code>[4]</code> is <code>(3 + 1 + 4 + 1 * 2) * 6 = 60</code>.</li>
</ul>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">nums = [4,8,5,1,14,2,2,12,1], cost = [7,2,8,4,2,2,1,1,2], k = 7</span></p>

<p><strong>Output:</strong> 985</p>

<p><strong>Explanation:</strong></p>
The minimum total cost possible can be achieved by dividing <code>nums</code> into subarrays <code>[4, 8, 5, 1]</code>, <code>[14, 2, 2]</code>, and <code>[12, 1]</code>.

<ul>
	<li>The cost of the first subarray <code>[4, 8, 5, 1]</code> is <code>(4 + 8 + 5 + 1 + 7 * 1) * (7 + 2 + 8 + 4) = 525</code>.</li>
	<li>The cost of the second subarray <code>[14, 2, 2]</code> is <code>(4 + 8 + 5 + 1 + 14 + 2 + 2 + 7 * 2) * (2 + 2 + 1) = 250</code>.</li>
	<li>The cost of the third subarray <code>[12, 1]</code> is <code>(4 + 8 + 5 + 1 + 14 + 2 + 2 + 12 + 1 + 7 * 3) * (1 + 2) = 210</code>.</li>
</ul>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= nums.length &lt;= 1000</code></li>
	<li><code>cost.length == nums.length</code></li>
	<li><code>1 &lt;= nums[i], cost[i] &lt;= 1000</code></li>
	<li><code>1 &lt;= k &lt;= 1000</code></li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

The problem asks for the minimum total cost to divide the array `nums` into contiguous subarrays. The cost for the $m$-th subarray spanning indices $[l, r]$ is:
$$\text{Cost}_m = (\text{sum}(nums[0..r]) + k \times m) \times \sum_{x=l}^{r} cost[x]$$

Notice that $\text{sum}(nums[0..r]) + k \times m$ can be rewritten as the sum of subarray contributions up to $m$:
$$\text{sum}(nums[0..r]) + k \times m = \sum_{p=1}^{m} (\text{sum}(nums[l_p..r_p]) + k)$$

Instead of tracking which subarray index $m$ we are currently on, we can observe the contribution of each subarray $[i, j-1]$ to all future cost elements. Every time a new subarray spanning from index $i$ to $j-1$ is chosen, its local sum plus $k$, i.e., $(\text{nums}[i..j-1] + k)$, will contribute to the multiplier of **all** $cost$ elements at and after index $i$ (i.e., from index $i$ to $n-1$).

By using **suffix sums** for `cost` and **prefix sums** for `nums`, each transition adds $(N[j] - N[i] + k) \times S[i]$ to the total cost, eliminating the explicit dependency on the subarray order $m$.

---

### 🔍 Approach

1. **Prefix Sums of `nums` (`N` array):**
   - `N[i + 1] = N[i] + nums[i]`
   - `N[j] - N[i]` efficiently gives the sum of `nums` in the range $[i, j-1]$.

2. **Suffix Sums of `cost` (`S` array):**
   - `S[i] = S[i + 1] + cost[i]`
   - `S[i]` stores the sum of all `cost` elements from index $i$ to $n-1$.

3. **Dynamic Programming (`dp` array):**
   - `dp[j]` represents the minimum cost to validly partition the prefix `nums[0..j-1]`.
   - `dp[0]` is implicitly initialized to `0` (the base case for an empty prefix).
   - For each end position $j$ from $1$ to $n$:
     - Initialize `dp[j] = Long.MAX_VALUE`.
     - Iterate through all possible previous split points $i$ ($0 \le i < j$), considering $[i, j-1]$ as the latest subarray.
     - Transition:
       $$\text{dp}[j] = \min_{0 \le i < j} \left( \text{dp}[i] + (N[j] - N[i] + k) \times S[i] \right)$$

4. **Return Result:**
   - The final answer for partitioning the entire array of length $n$ is stored in `dp[n]`.

---

### 🧩 Algorithm

- **DP State:** `dp[j]` is the minimum cost to partition the prefix `nums[0..j-1]`.
- **Base Case:** `dp[0] = 0`
- **Recurrence Relation:**
  $$\text{dp}[j] = \min_{0 \le i < j} \Big( \text{dp}[i] + (N[j] - N[i] + k) \cdot S[i] \Big)$$
- **Invariants:**
  - `N[x]` contains $\sum_{p=0}^{x-1} \text{nums}[p]$.
  - `S[x]` contains $\sum_{p=x}^{n-1} \text{cost}[p]$.

---

### ✅ Why This Works

Consider an element at index $x$ belonging to the $m$-th subarray $[l_m, r_m]$. 
In the original formula, $cost[x]$ is multiplied by $\text{sum}(nums[0..r_m]) + k \times m$.

In this implementation, whenever a subarray $[l_p, r_p]$ is chosen for $p = 1, \dots, m$:
- Its term $(N[r_p + 1] - N[l_p] + k)$ is multiplied by $S[l_p]$.
- Since $x \ge l_p$ for all $p \le m$, $cost[x]$ is included in $S[l_p]$.
- Therefore, $cost[x]$ accumulates the coefficient:
  $$\sum_{p=1}^m (N[r_p + 1] - N[l_p] + k) = N[r_m + 1] + k \cdot m = \text{sum}(nums[0..r_m]) + k \cdot m$$

This algebraic equivalence guarantees that summing $(N[j] - N[i] + k) \times S[i]$ over all chosen partitions yields the exact cost defined in the problem.

---

### ⏱️ Complexity

- **Time Complexity:** $\mathcal{O}(n^2)$
  - Computing prefix array `N` takes $\mathcal{O}(n)$ time.
  - Computing suffix array `S` takes $\mathcal{O}(n)$ time.
  - The nested loops for `dp` run $\frac{n(n+1)}{2}$ iterations. Each inner step performs $\mathcal{O}(1)$ operations.
  - Total time complexity: $\mathcal{O}(n^2)$. Given $n \le 1000$, $n^2 \approx 10^6$ operations, which easily runs well within typical 1-second limits.

- **Space Complexity:** $\mathcal{O}(n)$
  - Arrays `N`, `S`, and `dp` each take $\mathcal{O}(n)$ space.
  - Total space complexity: $\mathcal{O}(n)$.

---

### 🧠 DSA Pattern

- **Dynamic Programming (1D DP)**
- **Prefix Sums & Suffix Sums**

---

### ⚠️ Common Mistakes

1. **Integer Overflow:**
   - Costs can grow large due to multiplications involving prefix/suffix sums. Using `long[]` for `N`, `S`, and `dp` prevents standard 32-bit integer overflow.
2. **Incorrect Initializations:**
   - Setting `dp[j] = Long.MAX_VALUE` without taking care during addition could wrap around to negative numbers if `dp[i]` were `Long.MAX_VALUE`. However, because `dp[0] = 0` and loops run sequentially from $j=1$, `dp[i]` will always hold a valid computed value.
3. **Off-by-one errors in ranges:**
   - `N` needs size $n+1$ to allow 1-based indexing for prefix sums, and `S` needs size $n+1$ so `S[n]` acts as a valid base zero.

---

### 🚀 Optimization Notes

- **Current Implementation Efficiency:** 
  The solution runs in $\mathcal{O}(n^2)$ time and $\mathcal{O}(n)$ space. For $n \le 1000$, this approach is optimal enough to pass cleanly within execution time limits.
- **Convex Hull Trick / CHT Potential:**
  The state transition equation $\text{dp}[j] = \min_{i < j} (\text{dp}[i] - N[i] \cdot S[i] + k \cdot S[i] + N[j] \cdot S[i])$ is of the linear form $y = m \cdot x + c$ where $x = N[j]$ and line slope $m = S[i]$. However, since $n \le 1000$, the $\mathcal{O}(n^2)$ DP is straightforward, easy to maintain, and avoids complex CHT implementation bugs.
