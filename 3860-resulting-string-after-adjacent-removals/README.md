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

The solution models the removal of adjacent, alphabetically consecutive characters using a **Stack**. 

When scanning characters left-to-right, if the current character is circularly adjacent in the alphabet to the top character of the stack, the two characters cancel each other out (forming a valid adjacent pair) and the top element is popped. Otherwise, the current character is pushed onto the stack to potentially match with future characters. 

To make neighbor checks instant, the solution precomputes a static lookup table `NEAR` where every character maps to a string of its two circular neighbors (e.g., `'a'` maps to `"zb"`).

### 🔍 Approach

1. **Static Table Precomputation (`NEAR`)**:
   - An array `NEAR` of size 128 is initialized once globally.
   - For every character from `'a'` to `'z'`, `NEAR['a' + i]` is populated with a two-character string containing:
     - The previous character in the circular alphabet: `'a' + (i + 25) % 26` (e.g., for `'a'`, it is `'z'`).
     - The next character in the circular alphabet: `'a' + (i + 1) % 26` (e.g., for `'a'`, it is `'b'`).

2. **Stack Simulation using `StringBuilder`**:
   - A `StringBuilder` named `stack` is instantiated with a dummy space character (`" "`). This acts as a sentinel element to avoid index-out-of-bound errors when checking the top of an empty stack.
   - The code iterates character by character over `s.toCharArray()`.

3. **Matching and Reduction Condition**:
   - For each character `ch`, the top of the stack is inspected via `stack.charAt(stack.length() - 1)`.
   - `NEAR[ch].indexOf(...) >= 0` checks if the top character is present in `ch`'s precomputed neighbor string.
   - **If it matches**: The pair is adjacent and deleted by truncating the `StringBuilder` (`stack.setLength(stack.length() - 1)`).
   - **If it does not match**: The character `ch` is appended to `stack`.

4. **Result Extraction**:
   - Returns `stack.substring(1)`, which strips the sentinel space character and yields the final string.

### 🧩 Algorithm

1. **Precomputation (Static Block)**:
   - For $i \in [0, 25]$:
     - $prev = (i + 25) \bmod 26$
     - $next = (i + 1) \bmod 26$
     - $NEAR['a' + i] = prev \text{ concatenated with } next$

2. **Stack Reduction**:
   - Initialize $stack = [\text{' '}]$
   - For each character $ch$ in string $s$:
     - $top = stack.last()$
     - If $top \in NEAR[ch]$:
       - Pop $top$ from $stack$
     - Else:
       - Push $ch$ onto $stack$
   - Return $stack[1 \dots end]$

### ✅ Why This Works

- **Leftmost Pair Removal Invariant**: The problem asks to repeatedly remove the leftmost pair of adjacent consecutive characters. By processing characters from left to right and immediately canceling matching adjacent characters using a stack, any newly exposed adjacent pairs (caused by shifting remaining characters together) are instantly checked against the current top of the stack.
- **Circular Alphabet Handling**: Using modulo arithmetic `(i + 25) % 26` and `(i + 1) % 26`, boundary cases such as `'a'` and `'z'` being consecutive are seamlessly handled.
- **Sentinel Character Safety**: Initializing the stack with `' '` ensures that when the stack has no valid letters, `stack.charAt(stack.length() - 1)` returns `' '`, which will never match any lowercase letter in `NEAR[ch]`, avoiding explicit empty-stack guards.

### ⏱️ Complexity

- **Time Complexity**: $\mathcal{O}(N)$, where $N$ is the length of string `s`.
  - Static lookup precomputation takes $\mathcal{O}(1)$ time (26 iterations).
  - Iterating over `s` takes $N$ steps.
  - Inside the loop, `stack.charAt`, string `indexOf` (on a string of length 2), and `setLength`/`append` run in $\mathcal{O}(1)$ time.
- **Space Complexity**: $\mathcal{O}(N)$ for the `StringBuilder` stack storing the reduced string, plus $\mathcal{O}(1)$ auxiliary space for the static `NEAR` lookup table of size 128.

### 🧠 DSA Pattern

- **Stack / Monotonic Stack Simulation**: Using a stack (via `StringBuilder`) to perform incremental pair removals on dynamic text.

### ⚠️ Common Mistakes

1. **String Allocation in Loop**: Using `indexOf` on `NEAR[ch]` works efficiently because `NEAR[ch]` has length 2, but converting `stack.charAt(...)` to string/char checking directly could avoid mild string lookup overhead.
2. **Sentinel Character Leakage**: Forgetting to use `.substring(1)` at the end would accidentally include the initial dummy space character in the return result.
3. **Array Bounds / Non-ASCII Characters**: The `NEAR` array size is fixed to `128`. If non-ASCII characters were present, it would throw an `ArrayIndexOutOfBoundsException` (though constraints limit inputs to lowercase English letters).

### 🚀 Optimization Notes

- **Already Optimal**: The time complexity $\mathcal{O}(N)$ and space complexity $\mathcal{O}(N)$ are optimal for this problem.
- **Minor Micro-optimization**: `NEAR[ch].indexOf(...)` creates a short lookup string search. Replacing `NEAR` with a `boolean[26][26]` matrix or a direct character distance check like `Math.abs(c1 - c2) == 1 || Math.abs(c1 - c2) == 25` would avoid string operations entirely, though the current static setup is already fast enough.
