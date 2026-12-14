<h2><a href="https://leetcode.com/problems/count-fertile-pyramids-in-a-land">Count Fertile Pyramids in a Land</a></h2> <img src='https://img.shields.io/badge/Difficulty-Hard-red' alt='Difficulty: Hard' /><hr><p>A farmer has a <strong>rectangular grid</strong> of land with <code>m</code> rows and <code>n</code> columns that can be divided into unit cells. Each cell is either <strong>fertile</strong> (represented by a <code>1</code>) or <strong>barren</strong> (represented by a <code>0</code>). All cells outside the grid are considered barren.</p>

<p>A <strong>pyramidal plot</strong> of land can be defined as a set of cells with the following criteria:</p>

<ol>
	<li>The number of cells in the set has to be <strong>greater than </strong><code>1</code> and all cells must be <strong>fertile</strong>.</li>
	<li>The <strong>apex</strong> of a pyramid is the <strong>topmost</strong> cell of the pyramid. The <strong>height</strong> of a pyramid is the number of rows it covers. Let <code>(r, c)</code> be the apex of the pyramid, and its height be <code>h</code>. Then, the plot comprises of cells <code>(i, j)</code> where <code>r &lt;= i &lt;= r + h - 1</code> <strong>and</strong> <code>c - (i - r) &lt;= j &lt;= c + (i - r)</code>.</li>
</ol>

<p>An <strong>inverse pyramidal plot</strong> of land can be defined as a set of cells with similar criteria:</p>

<ol>
	<li>The number of cells in the set has to be <strong>greater than </strong><code>1</code> and all cells must be <strong>fertile</strong>.</li>
	<li>The <strong>apex</strong> of an inverse pyramid is the <strong>bottommost</strong> cell of the inverse pyramid. The <strong>height</strong> of an inverse pyramid is the number of rows it covers. Let <code>(r, c)</code> be the apex of the pyramid, and its height be <code>h</code>. Then, the plot comprises of cells <code>(i, j)</code> where <code>r - h + 1 &lt;= i &lt;= r</code> <strong>and</strong> <code>c - (r - i) &lt;= j &lt;= c + (r - i)</code>.</li>
</ol>

<p>Some examples of valid and invalid pyramidal (and inverse pyramidal) plots are shown below. Black cells indicate fertile cells.</p>
<img src="https://assets.leetcode.com/uploads/2021/11/08/image.png" style="width: 700px; height: 156px;" />
<p>Given a <strong>0-indexed</strong> <code>m x n</code> binary matrix <code>grid</code> representing the farmland, return <em>the <strong>total number</strong> of pyramidal and inverse pyramidal plots that can be found in</em> <code>grid</code>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2021/12/22/1.JPG" style="width: 575px; height: 109px;" />
<pre>
<strong>Input:</strong> grid = [[0,1,1,0],[1,1,1,1]]
<strong>Output:</strong> 2
<strong>Explanation:</strong> The 2 possible pyramidal plots are shown in blue and red respectively.
There are no inverse pyramidal plots in this grid. 
Hence total number of pyramidal and inverse pyramidal plots is 2 + 0 = 2.
</pre>

<p><strong class="example">Example 2:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2021/12/22/2.JPG" style="width: 502px; height: 120px;" />
<pre>
<strong>Input:</strong> grid = [[1,1,1],[1,1,1]]
<strong>Output:</strong> 2
<strong>Explanation:</strong> The pyramidal plot is shown in blue, and the inverse pyramidal plot is shown in red. 
Hence the total number of plots is 1 + 1 = 2.
</pre>

<p><strong class="example">Example 3:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2021/12/22/3.JPG" style="width: 676px; height: 148px;" />
<pre>
<strong>Input:</strong> grid = [[1,1,1,1,0],[1,1,1,1,1],[1,1,1,1,1],[0,1,0,0,1]]
<strong>Output:</strong> 13
<strong>Explanation:</strong> There are 7 pyramidal plots, 3 of which are shown in the 2nd and 3rd figures.
There are 6 inverse pyramidal plots, 2 of which are shown in the last figure.
The total number of plots is 7 + 6 = 13.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>m == grid.length</code></li>
	<li><code>n == grid[i].length</code></li>
	<li><code>1 &lt;= m, n &lt;= 1000</code></li>
	<li><code>1 &lt;= m * n &lt;= 10<sup>5</sup></code></li>
	<li><code>grid[i][j]</code> is either <code>0</code> or <code>1</code>.</li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

The problem asks us to count both regular pyramids (apex at top, expanding downward) and inverse pyramids (apex at bottom, expanding upward). 

