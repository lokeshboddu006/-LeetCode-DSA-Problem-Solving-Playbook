<h2><a href="https://leetcode.com/problems/resulting-string-after-adjacent-removals">Resulting String After Adjacent Removals</a></h2> <img src='https://img.shields.io/badge/Difficulty-Medium-orange' alt='Difficulty: Medium' /><hr><p>You are given a string <code>s</code> consisting of lowercase English letters.</p>

<p>You <strong>must</strong> repeatedly perform the following operation while the string <code>s</code> has <strong>at least</strong> two <strong>consecutive </strong>characters:</p>

<ul>
	<li>Remove the <strong>leftmost</strong> pair of <strong>adjacent</strong> characters in the string that are <strong>consecutive</strong> in the alphabet, in either order (e.g., <code>&#39;a&#39;</code> and <code>&#39;b&#39;</code>, or <code>&#39;b&#39;</code> and <code>&#39;a&#39;</code>).</li>
	<li>Shift the remaining characters to the left to fill the gap.</li>
</ul>

<p>Return the resulting string after no more operations can be performed.</p>

<p><strong>Note:</strong> Consider the alphabet as circular, thus <code>&#39;a&#39;</code> and <code>&#39;z&#39;</code> are consecutive.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = &quot;abc&quot;</span></p>

<p><strong>Output:</strong> <span class="example-io">&quot;c&quot;</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li>Remove <code>&quot;ab&quot;</code> from the string, leaving <code>&quot;c&quot;</code> as the remaining string.</li>
	<li>No further operations are possible. Thus, the resulting string after all possible removals is <code>&quot;c&quot;</code>.</li>
</ul>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = &quot;adcb&quot;</span></p>

<p><strong>Output:</strong> <span class="example-io">&quot;&quot;</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li>Remove <code>&quot;dc&quot;</code> from the string, leaving <code>&quot;ab&quot;</code> as the remaining string.</li>
	<li>Remove <code>&quot;ab&quot;</code> from the string, leaving <code>&quot;&quot;</code> as the remaining string.</li>
	<li>No further operations are possible. Thus, the resulting string after all possible removals is <code>&quot;&quot;</code>.</li>
</ul>
</div>

<p><strong class="example">Example 3:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = &quot;zadb&quot;</span></p>

<p><strong>Output:</strong> <span class="example-io">&quot;db&quot;</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li>Remove <code>&quot;za&quot;</code> from the string, leaving <code>&quot;db&quot;</code> as the remaining string.</li>
	<li>No further operations are possible. Thus, the resulting string after all possible removals is <code>&quot;db&quot;</code>.</li>
</ul>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= s.length &lt;= 10<sup>5</sup></code></li>
	<li><code>s</code> consists only of lowercase English letters.</li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

The problem requires removing adjacent characters if they are consecutive in a circular alphabet (e.g., `'a'` and `'b'`, or `'a'` and `'z'`). 

When a pair of adjacent characters is removed, the characters to their left and right become adjacent. This "invalidation and collapse" behavior naturally aligns with a **Stack** data structure. As we scan the string from left to right, we compare the current character with the character right before it (the top of the stack). 

If they are circularly adjacent, we discard both characters (pop from the stack and skip appending the current character). If they are not adjacent, we push the current character onto the stack to be compared with future characters.

### 🔍 Approach

1. **Stack Initialization**:
   - `StringBuilder sb = new StringBuilder();`
   - The `StringBuilder` serves as a dynamic stack where `sb.charAt(sb.length() - 1)` represents the top element.

2. **Iterating Through the String**:
   - Loop through each character `c` of string `s` using index `i`.
   - Store the current size of `sb` in variable `d`.

3. **Checking for Circular Adjacency**:
   - If `d > 0`, retrieve the top of the stack (`sb.charAt(d - 1)`) and calculate the absolute difference between ASCII values:
     $$\text{diff} = |c - \text{sb.charAt}(d - 1)|$$
   - A `diff` of `1` means the characters are consecutive in standard alphabetical order (e.g., `'a'` and `'b'`).
   - A `diff` of `25` means the characters are consecutive at the circular boundary (e.g., `'a'` with ASCII 97 and `'z'` with ASCII 122, yielding $|97 - 122| = 25$).

4. **Pop or Push Operation**:
   - **If `diff == 1` or `diff == 25`**: Remove the top character from `sb` using `sb.deleteCharAt(d - 1)` and execute `continue` to skip adding the current character `c`. This effectively eliminates the adjacent pair.
   - **Otherwise**: Append `c` to `sb` using `sb.append(c)`.

5. **Return Result**:
   - Convert `sb` to a string using `sb.toString()` and return it.

### 🧩 Algorithm

1. **Initialize** `sb` to an empty `StringBuilder`.
2. **For each** index $i$ from $0$ to $N - 1$ in string $s$:
   - Let $c = s[i]$.
   - Let $d = \text{length of } sb$.
   - **If** $d > 0$:
     - Let $\text{diff} = |c - sb[d - 1]|$.
     - **If** $\text{diff} == 1$ or $\text{diff} == 25$:
       - Remove $sb[d - 1]$.
       - Proceed to the next character (do not add $c$).
   - Append $c$ to $sb$.
3. **Return** $sb$ as a String.

### ✅ Why This Works

Processing the string from left to right while using a stack guarantees that we always eliminate the leftmost adjacent valid pair first:
- By comparing incoming character `c` with the top of the stack `sb.charAt(d - 1)`, we test adjacency between the current leftmost available adjacent pair.
- If a match is found, deleting the top character from `sb` instantly exposes the character that came before it. If the next character in $s$ is adjacent to this newly exposed top element, it will be caught in the subsequent iteration.
- The `diff == 1 || diff == 25` check correctly captures both standard linear consecutive letters (`|'a' - 'b'| = 1`) and wrap-around circular consecutive letters (`|'a' - 'z'| = 25`).

### ⏱️ Complexity

- **Time Complexity**: $\mathcal{O}(N)$, where $N$ is the length of the string `s`. Each character is appended to `sb` at most once and removed from `sb` at most once. Operations like `append()` and `deleteCharAt()` at the last index of a `StringBuilder` run in $\mathcal{O}(1)$ amortized time.
- **Space Complexity**: $\mathcal{O}(N)$ auxiliary space to store the characters inside the `StringBuilder`.

### 🧠 DSA Pattern

- **Stack** (implemented using `StringBuilder`)

### ⚠️ Common Mistakes

1. **Forgetting Circular Alphabet Rule**: Checking only `diff == 1` while missing `diff == 25` would fail to handle `'a'` and `'z'` adjacent pairs.
2. **Popping without Skipping**: Forgetting the `continue` statement after `sb.deleteCharAt(d - 1)` would delete the stack top but still append character `c`, destroying only one character instead of the pair.
3. **Index Out of Bounds**: Not checking if `d > 0` before querying `sb.charAt(d - 1)` would throw an exception on an empty stack.

### 🚀 Optimization Notes

- The solution is already optimal in terms of asymptotic time ($\mathcal{O}(N)$) and space ($\mathcal{O}(N)$).
- Using `StringBuilder` as a stack avoids the object allocation overhead of `java.util.Stack<Character>` or `ArrayDeque<Character>` (which auto-boxes `char` to `Character`).
- Deleting the last character in `StringBuilder` via `sb.deleteCharAt(sb.length() - 1)` is an $\mathcal{O}(1)$ operation, making this implementation fast and memory-efficient.
