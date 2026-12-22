<h2><a href="https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters">Minimum Deletions for At Most K Distinct Characters</a></h2> <img src='https://img.shields.io/badge/Difficulty-Easy-brightgreen' alt='Difficulty: Easy' /><hr><p>You are given a string <code>s</code> consisting of lowercase English letters, and an integer <code>k</code>.</p>

<p>Your task is to delete some (possibly none) of the characters in the string so that the number of <strong>distinct</strong> characters in the resulting string is <strong>at most</strong> <code>k</code>.</p>

<p>Return the <strong>minimum</strong> number of deletions required to achieve this.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = &quot;abc&quot;, k = 2</span></p>

<p><strong>Output:</strong> <span class="example-io">1</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li><code>s</code> has three distinct characters: <code>&#39;a&#39;</code>, <code>&#39;b&#39;</code> and <code>&#39;c&#39;</code>, each with a frequency of 1.</li>
	<li>Since we can have at most <code>k = 2</code> distinct characters, remove all occurrences of any one character from the string.</li>
	<li>For example, removing all occurrences of <code>&#39;c&#39;</code> results in at most <code>k</code> distinct characters. Thus, the answer is 1.</li>
</ul>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = &quot;aabb&quot;, k = 2</span></p>

<p><strong>Output:</strong> <span class="example-io">0</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li><code>s</code> has two distinct characters (<code>&#39;a&#39;</code> and <code>&#39;b&#39;</code>) with frequencies of 2 and 2, respectively.</li>
	<li>Since we can have at most <code>k = 2</code> distinct characters, no deletions are required. Thus, the answer is 0.</li>
</ul>
</div>

<p><strong class="example">Example 3:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = &quot;yyyzz&quot;, k = 1</span></p>

<p><strong>Output:</strong> <span class="example-io">2</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li><code>s</code> has two distinct characters (<code>&#39;y&#39;</code> and <code>&#39;z&#39;</code>) with frequencies of 3 and 2, respectively.</li>
	<li>Since we can have at most <code>k = 1</code> distinct character, remove all occurrences of any one character from the string.</li>
	<li>Removing all <code>&#39;z&#39;</code> results in at most <code>k</code> distinct characters. Thus, the answer is 2.</li>
</ul>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= s.length &lt;= 16</code></li>
	<li><code>1 &lt;= k &lt;= 16</code></li>
	<li><code>s</code> consists only of lowercase English letters.</li>
</ul>

<p> </p>

---

## 🧠 AI Explanation

### 💡 Intuition

To reduce the string so that it has at most $k$ distinct characters with the minimum number of total deletions, we must completely remove all occurrences of certain distinct character types. Removing only some occurrences of a character without eliminating it completely does not reduce the number of distinct characters in the string.

The greedy choice is to completely eliminate the characters that appear least frequently. By ordering the non-zero frequencies from smallest to largest, we can simply pick and sum the smallest frequencies until the number of remaining distinct characters is at most $k$.

### 🔍 Approach

1. **Frequency Counting**:
   - We declare an array `freq` of size `26` to store the occurrences of each lowercase English letter (`s.charAt(i) - 'a'`).
   - We iterate through `s` using `s.toCharArray()` and increment `freq[ch - 'a']`.

2. **Filter Active Frequencies**:
   - We create a `List<Integer>` named `f`.
   - We loop over `freq` and add all values where `x > 0` (characters that actually appear in `s`).

3. **Sort Frequencies**:
   - We sort `f` in non-decreasing order using `Collections.sort(f)`. The smallest frequencies are now at the beginning of the list.

4. **Determine Removal Count**:
   - We compute `remove = Math.max(0, f.size() - k)`. If the number of distinct characters (`f.size()`) is already less than or equal to $k$, `remove` will be `0`.

5. **Sum Deletions**:
   - We iterate from `i = 0` to `remove - 1` and accumulate the values `f.get(i)` into `ans`.
   - Finally, we return `ans`.

### 🧩 Algorithm

- **Greedy Rule**: Sort non-zero frequencies in non-decreasing order $f_0 \le f_1 \le \dots \le f_{m-1}$ (where $m = f.\text{size()}$).
- **Target Count**: $\text{remove} = \max(0, m - k)$.
- **Deletion Total**:
  $$\text{ans} = \sum_{i=0}^{\text{remove}-1} f[i]$$

### ✅ Why This Works

- **Necessity of Full Removal**: Partial deletion of a character's instances does not reduce the number of distinct characters. Therefore, to decrease the distinct character count by $1$, we must delete all occurrences of one character.
- **Optimality of Greedy Choice**: If we need to remove $m - k$ distinct characters, picking the $m - k$ characters with the smallest frequencies guarantees the minimum sum of deleted character counts.

### ⏱️ Complexity

- **Time Complexity**: $O(N)$
  - Iterating over string `s` of length $N$ takes $O(N)$ time.
  - Filtering positive frequencies takes $O(26) = O(1)$ time.
  - Sorting `f` takes $O(U \log U)$ time, where $U \le 26$ is the number of distinct characters. This is bounded by $O(26 \log 26) = O(1)$.
  - Summing the smallest frequencies takes at most $26$ operations, which is $O(1)$.
  - **Total Time Complexity**: $O(N)$.

- **Space Complexity**: $O(1)$
  - The `freq` array has fixed length `26`.
  - The `f` list contains at most `26` integers.
  - **Total Auxiliary Space**: $O(1)$ (or $O(U)$ where $U \le 26$).

### 🧠 DSA Pattern

- **Greedy**
- **Hashing / Frequency Counting**

### ⚠️ Common Mistakes

1. **Not using `Math.max(0, f.size() - k)`**: If $f.\text{size()} < k$, `f.size() - k` would be negative, which could cause an index out of bounds or logic error if not handled.
2. **Deleting partial occurrences**: Assuming deleting individual characters without fully wiping out character types reduces distinct character counts.
3. **Sorting fixed-size collections**: Worrying about sorting performance when the upper bound of elements is fixed at 26 (alphabet size).

### 🚀 Optimization Notes

- The solution is already optimal with $O(N)$ time complexity and $O(1)$ auxiliary space.
- An optional minor micro-optimization would be using `Arrays.sort(freq)` directly on the primitive array instead of creating a `List<Integer>` object, but given $U \le 26$, the overhead of `List<Integer>` is completely negligible.
