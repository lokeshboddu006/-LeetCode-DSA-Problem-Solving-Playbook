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

The problem asks for the smallest index $i$ such that the character at index $i$ is equal to its symmetric counterpart from the end of the string, which is at index $n - i - 1$.

Since we want the **smallest** index $i$, the simplest strategy is to scan the string from left to right starting at index `0`. As soon as we find an index `i` where `s.charAt(i) == s.charAt(n - i - 1)`, we can return `i` immediately because we are processing indices in strictly increasing order.

We only need to search up to `n / 2` because any index $i > n / 2$ has its symmetric counterpart $n - i - 1 < n / 2$. If a match existed at $i > n / 2$, the exact same pair of characters would have already been checked and returned at the smaller index $n - i - 1$.

### 🔍 Approach

1. **Calculate Length:** Obtain the length of the string $n = \text{s.length()}$.
2. **Linear Scan:** Loop `i` from `0` up to `n / 2` (inclusive).
   - In each iteration, compare `s.charAt(i)` with `s.charAt(n - i - 1)`.
   - If `s.charAt(i) == s.charAt(n - i - 1)`, return `i` immediately. This guarantees returning the smallest index since `i` increases sequentially.
3. **Fallback:** If the loop finishes without finding any matching characters, return `-1`.

### 🧩 Algorithm

The solution implements a straightforward **Two-Pointer / Linear Search** algorithm with early exit:

- **Loop Invariant:** For all indices $j < i$, $s[j] \neq s[n - j - 1]$.
- **Condition Check:** Evaluate if $s[i] == s[n - i - 1]$.
- **Termination:** 
  - Returns `i` upon the first match found (ensuring minimality of `i`).
  - Returns `-1` if $i > n / 2$ without any matches.

### ✅ Why This Works

- **Correct Index Order:** Scanning $i$ from `0` upwards ensures that the first satisfying index found is guaranteed to be the smallest possible index.
- **Symmetry Bound:** We only check $i \le n / 2$ because for any $i > n / 2$, $n - i - 1 < n / 2$. If $s[i] == s[n - i - 1]$, then $s[n - i - 1] == s[i]$, which would have been detected earlier when the loop variable was equal to $n - i - 1$.
- **Odd-length Strings:** When $n$ is odd, the middle element is at index $i = n / 2$. Here, $n - i - 1 = n / 2 = i$, so $s[i] == s[i]$ is always true. The loop condition `i <= n / 2` ensures this middle element is checked and properly returned if no earlier match was found.

### ⏱️ Complexity

- **Time Complexity:** $\mathcal{O}(n)$ — In the worst case (no matching characters until the middle or at all), the loop executes at most $\lfloor n / 2 \rfloor + 1$ times. Inside the loop, `s.charAt()` takes $\mathcal{O}(1)$ time.
- **Space Complexity:** $\mathcal{O}(1)$ — The algorithm uses a fixed amount of extra memory (just the integer variables `n` and `i`).

### 🧠 DSA Pattern

- **Two Pointers (Implicit)** / **Linear Search**: Comparing symmetric elements from both ends (`i` and `n - i - 1`) while linearly iterating from the left.

### ⚠️ Common Mistakes

1. **Off-by-One in Loop Bound:** Using `i < n / 2` instead of `i <= n / 2`. If `i < n / 2` were used, odd-length strings would fail to check their middle character (where $i = n / 2$).
2. **Incorrect Symmetric Indexing:** Writing `n - i` instead of `n - i - 1`, which leads to `StringIndexOutOfBoundsException` when `i = 0`.
3. **Searching Full Length unnecessarily:** Searching all the way up to `n - 1`. While still correct, searching past `n / 2` performs redundant comparisons of pairs already checked.

### 🚀 Optimization Notes

- This solution is already optimal in terms of time ($\mathcal{O}(n)$) and space ($\mathcal{O}(1)$).
- Memory-wise, it directly queries `s.charAt(i)` without converting the string into a character array (`s.toCharArray()`), avoiding unnecessary memory allocations.
