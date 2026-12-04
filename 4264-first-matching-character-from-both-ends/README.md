<h2><a href="https://leetcode.com/problems/first-matching-character-from-both-ends">First Matching Character From Both Ends</a></h2> <img src='https://img.shields.io/badge/Difficulty-Easy-brightgreen' alt='Difficulty: Easy' /><hr><p>You are given a string <code>s</code> of length <code>n</code> consisting of lowercase English letters.</p>

<p>Return the smallest index <code>i</code> such that <code>s[i] == s[n - i - 1]</code>.</p>

<p>If no such index exists, return -1.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = &quot;abcacbd&quot;</span></p>

<p><strong>Output:</strong> <span class="example-io">1</span></p>

<p><strong>Explanation:</strong></p>

<p>At index <code>i = 1</code>, <code>s[1]</code> and <code>s[5]</code> are both <code>&#39;b&#39;</code>.</p>

<p>No smaller index satisfies the condition, so the answer is 1.</p>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = &quot;abc&quot;</span></p>

<p><strong>Output:</strong> <span class="example-io">1</span></p>

<p><strong>Explanation:</strong></p>

<p>​​​​​​​At index <code>i = 1</code>, the two compared positions coincide, so both characters are <code>&#39;b&#39;</code>.</p>

<p>No smaller index satisfies the condition, so the answer is 1.</p>
</div>

<p><strong class="example">Example 3:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = &quot;abcdab&quot;</span></p>

<p><strong>Output:</strong> <span class="example-io">-1</span></p>

<p><strong>Explanation:</strong></p>

<p>​​​​​​​For every index <code>i</code>, the characters at positions <code>i</code> and <code>n - i - 1</code> are different.</p>

<p>Therefore, no valid index exists, so the answer is -1.</p>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= n == s.length &lt;= 100</code></li>
	<li><code>s</code> consists of lowercase English letters.</li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

The problem asks for the smallest index $i$ such that the character at index $i$ is equal to its symmetric counterpart from the end of the string, which is at index $n - 1 - i$.

Since we need the **smallest** index $i$, iterating sequentially from $i = 0$ onwards ensures that the first matching pair we encounter corresponds to the smallest valid index $i$. Furthermore, we only need to iterate up to the middle of the string, because any index beyond $(n - 1) / 2$ would just be checking symmetric pairs that have either already been checked or mirror an earlier position where $i > n - 1 - i$.

### 🔍 Approach

1. **Calculate Length**: Store the length of string `s` in integer `n`.
2. **Linear Scan up to Midpoint**: 
   - Iterate with an index `i` from `0` up to `(n - 1) / 2` inclusive.
   - Using `(n - 1) / 2` as the upper bound ensures that for both even and odd length strings, we check all unique front-to-back index pairs where `i <= n - 1 - i`.
3. **Symmetric Comparison**:
   - In each iteration, compare `s.charAt(i)` with `s.charAt(n - 1 - i)`.
   - If they are equal, return `i` immediately. Because the loop increments `i` sequentially starting from `0`, the first match found is guaranteed to be the smallest valid index.
4. **Fallback Return**:
   - If the loop completes without finding any matching pair, return `-1`.

### 🧩 Algorithm

1. Set `n = s.length()`.
2. Loop `i` from `0` to `(n - 1) / 2`:
   - Invariant: No index $j < i$ satisfies `s[j] == s[n - 1 - j]`.
   - Condition: If `s.charAt(i) == s.charAt(n - 1 - i)`, return `i`.
3. Return `-1`.

### ✅ Why This Works

- **Correctness of Early Return**: Because `i` starts at `0` and increments by `1`, returning `i` on the first equality match guarantees that we return the minimum possible index satisfying `s[i] == s[n - 1 - i]`.
- **Correctness of Loop Bound**: 
  - For odd $n$, the center element at $i = (n - 1) / 2$ is compared against itself ($n - 1 - i = i$), which is always true and checked last if no earlier match exists.
  - For even $n$, `(n - 1) / 2` stops at the element just before the middle boundary, ensuring every index pair $(i, n - 1 - i)$ where $i < n - 1 - i$ is checked exactly once.
  - Any index $i > (n - 1) / 2$ would mean $i > n - 1 - i$, so if a match existed at such an index, its counterpart $n - 1 - i$ (which is smaller) would have already been detected and returned.

### ⏱️ Complexity

- **Time Complexity**: $\mathcal{O}(n)$
  - In the worst case (no matching character or match at the middle), the loop runs at most $\lfloor n / 2 \rfloor + 1$ times. Inside the loop, `s.charAt(...)` takes $\mathcal{O}(1)$ time. Thus, the total time complexity is $\mathcal{O}(n)$.
- **Space Complexity**: $\mathcal{O}(1)$
  - The solution uses a fixed number of integer variables (`n` and `i`) and operates directly on the input string, using $\mathcal{O}(1)$ auxiliary memory.

### 🧠 DSA Pattern

- **Two Pointers / Linear Scan**: The logic effectively uses implicit two pointers—one at `i` moving from left to right, and its counterpart `n - 1 - i` moving from right to left.

### ⚠️ Common Mistakes

1. **Off-by-one in loop condition**: Using `i < n / 2` instead of `i <= (n - 1) / 2` could skip the middle character for odd-length strings where the center index $i$ equals $n - 1 - i$ (and thus trivially matches itself). The submitted code correctly handles odd lengths using `(n - 1) / 2` with `<=`.
2. **Scanning past the midpoint**: Iterating up to `n - 1` is redundant because checking $i > (n - 1) / 2$ duplicates comparisons already checked at $n - 1 - i$. The submitted code correctly avoids this unnecessary work.

### 🚀 Optimization Notes

- **Optimal Implementation**: This solution is already optimal in terms of both time ($\mathcal{O}(n)$) and space ($\mathcal{O}(1)$).
- **String Indexing**: Direct calls to `s.charAt(i)` avoid creating extra data structures like character arrays, keeping space complexity strictly $\mathcal{O}(1)$.
