<h2><a href="https://leetcode.com/problems/largest-triangle-area">Largest Triangle Area</a></h2> <img src='https://img.shields.io/badge/Difficulty-Easy-brightgreen' alt='Difficulty: Easy' /><hr><p>Given an array of points on the <strong>X-Y</strong> plane <code>points</code> where <code>points[i] = [x<sub>i</sub>, y<sub>i</sub>]</code>, return <em>the area of the largest triangle that can be formed by any three different points</em>. Answers within <code>10<sup>-5</sup></code> of the actual answer will be accepted.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>
<img alt="" src="https://s3-lc-upload.s3.amazonaws.com/uploads/2018/04/04/1027.png" style="height: 369px; width: 450px;" />
<pre>
<strong>Input:</strong> points = [[0,0],[0,1],[1,0],[0,2],[2,0]]
<strong>Output:</strong> 2.00000
<strong>Explanation:</strong> The five points are shown in the above figure. The red triangle is the largest.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> points = [[1,0],[0,0],[0,1]]
<strong>Output:</strong> 0.50000
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>3 &lt;= points.length &lt;= 50</code></li>
	<li><code>-50 &lt;= x<sub>i</sub>, y<sub>i</sub> &lt;= 50</code></li>
	<li>All the given points are <strong>unique</strong>.</li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

The code finds the maximum triangle area by checking every possible triplet of points in the input set. Since a triangle on a 2D plane is defined by 3 distinct vertices, the area can be computed using the 2D Cartesian coordinate formula (derived from the determinant or Shoelace formula):

$$\text{Area} = \frac{1}{2} \cdot |x_1(y_2 - y_3) + x_2(y_3 - y_1) + x_3(y_1 - y_2)|$$

By iterating over every unique combination of 3 points $(p_i, p_j, p_k)$ and applying this formula, the algorithm guarantees finding the maximum area possible.

### 🔍 Approach

1. **Initialization**:
   - `n = points.length`: Stores the total number of points.
   - `maxArea = 0.0`: Tracks the largest area found so far.

2. **Triple Nested Loops**:
   - The outer loop variable `i` iterates from `0` to `n - 1`, picking the first vertex $(x_1, y_1) = (points[i][0], points[i][1])$.
   - The middle loop variable `j` iterates from `i + 1` to `n - 1`, picking the second vertex $(x_2, y_2) = (points[j][0], points[j][1])$.
   - The inner loop variable `k` iterates from `j + 1` to `n - 1`, picking the third vertex $(x_3, y_3) = (points[k][0], points[k][1])$.
   - Using $i < j < k$ ensures every triplet of points is evaluated exactly once without redundant permutations or self-pairing.

3. **Area Computation**:
   - For each triplet, the formula `0.5 * Math.abs(x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2))` calculates the geometric area.
   - `Math.abs` is used because the cross product calculation can yield a negative result depending on whether the points are ordered clockwise or counter-clockwise.

4. **Update & Return**:
   - If `area > maxArea`, `maxArea` is updated with `area`.
   - After testing all $\binom{n}{3}$ combinations, `maxArea` is returned.

### 🧩 Algorithm

- **Combinatorial Enumeration**: Generates all subsets of size 3 from the set of points.
- **Shoelace / Cross Product Formula**:
  $$\text{Area}(p_i, p_j, p_k) = \frac{1}{2} |x_i(y_j - y_k) + x_j(y_k - y_i) + x_k(y_i - y_j)|$$

### ✅ Why This Works

- **Exhaustive Search**: Exploring all combinations of 3 points guarantees that the optimal triplet producing the maximum area will be evaluated.
- **Correct Geometric Area**: The 2D determinant/Shoelace formula accurately calculates the area of any triangle given its 2D coordinates, returning `0.0` if the 3 points are collinear.

### ⏱️ Complexity

- **Time Complexity:** $\mathcal{O}(N^3)$, where $N$ is the number of points (`points.length`).
  - Total combinations evaluated: $\binom{N}{3} = \frac{N(N-1)(N-2)}{6}$.
  - For the given constraint $N \le 50$, the loop runs at most $\binom{50}{3} = 19,600$ times, which executes almost instantaneously.
- **Space Complexity:** $\mathcal{O}(1)$ auxiliary space.
  - Only primitive variables (`n`, `maxArea`, `x1`, `y1`, `x2`, `y2`, `x3`, `y3`, `area`) are allocated.

### 🧠 DSA Pattern

- **Brute Force / Combination Search**
- **Geometry (Shoelace Formula / Determinant Area)**

### ⚠️ Common Mistakes

1. **Integer Division**: Writing `1 / 2` instead of `0.5` or `1.0 / 2.0`. In Java, `1 / 2` performs integer division resulting in `0`, which would make `area` always `0.0`. The submitted code correctly uses `0.5`.
2. **Missing Absolute Value**: Omitting `Math.abs()` can result in negative areas when point orientation is clockwise, causing incorrect maximum area tracking.
3. **Loop Bounds**: Incorrectly starting inner loops from `0` instead of `i + 1` and `j + 1`, which leads to evaluating duplicate triplets or triangles with repeated points (area 0).

### 🚀 Optimization Notes

- **Current Efficiency**: For $N \le 50$, this brute-force implementation is simple, clean, and runs well within time limits.
- **Memory Overhead**: No heap allocations occur inside the inner loops, keeping memory access fast and predictable.
- **Alternative Helper Function**: Replacing the manual coordinate destructuring inside the inner loop with a helper method can clean up readability, though keeping it inline avoids method call overhead.
