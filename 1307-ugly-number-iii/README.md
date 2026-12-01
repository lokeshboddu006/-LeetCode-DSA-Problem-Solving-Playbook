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

An integer is an "ugly number" in this context if it is divisible by $a$, $b$, or $c$. 

Instead of generating ugly numbers sequentially (which would be too slow given $n \le 10^9$), the code turns the problem around: for any value $X$, we can count exactly how many ugly numbers exist in the range $[1, X]$ using the **Inclusion-Exclusion Principle**. 

Because the count of ugly numbers monotonically increases as $X$ increases, we can use **Binary Search on the answer space** to find the smallest integer $X$ that has at least $n$ ugly numbers $\le X$. That smallest valid integer $X$ is guaranteed to be the $n^{\text{th}}$ ugly number.

### 🔍 Approach

1. **LCM Precomputation**:
   - The code calculates pairwise Least Common Multiples (LCMs): `ab`, `bc`, `ac`, and the 3-way LCM `abc`.
   - It uses a custom Euclidean GCD algorithm (`gcd`) to compute LCM via `(x / gcd(x, y)) * y` to prevent overflow during multiplication.

2. **Define Binary Search Boundaries**:
   - `left` is set to `minVal = Math.min(a, Math.min(b, c))` (the smallest possible ugly number).
   - `right` is set to `Math.min(2_000_000_000L, (long) n * minVal)`, which sets a safe upper bound based on constraints ($2 \times 10^9$) and the worst-case position of the $n^{\text{th}}$ multiple.

3. **Binary Search with Inclusion-Exclusion**:
   - Computes `mid = left + ((right - left) >>> 1)`.
   - Counts total numbers $\le mid$ divisible by $a$, $b$, or $c$ using the formula:
     $$\text{count} = \left\lfloor\frac{\text{mid}}{a}\right\rfloor + \left\lfloor\frac{\text{mid}}{b}\right\rfloor + \left\lfloor\frac{\text{mid}}{c}\right\rfloor - \left\lfloor\frac{\text{mid}}{ab}\right\rfloor - \left\lfloor\frac{\text{mid}}{bc}\right\rfloor - \left\lfloor\frac{\text{mid}}{ac}\right\rfloor + \left\lfloor\frac{\text{mid}}{abc}\right\rfloor$$
   - If `count < n`, `mid` is too small, so `left = mid + 1`.
   - If `count >= n`, `mid` could be the answer or larger than necessary, so `right = mid`.

4. **Result**:
   - When `left == right`, `left` holds the smallest value where the count reaches at least $n$. Cast to `int` and return.

### 🧩 Algorithm

1. **Helper Functions**:
   - `gcd(x, y)`: Standard Euclidean algorithm using `%`.
   - `lcm(x, y)`: Computed as `(x / gcd(x, y)) * y`.

2. **Inclusion-Exclusion Formula**:
   $$\text{count}(X) = \left\lfloor\frac{X}{a}\right\rfloor + \left\lfloor\frac{X}{b}\right\rfloor + \left\lfloor\frac{X}{c}\right\rfloor - \left\lfloor\frac{X}{\text{lcm}(a,b)}\right\rfloor - \left\lfloor\frac{X}{\text{lcm}(b,c)}\right\rfloor - \left\lfloor\frac{X}{\text{lcm}(a,c)}\right\rfloor + \left\lfloor\frac{X}{\text{lcm}(a,b,c)}\right\rfloor$$

3. **Binary Search Lower Bound Invariant**:
   - Range: $[left, right]$
   - Transition:
     - `count < n` $\implies$ answer is in $[mid + 1, right]$
     - `count >= n` $\implies$ answer is in $[left, mid]$

### ✅ Why This Works

- **Monotonicity**: The function `count(X)` counting ugly numbers $\le X$ is monotonically non-decreasing. Binary Search is guaranteed to converge.
- **Inclusion-Exclusion Correctness**: Simple addition $\lfloor X/a \rfloor + \lfloor X/b \rfloor + \lfloor X/c \rfloor$ double-counts numbers divisible by two divisors and triple-counts numbers divisible by all three. Subtracting pairwise LCMs and adding back the 3-way LCM yields the exact count of unique multiples.
- **Lower Bound Property**: The binary search conditions (`right = mid` when `count >= n`) ensure we find the *minimum* integer that reaches count $n$. Because `count` only increases at multiples of $a$, $b$, or $c$, this minimum integer must be an actual ugly number.

### ⏱️ Complexity

- **Time Complexity**: 
  - GCD calculations take $O(\log(\min(a, b, c)))$ time.
  - Binary search runs in $O(\log(\text{right} - \text{left}))$, which is at most $\approx 31$ iterations given `right` $\le 2 \times 10^9$.
  - Total Time Complexity: $\mathcal{O}(\log(\text{MAX\_VAL}) + \log(\min(a, b, c)))$, which is effectively **$\mathcal{O}(1)$** time.

- **Space Complexity**: 
  - Uses only scalar variables (`long ab, bc, ac, abc, left, right, mid, count`).
  - Total Space Complexity: **$\mathcal{O}(1)$**.

### 🧠 DSA Pattern

- **Binary Search on Answer** (finding the lower bound in a search space)
- **Math**:
  - Inclusion-Exclusion Principle
  - Greatest Common Divisor (GCD) / Least Common Multiple (LCM)

### ⚠️ Common Mistakes

1. **Integer Overflow in LCM**:
   Doing `(x * y) / gcd(x, y)` directly can cause 64-bit integer overflow if $x \times y > 2^{63}-1$. The implementation correctly prevents this by dividing first: `(x / gcd(x, y)) * y`.
2. **Incorrect Binary Search Range Shrinking**:
   Using `right = mid - 1` when `count == n` would be wrong because `mid` itself could be the answer. The code correctly maintains `right = mid`.
3. **Missing Triple Intersection**:
   Forgetting to add back `mid / abc` in the PIE formula leads to undercounting numbers divisible by all three values $a, b, c$.

### 🚀 Optimization Notes

- The implementation is already optimal in both time ($\mathcal{O}(\log(\text{range}))$) and space ($\mathcal{O}(1)$).
- **Safe Bitwise Operator**: `(right - left) >>> 1` is used for mid calculation, preventing overflow and performing fast unsigned right shifting.
- **Constraint Compliance**: Explicitly capping `right` with `2_000_000_000L` leverages the problem's constraint directly, keeping the search range strictly bounded.
