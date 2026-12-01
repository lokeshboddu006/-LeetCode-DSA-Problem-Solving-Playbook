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

Instead of generating ugly numbers sequentially—which would be far too slow given $n$ can be up to $10^9$—this solution turns the problem upside down. It asks: *“Given a target value `mid`, how many numbers less than or equal to `mid` are divisible by $a$, $b$, or $c$?”*

Because the count of ugly numbers $\le mid$ increases monotonically as `mid` increases, we can use **Binary Search on Answer** to find the smallest value `mid` that yields at least $n$ ugly numbers. To count how many numbers $\le mid$ are divisible by $a$, $b$, or $c$ without double-counting, the code applies the **Inclusion-Exclusion Principle**.

### 🔍 Approach

1. **Precomputing LCMs**:
   - The code calculates pairwise Least Common Multiples: `ab`, `bc`, `ac`, and the three-way LCM: `abc`.
   - `lcm(x, y)` relies on `gcd(x, y)` via the Euclidean algorithm and calculates `(x / gcd(x, y)) * y` to avoid overflow during multiplication.

2. **Setting Search Range**:
   - `left` is set to `minVal` (the smallest among $a$, $b$, and $c$), as no ugly number can be smaller than this.
   - `right` is capped at `Math.min(2_000_000_000L, (long) n * minVal)`, leveraging the problem constraint guarantee that the answer fits within $2 \times 10^9$.

3. **Binary Search Loop (`while (left < right)`)**:
   - Computes `mid = left + ((right - left) >>> 1)`.
   - Counts total numbers $\le mid$ divisible by $a$, $b$, or $c$ using Inclusion-Exclusion:
     ```text
     count = (mid / a) + (mid / b) + (mid / c)
           - (mid / ab) - (mid / bc) - (mid / ac)
           + (mid / abc)
     ```
   - If `count < n`, `mid` is too small, so `left = mid + 1`.
   - Otherwise, `mid` could be a valid answer or too large, so `right = mid`.

4. **Return Result**:
   - When `left == right`, `left` holds the smallest number with at least $n$ ugly numbers $\le left$. The code casts `left` to `int` and returns it.

### 🧩 Algorithm

- **Euclidean Algorithm for GCD**:
  Iterative modulo reduction:
  $$\gcd(x, y) = \begin{cases} x & \text{if } y = 0 \\ \gcd(y, x \pmod y) & \text{if } y \neq 0 \end{cases}$$

- **LCM Formula**:
  $$\text{lcm}(x, y) = \frac{x}{\gcd(x, y)} \times y$$

- **Inclusion-Exclusion Counting Function**:
  $$f(\text{mid}) = \left\lfloor\frac{\text{mid}}{a}\right\rfloor + \left\lfloor\frac{\text{mid}}{b}\right\rfloor + \left\lfloor\frac{\text{mid}}{c}\right\rfloor - \left\lfloor\frac{\text{mid}}{\text{ab}}\right\rfloor - \left\lfloor\frac{\text{mid}}{\text{bc}}\right\rfloor - \left\lfloor\frac{\text{mid}}{\text{ac}}\right\rfloor + \left\lfloor\frac{\text{mid}}{\text{abc}}\right\rfloor$$

- **Binary Search Decision**:
  - Target: Find the smallest integer $X$ such that $f(X) \ge n$.

### ✅ Why This Works

1. **Monotonicity**: $f(\text{mid})$ is a non-decreasing function of $\text{mid}$. As $\text{mid}$ increases, the count of multiples can only stay the same or increase. This property satisfies the binary search predicate.
2. **Exact Match Guarantee**: The smallest value $X$ satisfying $f(X) \ge n$ must itself be divisible by $a$, $b$, or $c$. If $X$ were not a multiple of $a, b,$ or $c$, then $f(X) = f(X - 1)$, meaning $X - 1$ would also satisfy $f(X - 1) \ge n$, contradicting the condition that $X$ is the *smallest* such value. Thus, $X$ is guaranteed to be an ugly number.

### ⏱️ Complexity

- **Time Complexity**: 
  - **GCD/LCM computation**: $O(\log(\min(a, b, c)))$ time to compute `ab`, `bc`, `ac`, and `abc`.
  - **Binary Search**: Runs in $O(\log(\text{MAX\_VAL}))$ steps, where $\text{MAX\_VAL} \le 2 \times 10^9$. Each iteration performs constant arithmetic operations ($O(1)$).
  - **Total Time Complexity**: $O(\log(\text{MAX\_VAL}))$, effectively executing in around ~31 iterations (virtually $O(1)$ time).

- **Space Complexity**: $O(1)$ auxiliary space since only scalar primitive variables (`long`) are allocated.

### 🧠 DSA Pattern

- **Binary Search on Answer**: Searching over a range of numbers to find the smallest value satisfying a boolean predicate condition ($f(\text{mid}) \ge n$).
- **Math / Number Theory**:
  - Greatest Common Divisor (GCD) / Least Common Multiple (LCM).
  - Inclusion-Exclusion Principle.

### ⚠️ Common Mistakes

1. **Integer Overflow in LCM**: Calculating `(x * y) / gcd(x, y)` directly can cause `x * y` to overflow standard integer ranges. The submitted code correctly avoids this by doing division first: `(x / gcd(x, y)) * y`.
2. **Inclusion-Exclusion Signs**: Reversing signs (e.g., subtracting `abc` instead of adding it) would lead to incorrect counts when numbers share common divisors among all three inputs.
3. **Data Type Truncation**: Using 32-bit `int` variables for `left`, `right`, or the LCM computations would lead to integer overflow during intermediate calculations. Using `long` throughout the binary search prevents this issue.

### 🚀 Optimization Notes

- **Optimal Time & Space**: The solution is already optimal, running in $O(\log(\text{MAX\_VAL}))$ time and $O(1)$ space.
- **Outside Loop Precomputations**: Computing `ab`, `bc`, `ac`, and `abc` prior to entering the `while` loop prevents redundant GCD/LCM calls during each binary search step.
- **Bitwise Unsigned Shift**: Computing `mid` using `left + ((right - left) >>> 1)` avoids potential signed integer overflow.
