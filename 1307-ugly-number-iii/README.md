<h2><a href="https://leetcode.com/problems/ugly-number-iii">Ugly Number III</a></h2> <img src='https://img.shields.io/badge/Difficulty-Medium-orange' alt='Difficulty: Medium' /><hr><p>An <strong>ugly number</strong> is a positive integer that is divisible by <code>a</code>, <code>b</code>, or <code>c</code>.</p>

<p>Given four integers <code>n</code>, <code>a</code>, <code>b</code>, and <code>c</code>, return the <code>n<sup>th</sup></code> <strong>ugly number</strong>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> n = 3, a = 2, b = 3, c = 5
<strong>Output:</strong> 4
<strong>Explanation:</strong> The ugly numbers are 2, 3, 4, 5, 6, 8, 9, 10... The 3<sup>rd</sup> is 4.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> n = 4, a = 2, b = 3, c = 4
<strong>Output:</strong> 6
<strong>Explanation:</strong> The ugly numbers are 2, 3, 4, 6, 8, 9, 10, 12... The 4<sup>th</sup> is 6.
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> n = 5, a = 2, b = 11, c = 13
<strong>Output:</strong> 10
<strong>Explanation:</strong> The ugly numbers are 2, 4, 6, 8, 10, 11, 12, 13... The 5<sup>th</sup> is 10.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= n, a, b, c &lt;= 10<sup>9</sup></code></li>
	<li><code>1 &lt;= a * b * c &lt;= 10<sup>18</sup></code></li>
	<li>It is guaranteed that the result will be in range <code>[1, 2 * 10<sup>9</sup>]</code>.</li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

The problem asks for the $n$-th positive integer divisible by $a$, $b$, or $c$.

Instead of generating ugly numbers one by one (which would be too slow for $n \le 10^9$), this solution uses a binary search on the answer range $[1, 2 \times 10^9]$.

For any candidate number $m$, we can efficiently calculate how many ugly numbers exist in the range $[1, m]$ using the **Inclusion-Exclusion Principle**. Because the total count of ugly numbers up to $m$ increases as $m$ increases, we can use binary search to find the smallest integer $m$ that has at least $n$ ugly numbers less than or equal to it.

---

### 🔍 Approach

1. **Precomputing LCMs**:
   - The solution calculates the Least Common Multiple (LCM) for all pairs and the triplet:
     - `ab = lcm(a, b)`
     - `bc = lcm(b, c)`
     - `ac = lcm(a, c)`
     - `abc = lcm(ab, c)`
   - To compute $\text{lcm}(x, y) = \frac{x \times y}{\text{gcd}(x, y)}$, the helper method `lcm` uses Java's `BigInteger.gcd()` to compute the greatest common divisor. To prevent arithmetic overflow, it divides $x$ by the GCD before multiplying by $y$: `(x / gcd) * y`.

2. **Binary Search Initialization**:
   - `l = 1`: The smallest possible ugly number.
   - `r = 2_000_000_000L`: The maximum possible value for the answer as specified in the problem guarantees.

3. **Binary Search Loop (`while (l < r)`)**:
   - Calculates the midpoint `m` using the unsigned right shift: `(l + r) >>> 1`.
   - Calculates the count of numbers $\le m$ divisible by $a$, $b$, or $c$:
     $$\text{count} = \lfloor \frac{m}{a} \rfloor + \lfloor \frac{m}{b} \rfloor + \lfloor \frac{m}{c} \rfloor - \lfloor \frac{m}{ab} \rfloor - \lfloor \frac{m}{bc} \rfloor - \lfloor \frac{m}{ac} \rfloor + \lfloor \frac{m}{abc} \rfloor$$
   - If `count < n`: $m$ is too small, so move search space to the right: `l = m + 1`.
   - Else (`count >= n`): $m$ might be the answer or larger than needed, so contract the upper bound: `r = m`.

4. **Return Result**:
   - When `l == r`, the search terminates, and `(int) l` is returned.

---

### 🧩 Algorithm

