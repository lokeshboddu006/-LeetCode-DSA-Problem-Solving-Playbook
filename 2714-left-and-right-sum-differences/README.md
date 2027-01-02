<h2><a href="https://leetcode.com/problems/left-and-right-sum-differences">Left and Right Sum Differences</a></h2> <img src='https://img.shields.io/badge/Difficulty-Easy-brightgreen' alt='Difficulty: Easy' /><hr><p>You are given a <strong>0-indexed</strong> integer array <code>nums</code> of size <code>n</code>.</p>

<p>Define two arrays <code>leftSum</code> and <code>rightSum</code> where:</p>

<ul>
	<li><code>leftSum[i]</code> is the sum of elements to the left of the index <code>i</code> in the array <code>nums</code>. If there is no such element, <code>leftSum[i] = 0</code>.</li>
	<li><code>rightSum[i]</code> is the sum of elements to the right of the index <code>i</code> in the array <code>nums</code>. If there is no such element, <code>rightSum[i] = 0</code>.</li>
</ul>

<p>Return an integer array <code>answer</code> of size <code>n</code> where <code>answer[i] = |leftSum[i] - rightSum[i]|</code>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> nums = [10,4,8,3]
<strong>Output:</strong> [15,1,11,22]
<strong>Explanation:</strong> The array leftSum is [0,10,14,22] and the array rightSum is [15,11,3,0].
The array answer is [|0 - 15|,|10 - 11|,|14 - 3|,|22 - 0|] = [15,1,11,22].
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> nums = [1]
<strong>Output:</strong> [0]
<strong>Explanation:</strong> The array leftSum is [0] and the array rightSum is [0].
The array answer is [|0 - 0|] = [0].
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= nums.length &lt;= 1000</code></li>
	<li><code>1 &lt;= nums[i] &lt;= 10<sup>5</sup></code></li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

Instead of creating separate arrays for the left sums and right sums (which would take extra memory and multiple extra passes), your solution uses two running sum variables: `ls` (left sum) and `rs` (right sum).

By precalculating the total sum of the entire array into `rs`, `rs` initially acts as the sum of all elements. As you iterate through the array:
- Subtracting `nums[i]` from `rs` transforms `rs` into the sum of elements strictly to the right of index `i`.
- `ls` holds the sum of elements strictly to the left of index `i`.

This allows you to compute the absolute difference at each index on the fly in a single second pass.

### 🔍 Approach

1. **Calculate Total Array Sum**:
   - Loop through `nums` from `i = 0` to `n - 1` and accumulate all elements into `rs`.

2. **Initialize State**:
   - Set `ls = 0` (since there are no elements to the left of index `0`).
   - Instantiate the result array `a` of size `n`.

3. **Compute Left-Right Differences**:
   - Loop through index `i` from `0` to `n - 1`:
     - `rs -= nums[i]`: Remove the current element from `rs`. `rs` now strictly represents the sum of elements to the right of index `i`.
     - `a[i] = Math.abs(ls - rs)`: Calculate the absolute difference between `ls` (left sum) and `rs` (right sum) and store it in `a[i]`.
     - `ls += nums[i]`: Add the current element to `ls` so it becomes the left sum for the next index `i + 1`.

4. **Return Result**:
   - Return the array `a`.

### 🧩 Algorithm

- **Phase 1 (Total Sum)**:
  $$rs = \sum_{k=0}^{n-1} \text{nums}[k]$$

- **Phase 2 (Invariants at index $i$)**:
  - Before step $i$: `rs` contains $\sum_{k=i}^{n-1} \text{nums}[k]$ and `ls` contains $\sum_{k=0}^{i-1} \text{nums}[k]$.
  - Right Sum update: $\text{rs}_{\text{new}} = \text{rs} - \text{nums}[i] = \sum_{k=i+1}^{n-1} \text{nums}[k]$
  - Answer calculation: $a[i] = |\text{ls} - \text{rs}_{\text{new}}|$
  - Left Sum update: $\text{ls}_{\text{new}} = \text{ls} + \text{nums}[i] = \sum_{k=0}^{i} \text{nums}[k]$

### ✅ Why This Works

- **Correct Right Sum**: By subtracting `nums[i]` from `rs` *before* calculating `a[i]`, `rs` excludes both the elements before index `i` and `nums[i]` itself, correctly leaving only the sum of elements strictly to the right of `i`.
- **Correct Left Sum**: `ls` starts at `0` for $i = 0$. By adding `nums[i]` to `ls` *after* calculating `a[i]`, `ls` accumulates elements up to index $i$, ensuring index $i + 1$ sees the correct sum of all elements to its left.
- **Absolute Difference**: `Math.abs(ls - rs)` directly satisfies the problem requirement $| \text{leftSum}[i] - \text{rightSum}[i] |$.

### ⏱️ Complexity

- **Time Complexity**: $\mathcal{O}(n)$ — The solution makes two separate passes over the array of size $n$: one pass to compute the total sum, and one pass to compute the absolute differences.
- **Space Complexity**: $\mathcal{O}(1)$ auxiliary space — Only two integer variables (`ls` and `rs`) are used for computation. The output array `a` of size $n$ is required to return the result.

### 🧠 DSA Pattern

- **Prefix Sum / Running Sum**: Using dynamic variables to keep track of cumulative left and right sums without allocating auxiliary prefix/suffix arrays.

### ⚠️ Common Mistakes

1. **Incorrect Operation Order**:
   - If `rs -= nums[i]` was performed *after* computing `a[i]`, `rs` would include `nums[i]`, leading to incorrect right sum values.
   - If `ls += nums[i]` was performed *before* computing `a[i]`, `ls` would incorrectly include `nums[i]` in the left sum for the current index.
   The exact sequence (`rs -= nums[i]` $\rightarrow$ compute $\rightarrow$ `ls += nums[i]`) is essential.

2. **Integer Overflow (General Context)**:
   - For this problem, constraints state $n \le 1000$ and $\text{nums}[i] \le 10^5$, meaning the maximum possible sum is $10^8$, which fits safely inside a standard 32-bit signed Java `int`. However, if constraints were larger ($> 2 \times 10^9$), `ls` and `rs` would overflow an `int`.

### 🚀 Optimization Notes

- **Optimal Auxiliary Space**: The solution already optimizes memory usage to $\mathcal{O}(1)$ auxiliary space by avoiding the allocation of dedicated `leftSum` and `rightSum` arrays.
- **Time Complexity**: $\mathcal{O}(n)$ is optimal because every element must be visited at least once to compute the total sum and the answer.
