<h2><a href="https://leetcode.com/problems/minimum-lights-to-illuminate-a-road">Minimum Lights to Illuminate a Road</a></h2> <img src='https://img.shields.io/badge/Difficulty-Medium-orange' alt='Difficulty: Medium' /><hr><p>You are given an integer array <code>lights</code> of length <code>n</code>, representing positions 0 through <code>n - 1</code> on a road.</p>

<p>For each position <code>i</code>:</p>

<ul>
	<li>If <code>lights[i] = v</code>, where <code>v &gt; 0</code>, there is a working bulb at position <code>i</code> that <strong>illuminates</strong> every position from <code>max(0, i - v)</code> to <code>min(n - 1, i + v)</code>, inclusive.</li>
	<li>If <code>lights[i] = 0</code>, there is no working bulb at position <code>i</code>.</li>
</ul>

<p>A position is <strong>visible</strong> if it is illuminated by <strong>at least</strong> one working bulb.</p>

<p>You may install <strong>additional</strong> bulbs at <strong>any</strong> positions. Each additional bulb installed at position <code>j</code> <strong>illuminates</strong> positions from <code>max(0, j - 1)</code> to <code>min(n - 1, j + 1)</code>, inclusive.</p>

<p>Return the minimum number of additional bulbs required to make <strong>every</strong> position on the road visible.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">lights = [0,0,0,0]</span></p>

<p><strong>Output:</strong> <span class="example-io">2</span></p>

<p><strong>Explanation:</strong></p>

<p>One optimal placement is:</p>

<ul>
	<li>Install an additional bulb at position 1, illuminating positions <code>[0, 1, 2]</code>.</li>
	<li>Install an additional bulb at position 3, illuminating positions <code>[2, 3]</code>.</li>
</ul>

<p>Therefore, the minimum number of additional bulbs required is 2.</p>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">lights = [0,0,0,2,0]</span></p>

<p><strong>Output:</strong> <span class="example-io">1</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li>Since <code>lights[3] = 2</code>, the working bulb at position 3 illuminates positions <code>[1, 2, 3, 4]</code>.</li>
	<li>Installing an additional bulb at position 1 illuminates positions <code>[0, 1, 2]</code>, making every position visible.</li>
	<li>Therefore, the minimum number of additional bulbs required is 1.</li>
</ul>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= n == lights.length &lt;= 10<sup>5</sup></code></li>
	<li><code>0 &lt;= lights[i] &lt;= n</code></li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

The problem requires finding the minimum number of additional bulbs (each with a fixed illumination radius of $1$) needed to cover all unilluminated positions on a road. Existing bulbs have variable illumination radii $v > 0$.

The core intuition in your solution breaks down into two steps:
1. **Determine existing illumination**: Calculate which positions on the road are already illuminated by the original working bulbs. Because each existing bulb at index `i` with range `v` illuminates a range `[max(0, i - v), min(n - 1, i + v)]`, updating each range directly could take $O(n^2)$ overall. You solve this efficiently using a **Difference Array** (range update technique).
2. **Greedily place new bulbs**: Iterate from left to right. When encountering the first position `i` that is not illuminated by original bulbs or previously added bulbs, place a new bulb as far right as possible while still covering index `i`. Since a new bulb covers a radius of 1 (i.e., $[j-1, j+1]$), placing it at position `i + 1` covers `i`, `i + 1`, and `i + 2`. This greedy choice maximizes rightward reach for future unilluminated positions.

---

### 🔍 Approach

1. **Difference Array Population (`tes`)**:
   - Create an array `tes` of size `lights.length + 1`.
   - Iterate through `lights`. For each bulb `lights[i] = v > 0`, calculate:
     - `left = Math.max(0, i - v)`
     - `right = Math.min(lights.length - 1, i + v)`
   - Perform standard difference array operations: `tes[left]++` and `tes[right + 1]--`.

