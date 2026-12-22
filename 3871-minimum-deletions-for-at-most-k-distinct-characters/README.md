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

To minimize the total number of character deletions while leaving at most $k$ distinct characters in the string, we should greedily keep the characters that appear most frequently. 

By retaining the $k$ characters with the highest frequencies and completely removing all occurrences of all other characters, we delete the minimum possible number of characters.

### 🔍 Approach

1. **Frequency Counting**:
   - Create a fixed-size integer array `counts` of size `26` to store the frequency of each lowercase English letter (`'a'` to `'z'`).
   - Iterate through every character `c` in the input string `s` using `s.toCharArray()` and increment `counts[c - 'a']`.

2. **Sorting Frequencies**:
   - Call `Arrays.sort(counts)` to sort the 26 frequency counts in non-decreasing (ascending) order.
   - After sorting, the characters with the smallest frequencies (including characters with frequency `0` that do not exist in `s`) move to the front of the array (indices `0` to `26 - k - 1`), while the top $k$ most frequent characters move to the end (indices `26 - k` to `25`).

3. **Summing Deletions**:
   - Sum up the frequencies of the least frequent `26 - k` characters using Java Streams: `Arrays.stream(counts, 0, 26 - k).sum()`.
   - The stream range is `[0, 26 - k)` (exclusive of index `26 - k`), which precisely sums all elements that must be removed.

### 🧩 Algorithm

1. Initialize `counts` as an array of 26 zeros.
2. For each character `c` in `s`:
   - `counts[c - 'a']++`
3. Sort `counts` in ascending order.
4. Calculate `minDeletions = sum(counts[0 ... (26 - k - 1)])`.
5. Return `minDeletions`.

**Greedy Choice Property**:
Retaining the top $k$ highest frequencies maximizes the number of characters kept in the string, which directly minimizes the total deletions required.

### ✅ Why This Works

- Minimizing total deletions is mathematically identical to maximizing the number of retained characters.
- Since we are restricted to keeping at most $k$ distinct characters, picking the $k$ characters with the largest count preserves the maximum possible length of the string.
- The sorted array places the $26 - k$ smallest counts at indices `0` through `26 - k - 1`. Summing these values gives the exact count of all characters that must be removed. Unused letters (frequency 0) contribute `0` to the sum, so they do not artificially increase the deletion count.

### ⏱️ Complexity

- **Time Complexity:** $\mathcal{O}(N)$ where $N$ is the length of string `s`.
  - Iterating over the string to build the frequency map takes $\mathcal{O}(N)$ time.
  - Sorting an array of fixed length 26 takes $\mathcal{O}(26 \log 26) = \mathcal{O}(1)$ time.
  - Summing `26 - k` elements takes $\mathcal{O}(26) = \mathcal{O}(1)$ time.
  - Overall Time Complexity: $\mathcal{O}(N)$.

- **Space Complexity:** $\mathcal{O}(1)$ auxiliary space (or $\mathcal{O}(N)$ temporary space for `s.toCharArray()`).
  - The `counts` array uses a fixed size of 26 integers, taking $\mathcal{O}(1)$ extra memory.

### 🧠 DSA Pattern

- **Greedy**: Always pick the top $k$ most frequent characters to keep.
- **Hashing / Frequency Counting**: Using a fixed-size array as a bucket/frequency map.
- **Sorting**: Sorting frequency counts to easily separate the top $k$ frequencies from the rest.

### ⚠️ Common Mistakes

1. **Off-by-one errors with Stream bounds**:
   - `Arrays.stream(counts, 0, 26 - k)` uses an exclusive upper bound, meaning it sums elements from index `0` up to `26 - k - 1`. If one wrote `26 - k + 1`, it would delete one of the top $k$ characters by mistake.
2. **Assuming $k$ cannot exceed 26**:
   - In this implementation, if $k \ge 26$, `26 - k` becomes $\le 0$. The stream range `[0, 0)` simply returns `0`, correctly indicating 0 deletions needed.
3. **Forgetting 0-frequency elements**:
   - Because all 26 alphabet entries are present in `counts`, unused characters have count `0`. Sorting moves these `0`s to the beginning of the array, so they safely sum to `0`.

### 🚀 Optimization Notes

- **Stream Overhead**: Using `Arrays.stream(...).sum()` introduces slight overhead from Java Stream abstractions. Replacing it with a standard `for` loop from index `0` to `26 - k - 1` would be micro-optimized, though given the constraints ($N \le 16$), the current code easily passes well within time limits.
- **String Traversal**: Calling `s.charAt(i)` inside a loop avoids allocating a new `char[]` array via `s.toCharArray()`, reducing garbage collection overhead.
