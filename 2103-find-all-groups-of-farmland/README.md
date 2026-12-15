<h2><a href="https://leetcode.com/problems/find-all-groups-of-farmland">Find All Groups of Farmland</a></h2> <img src='https://img.shields.io/badge/Difficulty-Medium-orange' alt='Difficulty: Medium' /><hr><p>You are given a <strong>0-indexed</strong> <code>m x n</code> binary matrix <code>land</code> where a <code>0</code> represents a hectare of forested land and a <code>1</code> represents a hectare of farmland.</p>

<p>To keep the land organized, there are designated rectangular areas of hectares that consist <strong>entirely</strong> of farmland. These rectangular areas are called <strong>groups</strong>. No two groups are adjacent, meaning farmland in one group is <strong>not</strong> four-directionally adjacent to another farmland in a different group.</p>

<p><code>land</code> can be represented by a coordinate system where the top left corner of <code>land</code> is <code>(0, 0)</code> and the bottom right corner of <code>land</code> is <code>(m-1, n-1)</code>. Find the coordinates of the top left and bottom right corner of each <strong>group</strong> of farmland. A <strong>group</strong> of farmland with a top left corner at <code>(r<sub>1</sub>, c<sub>1</sub>)</code> and a bottom right corner at <code>(r<sub>2</sub>, c<sub>2</sub>)</code> is represented by the 4-length array <code>[r<sub>1</sub>, c<sub>1</sub>, r<sub>2</sub>, c<sub>2</sub>].</code></p>

<p>Return <em>a 2D array containing the 4-length arrays described above for each <strong>group</strong> of farmland in </em><code>land</code><em>. If there are no groups of farmland, return an empty array. You may return the answer in <strong>any order</strong></em>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2021/07/27/screenshot-2021-07-27-at-12-23-15-copy-of-diagram-drawio-diagrams-net.png" style="width: 300px; height: 300px;" />
<pre>
<strong>Input:</strong> land = [[1,0,0],[0,1,1],[0,1,1]]
<strong>Output:</strong> [[0,0,0,0],[1,1,2,2]]
<strong>Explanation:</strong>
The first group has a top left corner at land[0][0] and a bottom right corner at land[0][0].
The second group has a top left corner at land[1][1] and a bottom right corner at land[2][2].
</pre>

<p><strong class="example">Example 2:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2021/07/27/screenshot-2021-07-27-at-12-30-26-copy-of-diagram-drawio-diagrams-net.png" style="width: 200px; height: 200px;" />
<pre>
<strong>Input:</strong> land = [[1,1],[1,1]]
<strong>Output:</strong> [[0,0,1,1]]
<strong>Explanation:</strong>
The first group has a top left corner at land[0][0] and a bottom right corner at land[1][1].
</pre>

<p><strong class="example">Example 3:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2021/07/27/screenshot-2021-07-27-at-12-32-24-copy-of-diagram-drawio-diagrams-net.png" style="width: 100px; height: 100px;" />
<pre>
<strong>Input:</strong> land = [[0]]
<strong>Output:</strong> []
<strong>Explanation:</strong>
There are no groups of farmland.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>m == land.length</code></li>
	<li><code>n == land[i].length</code></li>
	<li><code>1 &lt;= m, n &lt;= 300</code></li>
	<li><code>land</code> consists of only <code>0</code>&#39;s and <code>1</code>&#39;s.</li>
	<li>Groups of farmland are <strong>rectangular</strong> in shape.</li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

The problem guarantees that all farmland groups form **isolated rectangular areas**. Because of this rectangular structure, every farmland group has a single, unique **top-left corner**.

A cell `(r, c)` is the top-left corner of a farmland group if and only if:
1. `land[r][c] == 1` (it is farmland).
2. The cell directly above it (`land[r - 1][c]`) is NOT farmland.
3. The cell directly to its left (`land[r][c - 1]`) is NOT farmland.

Once a top-left corner `(r, c)` is identified:
- Moving straight down along column `c` until encountering a `0` or boundary gives the **bottom row** (`bottom`).
- Moving straight right along row `r` until encountering a `0` or boundary gives the **rightmost column** (`right`).