1. **Set Multiples**: Compute pairwise LCMs `ab`, `bc`, `ac` and overall LCM `abc`.
2. **Binary Search Range**: $[l, r] = [1, 2 \times 10^9]$.
3. **Monotonic Decision Function**:
   $$f(m) = \lfloor \frac{m}{a} \rfloor + \lfloor \frac{m}{b} \rfloor + \lfloor \frac{m}{c} \rfloor - \lfloor \frac{m}{\text{lcm}(a,b)} \rfloor - \lfloor \frac{m}{\text{lcm}(b,c)} \rfloor - \lfloor \frac{m}{\text{lcm}(a,c)} \rfloor + \lfloor \frac{m}{\text{lcm}(a,b,c)} \rfloor$$
4. **Binary Search Decision**:
   - Find minimum $m$ such that $f(m) \ge n$.

---

### ✅ Why This Works

- **Inclusion-Exclusion Principle**: Simply adding $\frac{m}{a} + \frac{m}{b} + \frac{m}{c}$ double-counts numbers divisible by two of the values (e.g., divisible by both $a$ and $b$, which are multiples of $\text{lcm}(a, b)$). Subtracting the pairwise LCM counts corrects this double-counting, but subtracts numbers divisible by all three ($a, b, c$) one too many times. Adding back $\frac{m}{\text{lcm}(a,b,c)}$ yields the exact count of unique multiples.
- **Binary Search Monotonicity**: The function $f(m)$ is monotonically non-decreasing. The smallest integer $m$ where $f(m) = n$ must itself be divisible by $a$, $b$, or $c$, ensuring that `l` lands on an actual ugly number.

---

### ⏱️ Complexity

- **Time Complexity**: 
  - $\mathcal{O}(\log(\text{MAX\_VAL}) \cdot \log(\min(x, y)))$
  - Binary search runs in $\mathcal{O}(\log(2 \times 10^9)) \approx 31$ iterations.
  - Inside each iteration, the decision function performs basic arithmetic operations in $\mathcal{O}(1)$ time.
  - The precomputation of LCMs using Euclidean GCD takes $\mathcal{O}(\log(\min(x, y)))$ time.
  - Overall time complexity is effectively $\mathcal{O}(\log(\text{MAX\_VAL})) \approx \mathcal{O}(1)$ practical steps.

- **Space Complexity**: 
  - $\mathcal{O}(1)$ auxiliary space. A few temporary `BigInteger` objects are created during the initial LCM computations, but no extra memory scales with input size.

---

### 🧠 DSA Pattern

- **Binary Search on Answer Range**: Searching over the numeric domain $[1, 2 \times 10^9]$ rather than searching over an explicit array.
- **Math / Inclusion-Exclusion Principle**: Used to compute set unions $|A \cup B \cup C|$.
- **Number Theory (GCD / LCM)**: Used to compute the least common multiples safely.

---

### ⚠️ Common Mistakes

1. **Integer Overflow during LCM Calculation**: 
   - Multiplying $x \times y$ before dividing by GCD can cause a standard 64-bit `long` to overflow if $a, b, c$ are up to $10^9$. 
   - The code correctly avoids this by dividing first: `(x / gcd) * y`.
2. **Infinite Loop in Binary Search**:
   - Using `l = m` instead of `l = m + 1` when `count < n` combined with standard integer division midpoint computation `(l + r) / 2` could cause infinite loops. The code uses `l = m + 1` and `r = m` with condition `l < r`, which cleanly terminates.
3. **Using Signed Bit Shift**:
   - Using `(l + r) / 2` can overflow if `l + r` exceeds `Long.MAX_VALUE`. Here `(l + r) >>> 1` is safe.

---

### 🚀 Optimization Notes

- **Avoiding BigInteger Overhead**: The `lcm` helper creates `BigInteger` instances (`BigInteger.valueOf(...)`) four times during initialization. Replacing `BigInteger.gcd()` with a custom primitive `long gcd(long a, long b)` using the Euclidean algorithm would eliminate heap allocation entirely.
- **Optimal Range**: The code hardcodes `r = 2_000_000_000L` based on problem constraints, which is correct and tight enough for binary search.