2. **Reconstruct Initial Coverage (`light` boolean array)**:
   - Perform a running sum (prefix sum) `t` over `tes`.
   - If `t > 0` at index `i`, at least one original bulb illuminates position `i`, so mark `light[i] = true`.

3. **Greedy Traversal with Additional Bulbs**:
   - Maintain `ext`, which represents the rightmost index covered by installed additional bulbs (initialized to `-1`).
   - Iterate through positions `0` to `n - 1`:
     - If position `i` is already covered by initial lights (`light[i] == true`) or already covered by an additional light (`i <= ext`), skip it (`continue`).
     - Otherwise, position `i` is unlit. You increment your answer `res++`.
     - Greedily place the additional bulb at `m = Math.min(i + 1, lights.length - 1)`.
     - This bulb illuminates up to `m + 1`, so update `ext = Math.min(light.length - 1, m + 1)`.

4. Return `res`, the total count of added bulbs.

---

### 🧩 Algorithm

1. **Difference Array Interval Addition**:
   - Range addition on $[left, right]$:
     $$\text{tes}[left] \leftarrow \text{tes}[left] + 1$$
     $$\text{tes}[right + 1] \leftarrow \text{tes}[right + 1] - 1$$

2. **Prefix Sum Coverage Condition**:
   $$\text{light}[i] = \left( \sum_{k=0}^{i} \text{tes}[k] > 0 \right)$$

3. **Greedy Choice**:
   - Unlit condition: $\neg \text{light}[i] \text{ and } i > ext$
   - Placement index: $m = \min(i + 1, n - 1)$
   - Updated extension boundary: $ext = \min(n - 1, m + 1)$

---

### ✅ Why This Works

- **Range Coverage Accuracy**: The difference array technique ensures all original bulb ranges are aggregated in a single linear pass ($O(n)$) without missing or double-counting overlaps.
- **Optimal Greedy Choice**: When visiting the left-most unlit index `i`, any new bulb installed to illuminate `i` must be placed at index `i - 1`, `i`, or `i + 1`. Placing it at `i + 1` covers `i` while extending coverage as far to the right as possible (up to `i + 2`). Placing it further left would cover fewer remaining unvisited positions, making `i + 1` optimal.

---

### ⏱️ Complexity

- **Time Complexity**: $\mathcal{O}(n)$, where $n$ is `lights.length`.
  - Range update setup: $O(n)$ loop over `lights`.
  - Prefix sum pass: $O(n)$ loop to populate `light`.
  - Greedy sweep pass: $O(n)$ loop to count additional bulbs.
  - Total time is linear $\mathcal{O}(n)$.

- **Space Complexity**: $\mathcal{O}(n)$ extra space.
  - `tes` array of size $n + 1$.
  - `light` boolean array of size $n$.

---

### 🧠 DSA Pattern

- **Difference Array / Prefix Sum** (for range illumination updates)
- **Greedy** (Interval Covering / Line Sweep)

---

### ⚠️ Common Mistakes

1. **Difference Array Boundary**: Forgetting to size `tes` to `lights.length + 1` would cause an `ArrayIndexOutOfBoundsException` when `right` equals `n - 1` because `right + 1` reaches `n`. Your code handles this correctly.
2. **Greedy Placement Boundary**: Forgetting `Math.min(i + 1, lights.length - 1)` could place a bulb outside array bounds if `i == n - 1`.
3. **Double Counting Coverage**: Forgetting to track `ext` could lead to placing redundant bulbs for positions already covered by previously added bulbs.

---

### 🚀 Optimization Notes

- The solution is already optimal in terms of time complexity ($\mathcal{O}(n)$).
- **Space Optimization**: Instead of allocating a separate `boolean[] light` array, you could perform the greedy traversal directly during the prefix sum pass, reducing extra space from $O(n)$ to $O(1)$ by using `tes` in-place. However, your current code is clear, modular, and easy to follow.
