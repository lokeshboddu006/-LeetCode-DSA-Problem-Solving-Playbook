<h2><a href="https://leetcode.com/problems/first-bad-version">First Bad Version</a></h2> <img src='https://img.shields.io/badge/Difficulty-Easy-brightgreen' alt='Difficulty: Easy' /><hr><p>You are a product manager and currently leading a team to develop a new product. Unfortunately, the latest version of your product fails the quality check. Since each version is developed based on the previous version, all the versions after a bad version are also bad.</p>

<p>Suppose you have <code>n</code> versions <code>[1, 2, ..., n]</code> and you want to find out the first bad one, which causes all the following ones to be bad.</p>

<p>You are given an API <code>bool isBadVersion(version)</code> which returns whether <code>version</code> is bad. Implement a function to find the first bad version. You should minimize the number of calls to the API.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> n = 5, bad = 4
<strong>Output:</strong> 4
<strong>Explanation:</strong>
call isBadVersion(3) -&gt; false
call isBadVersion(5)&nbsp;-&gt; true
call isBadVersion(4)&nbsp;-&gt; true
Then 4 is the first bad version.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> n = 1, bad = 1
<strong>Output:</strong> 1
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= bad &lt;= n &lt;= 2<sup>31</sup> - 1</code></li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

The problem requires finding the first version that fails a quality check. Since any version developed after a bad version is also bad, the boolean status returned by `isBadVersion(version)` forms a sorted/monotonic pattern: `[false, false, ..., false, true, true, ..., true]`.

Because the underlying property is monotonic, your code uses **Binary Search** to continuously halve the search range `[1, n]` until it converges on the exact boundary where versions transition from good (`false`) to bad (`true`).

### 🔍 Approach

1. **Initialize Range**: Set `low = 1` and `high = n`, defining the initial search space of possible version numbers.
2. **Loop Condition (`while (low < high)`)**:
   - The loop continues as long as there are at least two candidate versions in the range.
3. **Calculate Midpoint**:
   - Compute `mid = low + (high - low) / 2`. This calculation prevents potential integer overflow that could occur with `(low + high) / 2` when dealing with large values of `n`.
4. **Query API and Shrink Range**:
   - `if (isBadVersion(mid))`: If `mid` is bad, it might be the *first* bad version, or the first bad version occurred before `mid`. Thus, set `high = mid` to keep `mid` within the search space.
   - `else`: If `mid` is good, the first bad version must be strictly after `mid`. Thus, set `low = mid + 1`.
5. **Termination and Result**:
   - When `low == high`, the search space has shrunk to a single version, which is guaranteed to be the first bad version. Return `low`.

### 🧩 Algorithm

- **Binary Search Condition**: Find the minimal index `x` in `[1, n]` such that `isBadVersion(x) == true`.
- **Search Space Invariant**: The first bad version always lies inside the inclusive range `[low, high]`.
- **Midpoint Formula**: `mid = low + (high - low) / 2`
- **State Transitions**:
  - `isBadVersion(mid) == true` $\implies$ `high = mid`
  - `isBadVersion(mid) == false` $\implies$ `low = mid + 1`

### ✅ Why This Works

- **Preserving Correctness**:
  - If `mid` is a bad version, discarding `mid` completely (e.g., setting `high = mid - 1`) could accidentally throw away the first bad version if `mid` itself was the answer. Setting `high = mid` preserves `mid` as a potential candidate.
  - If `mid` is not a bad version, all versions $\le$ `mid` are also guaranteed not to be bad. Thus, setting `low = mid + 1` safely eliminates `mid` and all versions before it.
- **Progress Guarantee**:
  - Since `mid = low + (high - low) / 2` uses integer division, when `low < high`, `mid` is strictly less than `high`.
  - Therefore, `high = mid` strictly reduces `high`, and `low = mid + 1` strictly increases `low`. This ensures the algorithm never gets stuck in an infinite loop and always terminates when `low == high`.

### ⏱️ Complexity

- **Time Complexity:** $\mathcal{O}(\log n)$. The search space `[low, high]` is halved in each iteration, resulting in at most $\approx \log_2(n)$ calls to `isBadVersion`.
- **Space Complexity:** $\mathcal{O}(1)$. The implementation only uses a few primitive integer variables (`low`, `high`, `mid`) requiring constant extra space.

### 🧠 DSA Pattern

- **Binary Search** (Lower Bound Variant / Finding the first true in a boolean array)

### ⚠️ Common Mistakes

1. **Integer Overflow in Mid Calculation**: Writing `mid = (low + high) / 2` instead of `mid = low + (high - low) / 2` can cause integer overflow when `low + high > Integer.MAX_VALUE` ($2^{31} - 1$). Your code correctly avoids this.
2. **Incorrect Loop Condition**: Changing the loop condition to `while (low <= high)` while using `high = mid` leads to an infinite loop when `low == high`, because `mid` will equal `low`, leaving `high` unchanged.
3. **Off-by-One on Bad Version Branch**: Setting `high = mid - 1` when `isBadVersion(mid)` is `true` risks overshooting and skipping the answer if `mid` was indeed the first bad version.

### 🚀 Optimization Notes

- **Optimal Solution**: Your solution is already optimal in terms of both time ($\mathcal{O}(\log n)$ API calls) and space ($\mathcal{O}(1)$ memory).
- **Overflow Prevention**: Your implementation correctly handles the large input constraint (`n <= 2^31 - 1`) via `low + (high - low) / 2`. No additional optimizations are needed.