Because the group is guaranteed to be a solid rectangle, `(bottom, right)` will be the exact bottom-right corner of the group.

---

### 🔍 Approach

1. **Grid Traversal**: Iterate through every cell `(r, c)` in row-major order (top to bottom, left to right).
2. **Top-Left Filter**:
   - Skip if `land[r][c] == 0`.
   - Skip if `r > 0` and `land[r - 1][c] == 1` (this cell belongs to a group whose top boundary started in a previous row).
   - Skip if `c > 0` and `land[r][c - 1] == 1` (this cell belongs to a group whose left boundary started in a previous column).
3. **Find Bottom Boundary**:
   - Initialize `bottom = r`.
   - Increment `bottom` in a `while` loop as long as `bottom + 1 < rows` and `land[bottom + 1][c] == 1`.
4. **Find Right Boundary**:
   - Initialize `right = c`.
   - Increment `right` in a `while` loop as long as `right + 1 < cols` and `land[r][right + 1] == 1`.
5. **Collect Result**:
   - Add `[r, c, bottom, right]` into `groupsList`.
6. **Return Result**:
   - Convert `groupsList` to a 2D array using `groupsList.toArray(...)` and return.

---

### 🧩 Algorithm

```text
Initialize empty list `groupsList`

For r from 0 to rows - 1:
    For c from 0 to cols - 1:
        If land[r][c] == 0: continue
        If r > 0 AND land[r - 1][c] == 1: continue
        If c > 0 AND land[r][c - 1] == 1: continue

        bottom = r
        While bottom + 1 < rows AND land[bottom + 1][c] == 1:
            bottom = bottom + 1

        right = c
        While right + 1 < cols AND land[r][right + 1] == 1:
            right = right + 1

        Add [r, c, bottom, right] to groupsList

Return groupsList as 2D array
```

---

### ✅ Why This Works

- **Uniqueness**: Every rectangle has exactly one top-left cell. Checking that the top neighbor and left neighbor are not `1` ensures that each rectangle is detected exactly once.
- **Rectangular Property**: Since farmland groups are disjoint rectangles, tracing down along column `c` and right along row `r` accurately yields the rectangle's full dimensions `(bottom, right)`.
- **No Mutation Needed**: Unlike graph-search approaches (DFS/BFS) that mark visited cells, checking top and left neighbors avoids mutating the original matrix while still avoiding duplicate visits.

---

### ⏱️ Complexity

- **Time Complexity**: $\mathcal{O}(m \times n)$, where $m$ is the number of rows and $n$ is the number of columns.
  - Every cell in the grid is visited by the main loops.
  - The `while` loops for `bottom` and `right` only run for top-left corners, moving down and right along the boundaries of each rectangle. Summing up over all rectangles, each boundary edge is traversed a constant number of times. Thus, the total time complexity remains linear in terms of total grid cells.
- **Space Complexity**: $\mathcal{O}(1)$ auxiliary space (excluding the memory needed for the output array `groupsList`).

---

### 🧠 DSA Pattern

- **Matrix Traversal / Boundary Scanning**: Identifying component origin cells (top-left) in a grid using neighbor properties instead of full graph traversal (DFS/BFS).

---

### ⚠️ Common Mistakes

1. **Out-of-Bounds Checks**: Omitting `r > 0` or `c > 0` checks before accessing `land[r - 1][c]` or `land[r][c - 1]` would cause an `ArrayIndexOutOfBoundsException`.
2. **Assumption of General Shapes**: This technique relies strictly on the problem constraint that farmland forms **rectangles**. If shapes were arbitrary islands, this logic would fail, but for rectangular components, it is completely correct and optimal.
3. **Redundant Rectangles**: Omitting the top/left checks would cause every `1` inside a rectangle to be treated as a new top-left corner, resulting in incorrect sub-rectangles.

---

### 🚀 Optimization Notes

- **Optimal Time & Space**: The solution runs in linear time $\mathcal{O}(m \times n)$ and uses $\mathcal{O}(1)$ extra memory beyond the required output list.
- **Non-Destructive**: It leaves the input matrix `land` unchanged, which is cleaner than modifying input arrays in-place.
