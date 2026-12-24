<h2><a href="https://leetcode.com/problems/bulb-switcher">Bulb Switcher</a></h2> <img src='https://img.shields.io/badge/Difficulty-Medium-orange' alt='Difficulty: Medium' /><hr><p>There are <code>n</code> bulbs that are initially off. You first turn on all the bulbs, then&nbsp;you turn off every second bulb.</p>

<p>On the third round, you toggle every third bulb (turning on if it&#39;s off or turning off if it&#39;s on). For the <code>i<sup>th</sup></code> round, you toggle every <code>i</code> bulb. For the <code>n<sup>th</sup></code> round, you only toggle the last bulb.</p>

<p>Return <em>the number of bulbs that are on after <code>n</code> rounds</em>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2020/11/05/bulb.jpg" style="width: 421px; height: 321px;" />
<pre>
<strong>Input:</strong> n = 3
<strong>Output:</strong> 1
<strong>Explanation:</strong> At first, the three bulbs are [off, off, off].
After the first round, the three bulbs are [on, on, on].
After the second round, the three bulbs are [on, off, on].
After the third round, the three bulbs are [on, off, off]. 
So you should return 1 because there is only one bulb is on.</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> n = 0
<strong>Output:</strong> 0
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> n = 1
<strong>Output:</strong> 1
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>0 &lt;= n &lt;= 10<sup>9</sup></code></li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

The key observation behind this solution is based on number theory:

1. A bulb at position `k` (1-indexed) is toggled in round `i` if and only if `i` is a factor (divisor) of `k`.
2. A bulb starts OFF. It will end up ON if it is toggled an **odd** number of times, which means its position `k` must have an **odd number of factors**.
3. Factors of a number usually come in distinct pairs $(a, b)$ such that $a \times b = k$. Thus, most numbers have an **even** number of factors.
4. The only numbers that have an **odd** number of factors are **perfect squares**, because one of the factor pairs consists of identical numbers ($d \times d = k$), counting $d$ only once.
5. Therefore, only the bulbs at perfect square positions ($1, 4, 9, 16, 25, \dots$) remain ON after `n` rounds.
6. Counting how many perfect squares exist from `1` to `n` is directly given by $\lfloor\sqrt{n}\rfloor$.

---

### 🔍 Approach

The implementation directly uses the mathematical formula derived from the intuition:

1. **Input Handling**: Accepts the integer `n` representing the number of bulbs and rounds.
2. **Square Root Computation**: Calls `Math.sqrt(n)` to calculate the double-precision floating-point square root of `n`.
3. **Truncation / Flooring**: Casts the result `(int) Math.sqrt(n)`. In Java, casting a positive `double` to an `int` truncates the decimal part, effectively calculating $\lfloor\sqrt{n}\rfloor$.
4. **Return**: Returns this integer count, which represents the total number of perfect square bulb indices $\le n$.

---

### 🧩 Algorithm

The solution executes a direct mathematical transformation:

$$\text{Bulbs ON} = \lfloor \sqrt{n} \rfloor$$

- **State Invariant**: The number of bulbs ON after $n$ rounds equals the number of integers $m \ge 1$ such that $m^2 \le n$.
- **Formula**: `(int) Math.sqrt(n)`

---

### ✅ Why This Works

- **Factor Counting**: 
  - Non-square number (e.g., $6$): Factors are $\{1, 2, 3, 6\}$ (4 factors, even $\to$ toggled 4 times $\to$ ends up OFF).
  - Perfect square (e.g., $9$): Factors are $\{1, 3, 9\}$ (3 factors, odd $\to$ toggled 3 times $\to$ ends up ON).
- **Exact Count**: The number of perfect squares less than or equal to $n$ is precisely the integer part of $\sqrt{n}$. For example, if $n = 10$, the perfect squares are $1, 4, 9$, and $\lfloor\sqrt{10}\rfloor = 3$.

---

### ⏱️ Complexity

- **Time Complexity**: $\mathcal{O}(1)$  
  `Math.sqrt(n)` is executed in constant time using hardware-level floating-point operations.

- **Space Complexity**: $\mathcal{O}(1)$  
  No extra space or data structures are allocated.

---

### 🧠 DSA Pattern

- **Math / Number Theory**: Reducing a simulation problem to a direct mathematical formula by analyzing invariants and factor properties.

---

### ⚠️ Common Mistakes

1. **Simulation Attempt**: Trying to simulate all $n$ rounds using a boolean array or bitset. With $n = 10^9$, simulation leads to Time Limit Exceeded ($\mathcal{O}(n \log n)$) or Memory Limit Exceeded ($\mathcal{O}(n)$).
2. **Floating-Point Precision**: Fearing precision issues with `Math.sqrt`. In Java, standard 64-bit IEEE 754 `double` has 53 bits of mantissa, which perfectly represents integers up to $2^{53} \approx 9 \times 10^{15}$. Since $n \le 10^9$, `Math.sqrt` produces exact integer results when cast to `int`.
3. **Zero Input Edge Case**: For $n = 0$, `Math.sqrt(0)` returns `0.0`, which casts to `0`, correctly matching the expected output.

---

### 🚀 Optimization Notes

This solution is already optimal in both time ($\mathcal{O}(1)$) and space ($\mathcal{O}(1)$). No further performance optimizations are needed or possible.