Instead of writing two separate complex dynamic programming functions, your solution uses a clever observation:
1. An inverse pyramid of height $h$ rooted at a cell $(r, c)$ requires that the row above it has valid inverse pyramids of height at least $h - 1$ at positions $(r-1, c-1)$, $(r-1, c)$, and $(r-1, c+1)$.
2. A pyramid of height $h \ge 2$ contains $h - 1$ valid pyramids of heights $2, 3, \dots, h$ with the exact same apex cell.
3. A regular pyramid on a standard grid is structurally identical to an inverse pyramid on a vertically inverted (flipped) grid.

Thus, by implementing a single `count()` function that calculates inverse pyramids using 1D Dynamic Programming, you can call it once on the original `grid` (to count inverse pyramids) and once on the vertically flipped grid (to count regular pyramids).

---

### 🔍 Approach

1. **Grid Reversal (`countPyramids`)**:
   - `flipped = grid.clone()` creates a copy of the outer array.
   - `Collections.reverse(Arrays.asList(flipped))` reverses the order of the row references, effectively flipping the grid upside down.
   - The method returns `count(grid) + count(flipped)`.

2. **Single-Pass DP per direction (`count`)**:
   - `prv` and `cur` arrays of size `n` (number of columns) are used to keep track of the maximum inverse pyramid height ending at each column in the previous row and current row, respectively.
   - For each row in grid `G`:
     - Set boundaries: `cur[0]` and `cur[n - 1]` take the cell's own value (`row[0]` and `row[n - 1]`), because pyramid apexes requiring neighbors at $c-1$ or $c+1$ cannot extend beyond the grid edges.
     - For columns `c` from `1` to `n - 2`:
       - `above` computes `Math.min(prv[c], Math.min(prv[c - 1], prv[c + 1]))`, which represents the bottleneck maximum height of inverse pyramids centered at the three adjacent positions in the previous row.
       - If the current cell is fertile (`row[c] == 1`), `cur[c] = above + 1`. If it is barren (`row[c] == 0`), `cur[c] = 0`.
       - `ans += row[c] * above`: Since a pyramid must have height $> 1$, a cell with max height `cur[c]` contributes `cur[c] - 1` (which equals `above` when `row[c] == 1`) valid pyramids to `ans`.
     - Swap references (`prv` and `cur`) to move to the next row in $\mathcal{O}(1)$ space.

---

### 🧩 Algorithm

#### DP State
`cur[c]` stores the maximum height of an inverse pyramid whose bottom apex is at column `c` in the current row.

#### Base Cases
- Boundary columns (`c = 0` and `c = n - 1`): `cur[c] = row[c]`.
- First row (where `prv` contains all zeros): `cur[c] = row[c] * (0 + 1) = row[c]`.

#### DP Transition Formula
For column $c \in [1, n-2]$ in the current row:
$$\text{cur}[c] = \text{row}[c] \times (1 + \min(\text{prv}[c-1], \text{prv}[c], \text{prv}[c+1]))$$

#### Total Valid Pyramids Contribution
$$\text{ans} += \text{row}[c] \times \min(\text{prv}[c-1], \text{prv}[c], \text{prv}[c+1])$$

---

### ✅ Why This Works

- **Structural Requirement**: For cell $(r, c)$ to form the apex of an inverse pyramid of height $h$, it must be $1$ (fertile), and the row above must contain three overlapping sub-pyramids of height $h-1$ centered at $(r-1, c-1)$, $(r-1, c)$, and $(r-1, c+1)$. Taking the minimum of `prv[c - 1]`, `prv[c]`, and `prv[c + 1]` enforces this exact geometric constraint.
- **Valid Pyramid Count**: A plot qualifies as a pyramid only if its height is $> 1$. If a cell has a max inverse pyramid height of $H$, it can form pyramids of heights $2, 3, \dots, H$. The number of such valid plots is $H - 1 = \text{above}$.
- **Vertical Reflection Symmetry**: Flipping the row order transforms top-down pyramids into bottom-up inverse pyramids without changing the spatial layout of fertile cells within rows.

---

### ⏱️ Complexity

- **Time Complexity**: $\mathcal{O}(m \times n)$
  - Reversing row references takes $\mathcal{O}(m)$ time.
  - The function `count()` iterates through every cell of the $m \times n$ matrix once and performs $\mathcal{O}(1)$ operations per cell.
  - `count()` is called twice, leading to total time complexity of $\mathcal{O}(m \times n)$.

- **Space Complexity**: $\mathcal{O}(n + m)$
  - `prv` and
