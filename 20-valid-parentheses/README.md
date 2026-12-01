<h2><a href="https://leetcode.com/problems/valid-parentheses">Valid Parentheses</a></h2> <img src='https://img.shields.io/badge/Difficulty-Easy-brightgreen' alt='Difficulty: Easy' /><hr><p>Given a string <code>s</code> containing just the characters <code>&#39;(&#39;</code>, <code>&#39;)&#39;</code>, <code>&#39;{&#39;</code>, <code>&#39;}&#39;</code>, <code>&#39;[&#39;</code> and <code>&#39;]&#39;</code>, determine if the input string is valid.</p>

<p>An input string is valid if:</p>

<ol>
	<li>Open brackets must be closed by the same type of brackets.</li>
	<li>Open brackets must be closed in the correct order.</li>
	<li>Every close bracket has a corresponding open bracket of the same type.</li>
</ol>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = &quot;()&quot;</span></p>

<p><strong>Output:</strong> <span class="example-io">true</span></p>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = &quot;()[]{}&quot;</span></p>

<p><strong>Output:</strong> <span class="example-io">true</span></p>
</div>

<p><strong class="example">Example 3:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = &quot;(]&quot;</span></p>

<p><strong>Output:</strong> <span class="example-io">false</span></p>
</div>

<p><strong class="example">Example 4:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = &quot;([])&quot;</span></p>

<p><strong>Output:</strong> <span class="example-io">true</span></p>
</div>

<p><strong class="example">Example 5:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = &quot;([)]&quot;</span></p>

<p><strong>Output:</strong> <span class="example-io">false</span></p>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= s.length &lt;= 10<sup>4</sup></code></li>
	<li><code>s</code> consists of parentheses only <code>&#39;()[]{}&#39;</code>.</li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

The core insight behind this implementation is to use a **Stack** (Last-In, First-Out structure) to validate nested structures. 

Instead of pushing the open bracket (e.g., `'('`) onto the stack and looking up its corresponding closing bracket when a close bracket is encountered, this implementation uses a clever trick: **it pushes the expected closing bracket directly onto the stack**. 

When a closing bracket appears in the input string, it simply pops from the stack and checks if the popped character matches the current character. If it matches, the nesting rule is preserved; if it does not match (or if the stack is empty), the string is invalid.

### 🔍 Approach

1. **Initialize Stack**: Create a `Stack<Character> st` to store expected closing brackets.
2. **Iterate Characters**: Convert the string `s` to a character array using `s.toCharArray()` and iterate through each character `c`:
   - If `c == '('`, push `')'` onto `st`.
   - Else if `c == '{'`, push `'}'` onto `st`.
   - Else if `c == '['`, push `']'` onto `st`.
   - Otherwise, `c` is a closing bracket (`')'`, `'}'`, or `']'`):
     - Check if `st.isEmpty()` is `true` (meaning there's a closing bracket with no matching open bracket) OR if `st.pop() != c` (meaning the top bracket does not match the expected type). If either condition holds, immediately return `false`.
3. **Final Check**: After processing all characters, return `st.isEmpty()`. If the stack is empty, all opened brackets were properly closed in order. If the stack is not empty (e.g., input was `"("`), return `false`.

### 🧩 Algorithm

- **Data Structure**: `java.util.Stack<Character>`
- **Invariant**: At any point during traversal, the top of the stack holds the exact closing character needed to close the most recently opened, unclosed bracket.

```
For each character c in s:
  If c is opening bracket:
    st.push(matching_closing_bracket(c))
  Else (c is closing bracket):
    If st is empty OR st.pop() != c:
      Return false

Return st.isEmpty()
```

### ✅ Why This Works

- **LIFO Matching**: Parentheses must be closed in reverse order of opening (the innermost bracket closes first). A Stack naturally enforces this LIFO order.
- **Direct Matching**: By pushing expected closing brackets onto the stack rather than opening brackets, the validation check simplifies to a single equality comparison (`st.pop() != c`), avoiding nested branching or map lookups during the closing phase.
- **Unclosed Brackets**: Checking `st.isEmpty()` at the end ensures that inputs with trailing unmatched opening brackets (like `"({["`) correctly evaluate to `false`.

### ⏱️ Complexity

- **Time Complexity**: $\mathcal{O}(n)$, where $n$ is the length of string `s`. 
  - `s.toCharArray()` takes $\mathcal{O}(n)$ time to copy characters.
  - The loop runs $n$ times. Each push and pop operation on the stack runs in $\mathcal{O}(1)$ time.
- **Space Complexity**: $\mathcal{O}(n)$
  - In the worst case (e.g., string `"((((((..."`), the stack holds up to $n$ characters.
  - `s.toCharArray()` allocates a character array of size $n$.

### 🧠 DSA Pattern

- **Stack** (Monotonic structure matching for LIFO constraints)

### ⚠️ Common Mistakes

- **Short-circuit Evaluation Order**: In `st.isEmpty() || st.pop() != c`, the empty check `st.isEmpty()` **must** come before `st.pop()`. If `st.pop()` were called first on an empty stack, Java would throw an `EmptyStackException`.
- **Forgetting Final Stack Check**: Returning `true` at the end of the loop instead of `st.isEmpty()` would cause incorrect `true` results for unclosed strings like `"("` or `"({[]"`.

### 🚀 Optimization Notes

- **`java.util.Stack` Overhead**: `java.util.Stack` is a legacy Java class that extends `Vector` and includes thread synchronization overhead on every operation. Using `ArrayDeque<Character>` or a custom array-based stack (`char[]`) avoids synchronization locks and object overhead.
- **Avoiding Array Allocation**: Using `s.charAt(i)` in a standard `for` loop avoids creating a full duplicate copy of the string via `s.toCharArray()`.
- **Early Exit Parity Check**: An odd-length string can never have valid matching pairs. Adding `if (s.length() % 2 != 0) return false;` at the start provides an instant $\mathcal{O}(1)$ rejection for odd-length strings.
