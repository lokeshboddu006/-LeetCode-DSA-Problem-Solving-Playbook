<h2><a href="https://leetcode.com/problems/replace-elements-in-an-array">Replace Elements in an Array</a></h2> <img src='https://img.shields.io/badge/Difficulty-Medium-orange' alt='Difficulty: Medium' /><hr><p>You are given a <strong>0-indexed</strong> array <code>nums</code> that consists of <code>n</code> <strong>distinct</strong> positive integers. Apply <code>m</code> operations to this array, where in the <code>i<sup>th</sup></code> operation you replace the number <code>operations[i][0]</code> with <code>operations[i][1]</code>.</p>

<p>It is guaranteed that in the <code>i<sup>th</sup></code> operation:</p>

<ul>
	<li><code>operations[i][0]</code> <strong>exists</strong> in <code>nums</code>.</li>
	<li><code>operations[i][1]</code> does <strong>not</strong> exist in <code>nums</code>.</li>
</ul>

<p>Return <em>the array obtained after applying all the operations</em>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> nums = [1,2,4,6], operations = [[1,3],[4,7],[6,1]]
<strong>Output:</strong> [3,2,7,1]
<strong>Explanation:</strong> We perform the following operations on nums:
- Replace the number 1 with 3. nums becomes [<u><strong>3</strong></u>,2,4,6].
- Replace the number 4 with 7. nums becomes [3,2,<u><strong>7</strong></u>,6].
- Replace the number 6 with 1. nums becomes [3,2,7,<u><strong>1</strong></u>].
We return the final array [3,2,7,1].
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> nums = [1,2], operations = [[1,3],[2,1],[3,2]]
<strong>Output:</strong> [2,1]
<strong>Explanation:</strong> We perform the following operations to nums:
- Replace the number 1 with 3. nums becomes [<u><strong>3</strong></u>,2].
- Replace the number 2 with 1. nums becomes [3,<u><strong>1</strong></u>].
- Replace the number 3 with 2. nums becomes [<u><strong>2</strong></u>,1].
We return the array [2,1].
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>n == nums.length</code></li>
	<li><code>m == operations.length</code></li>
	<li><code>1 &lt;= n, m &lt;= 10<sup>5</sup></code></li>
	<li>All the values of <code>nums</code> are <strong>distinct</strong>.</li>
	<li><code>operations[i].length == 2</code></li>
	<li><code>1 &lt;= nums[i], operations[i][0], operations[i][1] &lt;= 10<sup>6</sup></code></li>
	<li><code>operations[i][0]</code> will exist in <code>nums</code> when applying the <code>i<sup>th</sup></code> operation.</li>
	<li><code>operations[i][1]</code> will not exist in <code>nums</code> when applying the <code>i<sup>th</sup></code> operation.</li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

Instead of modifying the `nums` array for every single operation (which would be slow) or tracking element indices forward, your solution processes the `operations` array **in reverse order**.

By working backwards from the last operation to the first, any chain of replacements (e.g., $A \to B$ followed later by $B \to C$) is resolved from the end. When processing $A \to B$, the mapping for $B \to C$ has already been recorded. Thus, $A$ can directly map to $C$. This allows you to construct a single map of initial values to their ultimate final values, followed by a single pass to transform the original `nums` array.

### 🔍 Approach

1. **Map Initialization**:
   Create a `HashMap<Integer, Integer> ends` to store the mapping from a starting integer to its final target value.

2. **Reverse Operation Processing**:
   - Loop backwards from `operations.length - 1` down to `0`.
   - For each operation `[operations[i][0], operations[i][1]]`:
     - Let $u = \text{operations}[i][0]$ (the number being replaced) and $v = \text{operations}[i][1]$ (the replacement number).
     - Check if $v$ itself was already mapped to a final destination by a later operation using `ends.getOrDefault(v, v)`.
     - Put $(u, \text{final\_target\_of\_v})$ into `ends`.

3. **Array Update**:
   - Loop forward through `nums` from index `0` to `nums.length - 1`.
   - For each element `nums[i]`, replace it with `ends.getOrDefault(nums[i], nums[i])`. If `nums[i]` was modified by operations, it gets its final value; otherwise, it remains as is.

4. **Return Result**:
   Return the mutated `nums` array.

### 🧩 Algorithm

1. **Backward Mapping Construction**:
   For $i = m - 1$ down to $0$:
   $$\text{ends}[\text{operations}[i][0]] = \text{ends.getOrDefault}(\text{operations}[i][1], \text{operations}[i][1])$$

2. **Direct Transformation**:
   For $i = 0$ to $n - 1$:
   $$\text{nums}[i] = \text{ends.getOrDefault}(\text{nums}[i], \text{nums}[i])$$

### ✅ Why This Works

The problem guarantees that all numbers in `nums` are distinct and that in each operation $[u, v]$, $u$ exists in the current array state while $v$ does not.

When a sequence of replacements occurs (e.g., $1 \to 3$, then $3 \to 2$), the final state of $1$ must be $2$. By traversing operations backwards:
- First, operation $[3, 2]$ is encountered, recording `ends[3] = 2`.
- Next, operation $[1, 3]$ is encountered. Looking up `ends.getOrDefault(3, 3)` yields `2`, so `ends[1] = 2` is stored.

By the time the forward loop on `nums` runs, `ends` maps each modified number directly to its final value in $\mathcal{O}(1)$ lookup time, maintaining exact correctness in a single pass over `nums`.

### ⏱️ Complexity

- **Time Complexity:** $\mathcal{O}(n + m)$
  - Reverse loop over `operations` of length $m$: $\mathcal{O}(m)$ time, assuming $\mathcal{O}(1)$ average time for `HashMap` operations.
  - Forward loop over `nums` of length $n$: $\mathcal{O}(n)$ time.
  - Overall time complexity is linear, $\mathcal{O}(n + m)$.

- **Space Complexity:** $\mathcal{O}(m)$
  - The `ends` map stores at most $m$ key-value pairs (one for each operation).

### 🧠 DSA Pattern

- **Hashing** (`HashMap` for dynamic key-value lookups)
- **Reverse Processing / Backward Iteration** (resolving dependency chains by iterating from future states to past states)

### ⚠️ Common Mistakes

1. **Iterating Forwards Instead of Backwards**: If you iterate forwards through `operations`, $A \to B$ would map $A \to B$, and then $B \to C$ would map $B \to C$, but $A$'s mapping would stay stuck at $B$ unless you actively update all existing map values or traverse chains during element updates.
2. **Missing Default in `getOrDefault`**: Forgetting that `operations[i][1]` might not be present in `ends` yet (i.e., it is not replaced in any later operation) would lead to putting `null` into the map if using standard `get()`.

### 🚀 Optimization Notes

- This solution is asymptotically optimal with $\mathcal{O}(n + m)$ time complexity.
- Because the constraints specify values up to $10^6$, a direct array (`int[]`) could technically be used as a map to avoid `HashMap` boxing/unboxing overhead, but `HashMap` keeps the memory footprint proportional to $m$ rather than the max value size ($10^6$).
