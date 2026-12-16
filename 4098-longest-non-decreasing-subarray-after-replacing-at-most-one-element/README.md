<h2><a href="https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element">Longest Non-Decreasing Subarray After Replacing at Most One Element</a></h2> <img src='https://img.shields.io/badge/Difficulty-Medium-orange' alt='Difficulty: Medium' /><hr><p>You are given an integer array <code>nums</code>.</p>

<p>You are allowed to replace <strong>at most</strong> one element in the array with any other integer value of your choice.</p>

<p>Return the length of the <strong>longest non-decreasing <span data-keyword="subarray">subarray</span></strong> that can be obtained after performing at most one replacement.</p>

<p>An array is said to be <strong>non-decreasing</strong> if each element is greater than or equal to its previous one (if it exists).</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">nums = [1,2,3,1,2]</span></p>

<p><strong>Output:</strong> <span class="example-io">4</span></p>

<p><strong>Explanation:</strong></p>

<p>Replacing <code>nums[3] = 1</code> with 3 gives the array [1, 2, 3, 3, 2].</p>

<p>The longest non-decreasing subarray is [1, 2, 3, 3], which has a length of 4.</p>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">nums = [2,2,2,2,2]</span></p>

<p><strong>Output:</strong> <span class="example-io">5</span></p>

<p><strong>Explanation:</strong></p>

<p>All elements in <code>nums</code> are equal, so it is already non-decreasing and the entire <code>nums</code> forms a subarray of length 5.</p>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= nums.length &lt;= 10<sup>5</sup></code></li>
	<li><code>-10<sup>9</sup> &lt;= nums[i] &lt;= 10<sup>9</sup></code>​​​​​​​</li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

The solution is based on a **Prefix and Suffix Dynamic Programming** technique.

When allowed to change at most one element in `nums` at index `i`, there are two main ways to maximize the non-decreasing subarray length:
1. **Extend an existing continuous non-decreasing subarray**: Take any existing non-decreasing subarray and replace the element right before it or right after it to extend its length by `1` (capped at array length `n`).
2. **Bridge two non-decreasing subarrays**: Replace element `nums[i]` to join the non-decreasing subarray ending at `i - 1` with the non-decreasing subarray starting at `i + 1`. This bridge is valid whenever `nums[i - 1] <= nums[i + 1]`, because we can pick any value for `nums[i]` between `nums[i - 1]` and `nums[i + 1]`.

---

### 🔍 Approach

1. **Left-to-Right Pass (`left` array)**:
   - `left[i]` stores the length of the longest non-decreasing subarray ending at index `i`.
   - Initialized with `1` for all elements.
   - For `i` from `1` to `n - 1`: if `nums[i - 1] <= nums[i]`, then `left[i] = left[i - 1] + 1`.

2. **Right-to-Left Pass (`right` array)**:
   - `right[i]` stores the length of the longest non-decreasing subarray starting at index `i`.
   - Initialized with `1` for all elements.
   - For `i` from `n - 2` down to `0`: if `nums[i] <= nums[i + 1]`, then `right[i] = right[i + 1] + 1`.

3. **Base Length Calculation**:
   - Compute `ans = Math.min(Arrays.stream(left).max().getAsInt() + 1, n)`. This accounts for taking the maximum existing non-decreasing subarray length and extending it by `1` element, bounded by `n`.

4. **Bridging Check**:
   - Loop `i` from `1` to `n - 2`.
   - At each index `i`, check if `nums[i - 1] <= nums[i + 1]`.
   - If true, `nums[i]` can be replaced to seamlessly connect the non-decreasing subarray ending at `i - 1` and the one starting at `i + 1`.
   - The total length formed is `left[i - 1] + 1 + right[i + 1]` (`+ 1` for the replaced element `nums[i]`).
   - Update `ans = Math.max(ans, left[i - 1] + 1 + right[i + 1])`.

5. Return `ans`.

---

### 🧩 Algorithm

- **DP States**:
  - `left[i]`: Longest non-decreasing subarray ending at `i`.
  - `right[i]`: Longest non-decreasing subarray starting at `i`.
- **Transitions**:
  - $left[i] = left[i - 1] + 1 \quad \text{if } nums[i - 1] \le nums[i]$
  - $right[i] = right[i + 1] + 1 \quad \text{if } nums[i] \le nums[i + 1]$
- **Bridging Condition**:
  - For $1 \le i \le n - 2$:
    $$\text{if } nums[i - 1] \le nums[i + 1]: \quad ans = \max(ans, left[i - 1] + 1 + right[i + 1])$$

---

### ✅ Why This Works

- **Single element extension**: Any single non-decreasing subarray of length $L$ can always be extended to length $\min(L + 1, n)$ by modifying either its predecessor or successor element to match the boundary requirement.
- **Bridging validity**: If $nums[i - 1] \le nums[i + 1]$, setting $nums[i] = nums[i - 1]$ ensures that $nums[i - 1] \le nums[i] \le nums[i + 1]$. Thus, the segment $[i - left[i - 1] + 1, \dots, i - 1]$, the modified element at index $i$, and the segment $[i + 1, \dots, i + right[i + 1]]$ together form one single continuous non-decreasing subarray of total length $left[i - 1] + 1 + right[i + 1]$.

---

### ⏱️ Complexity

- **Time Complexity**: $\mathcal{O}(n)$
  - Left DP pass: $\mathcal{O}(n)$
  - Right DP pass: $\mathcal{O}(n)$
  - Finding maximum using `Arrays.stream(left).max()`: $\mathcal{O}(n)$
  - Bridge check loop: $\mathcal{O}(n)$
  - Overall time complexity is linear in terms of array size $n$.

- **Space Complexity**: $\mathcal{O}(n)$
  - Uses two auxiliary arrays `left` and `right`, each of size $n$.

---

### 🧠 DSA Pattern

- **Dynamic Programming (Prefix & Suffix DP)**: Precomputing state values from both left-to-right and right-to-left to quickly evaluate the impact of replacing an intermediate element at index `i`.

---

### ⚠️ Common Mistakes

1. **Stream Overhead**: `Arrays.stream(left).max().getAsInt()` creates stream objects and adds runtime overhead in Java competitive programming compared to maintaining a maximum variable during the first loop.
2. **Out of Bounds in Bridging**: The loop for bridging must run from `i = 1` to `i = n - 2`. Accessing `nums[i - 1]` or `nums[i + 1]` outside these bounds causes `ArrayIndexOutOfBoundsException`.
3. **Missing the Base Case Extension**: Only checking the bridging condition (`left[i - 1] + 1 + right[i + 1]`) without initializing `ans` to `max(left) + 1` would fail on inputs where replacing an edge element yields the optimal subarray.

---

### 🚀 Optimization Notes

- **Avoid Stream Operations**: Replacing `Arrays.stream(left).max().getAsInt()` with a tracking variable during the `left` array population avoids Java Stream overhead.
- **Space Reduction**: The solution explicitly allocates two full arrays of size $n$. While $\mathcal{O}(n)$ space is standard for prefix/suffix DP, keeping explicit arrays makes the code very readable and less error-prone.
