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

The problem asks for the minimum total cost to divide `nums` into $M$ subarrays where the $m$-th subarray (from index $l$ to $r$) costs:
$$(\text{prefix sum of nums up to } r + k \cdot m) \times (\sum_{x=l}^{r} \text{cost}[x])$$

Notice that the factor $(\text{prefix sum up to } r + k \cdot m)$ for the $m$-th subarray can be rewritten as the sum of incremental terms over all preceding subarrays up to $m$:
$$\sum_{p=1}^m \Big((N[r_p] - N[r_{p-1}]) + k\Big)$$
where $N$ represents prefix sums of `nums`.

If we reverse the order of summation across all subarrays, instead of grouping by subarray and multiplying by that subarray's `cost` sum, we can group by transition steps! Each transition from index $i$ to $j$ adds $(N[j] - N[i] + k)$ to the multiplier of **all remaining elements** in `cost` from index $i$ to $n-1$. The sum of all remaining cost elements starting at index $i$ is simply the suffix sum $S[i] = \sum_{x=i}^{n-1} \text{cost}[x]$.

Thus, forming a subarray from index $i$ to $j-1$ adds a cost increment of $(N[j] - N[i] + k) \times S[i]$ to the total sum. This mathematical transformation completely eliminates the need to track the subarray order $m$ in the DP state!

### 🔍 Approach

1. **Prefix Sum of `nums` (`N`)**:
   - `N` is a 1D `long` array of size $n+1$, where `N[x]` stores the sum of `nums[0 ... x-1]`.
   - `N[j] - N[i]` yields the sum of elements in `nums` from index $i$ to $j-1$.

2. **Suffix Sum of `cost` (`S`)**:
   - `S` is a 1D `long` array of size $n+1$, constructed from right to left, where `S[i]` stores the sum of `cost[i ... n-1]`.

3. **Dynamic Programming Array (`dp`)**:
   - `dp[j]` represents the minimum total cost to partition the prefix `nums[0 ... j-1]` into valid subarrays.
   - `dp[0]` is initialized to `0` by default.

4. **DP Transitions**:
   - Iterate $j$ from $1$ to $n$:
     - Initialize `dp[j] = Long.MAX_VALUE`.
     - Iterate $i$ from $0$ to $j-1$ (trying all possible previous partition split points):
       - Update `dp[j]` with `Math.min(dp[j], dp[i] + (N[j] - N[i] + k) * S[i])`.
   - Return `dp[n]`, which contains the minimum total cost to divide the full array.

### 🧩 Algorithm

- **Precomputations**:
  - Prefix sum: `N[i + 1] = N[i] + nums[i]` for $i \in [0, n-1]$
  - Suffix sum: `S[i] = S[i + 1] + cost[i]` for $i \in [n-1, 0]$

- **DP Definition**:
  - `dp[j]` = minimum accumulated cost to divide `nums[0 ... j-1]`.

- **Base Case**:
