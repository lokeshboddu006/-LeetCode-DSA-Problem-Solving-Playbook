<h2><a href="https://leetcode.com/problems/match-substring-after-replacement">Match Substring After Replacement</a></h2> <img src='https://img.shields.io/badge/Difficulty-Hard-red' alt='Difficulty: Hard' /><hr><p>You are given two strings <code>s</code> and <code>sub</code>. You are also given a 2D character array <code>mappings</code> where <code>mappings[i] = [old<sub>i</sub>, new<sub>i</sub>]</code> indicates that you may perform the following operation <strong>any</strong> number of times:</p>

<ul>
	<li><strong>Replace</strong> a character <code>old<sub>i</sub></code> of <code>sub</code> with <code>new<sub>i</sub></code>.</li>
</ul>

<p>Each character in <code>sub</code> <strong>cannot</strong> be replaced more than once.</p>

<p>Return <code>true</code><em> if it is possible to make </em><code>sub</code><em> a substring of </em><code>s</code><em> by replacing zero or more characters according to </em><code>mappings</code>. Otherwise, return <code>false</code>.</p>

<p>A <strong>substring</strong> is a contiguous non-empty sequence of characters within a string.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> s = &quot;fool3e7bar&quot;, sub = &quot;leet&quot;, mappings = [[&quot;e&quot;,&quot;3&quot;],[&quot;t&quot;,&quot;7&quot;],[&quot;t&quot;,&quot;8&quot;]]
<strong>Output:</strong> true
<strong>Explanation:</strong> Replace the first &#39;e&#39; in sub with &#39;3&#39; and &#39;t&#39; in sub with &#39;7&#39;.
Now sub = &quot;l3e7&quot; is a substring of s, so we return true.</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> s = &quot;fooleetbar&quot;, sub = &quot;f00l&quot;, mappings = [[&quot;o&quot;,&quot;0&quot;]]
<strong>Output:</strong> false
<strong>Explanation:</strong> The string &quot;f00l&quot; is not a substring of s and no replacements can be made.
Note that we cannot replace &#39;0&#39; with &#39;o&#39;.
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> s = &quot;Fool33tbaR&quot;, sub = &quot;leetd&quot;, mappings = [[&quot;e&quot;,&quot;3&quot;],[&quot;t&quot;,&quot;7&quot;],[&quot;t&quot;,&quot;8&quot;],[&quot;d&quot;,&quot;b&quot;],[&quot;p&quot;,&quot;b&quot;]]
<strong>Output:</strong> true
<strong>Explanation:</strong> Replace the first and second &#39;e&#39; in sub with &#39;3&#39; and &#39;d&#39; in sub with &#39;b&#39;.
Now sub = &quot;l33tb&quot; is a substring of s, so we return true.

</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= sub.length &lt;= s.length &lt;= 5000</code></li>
	<li><code>0 &lt;= mappings.length &lt;= 1000</code></li>
	<li><code>mappings[i].length == 2</code></li>
	<li><code>old<sub>i</sub> != new<sub>i</sub></code></li>
	<li><code>s</code> and <code>sub</code> consist of uppercase and lowercase English letters and digits.</li>
	<li><code>old<sub>i</sub></code> and <code>new<sub>i</sub></code> are either uppercase or lowercase English letters or digits.</li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

To check if `sub` can match a substring of `s` after replacing characters, we need to know whether any given character `old` in `sub` can be legally transformed into a character `new` in `s`.

Instead of performing linear searches over `mappings` repeatedly during string comparison, the solution precomputes a 2D lookup table `canMap` where `canMap[old][new]` is `true` if `old` can be converted to `new` (or if `old == new`). Once this $128 \times 128$ lookup table is built using ASCII character indices, checking whether `sub[j]` can match `s[i + j]` becomes a constant-time $O(1)$ operation.

With fast $O(1)$ lookups, the algorithm checks every possible starting position `i` in `s` to see if all $m$ characters of `sub` can match the corresponding contiguous substring of `s`.

---

### 🔍 Approach

1. **Build the Mapping Matrix**:
   - Create a `128 x 128` boolean array `canMap`.
   - Initialize `canMap[c][c] = true` for all ASCII characters $0 \le c < 128$, because any character matches itself without any replacement.
   - For each pair `[old, new]` in `mappings`, set `canMap[m[0]][m[1]] = true`. Note that this is directional: `sub`'s character `m[0]` can be replaced by `m[1]`, but not vice versa.

2. **Slide and Validate Substring**:
   - Let $n = \text{s.length()}$ and $m = \text{sub.length()}$.
   - Iterate through every valid starting index $i$ in `s` from $0$ up to $n - m$.
   - For each index $i$, match characters position-by-position using an index $j$ from $0$ to $m - 1$.
   - If `canMap[sub.charAt(j)][s.charAt(i + j)]` is `true`, increment $j$.
   - If $j$ reaches $m$, the entire string `sub` successfully matches the substring of `s` starting at index $i$, so return `true`.

3. **Return Default Result**:
   - If no starting index $i$ produces a full match of length $m$, return `false`.

---

### 🧩 Algorithm

1. **Pre-processing / State Table**:
   $$\text{canMap}[u][v] = \begin{cases} \text{true} & \text{if } u = v \text{ or } (u, v) \in \text{mappings} \\ \text{false} & \text{otherwise} \end{cases}$$

2. **Substring Match Search**:
   - Loop $i$ from $0$ to $n - m$:
     - Set $j = 0$.
     - While $j < m$ and $\text{canMap}[\text{sub}[j]][\text{s}[i + j]] = \text{true}$:
       - $j = j + 1$.
     - If $j == m$, return `true`.
   - Return `false`.

---

### ✅ Why This Works

- **Self-matching Correctness**: Initializing `canMap[c][c] = true` handles characters in `sub` that do not need replacement.
- **Directional Mapping**: The problem states we can replace an `old` character in `sub` with a `new` character in `s`. The table sets `canMap[m[0]][m[1]] = true`, correctly allowing only transformations from `sub`'s character to `s`'s character.
- **Exhaustive Window Evaluation**: Checking all starting positions $i \in [0, n - m]$ guarantees that if a valid substring alignment exists anywhere in `s`, the algorithm will find it and return `true` immediately.

---

### ⏱️ Complexity

- **Time Complexity**: 
  - **Mapping Initialization**: $O(128 + |\text{mappings}|) = O(|\text{mappings}|)$ since 128 is a constant.
  - **Matching Phase**: The outer loop runs at most $n - m + 1$ times, and the inner loop runs at most $m$ times. In the worst case, this takes $O((n - m + 1) \cdot m) = O(n \cdot m)$ time.
  - **Total Time Complexity**: $\mathcal{O}(n \cdot m + |\text{mappings}|)$. Given $n, m \le 5000$, $n \cdot m \le 2.5 \times 10^7$, which executes well within typical execution limits.

- **Space Complexity**: $\mathcal{O}(1)$ auxiliary space. The `canMap` matrix has a fixed size of $128 \times 128 = 16,384$ booleans regardless of the input sizes.

---

### 🧠 DSA Pattern

- **Direct Address Table / Matrix Hashing**: Using a 2D boolean array indexed by ASCII values for $O(1)$ mapping lookups.
- **Brute-Force / Sliding Match**: Testing all potential substring starting positions $i$ from $0$ to $n - m$.

---

### ⚠️ Common Mistakes

1. **Symmetric Mapping Fallacy**: Assuming mappings are bidirectional (i.e., setting `canMap[m[1]][m[0]] = true`). The problem only permits replacing `old` in `sub` with `new` in `s`, not the reverse.
2. **Transitive Mapping Fallacy**: Assuming chained replacements are allowed (e.g., $a \to b$ and $b \to c$ implying $a \to c$). The code correctly treats each rule in `mappings` as a direct single-step transformation because each character in `sub` can only be replaced at most once.
3. **Index Out of Bounds**: Forgetting that `i` only needs to go up to $n - m$. Checking past $n - m$ would lead to `StringIndexOutOfBoundsException` when accessing `s.charAt(i + j)`.

---

### 🚀 Optimization Notes

- **Fixed ASCII Array vs Hash Table**: Using `boolean[128][128]` avoids `HashMap` boxing overhead and object allocation, making the lookup instantaneous ($O(1)$ fast array access).
- **Early Termination**: The inner loop breaks immediately upon the first mismatch at `s.charAt(i + j)`, avoiding unnecessary comparisons for invalid windows.
- **Direct Return**: The outer loop returns `true` as soon as a valid match is found without evaluating remaining indices.
