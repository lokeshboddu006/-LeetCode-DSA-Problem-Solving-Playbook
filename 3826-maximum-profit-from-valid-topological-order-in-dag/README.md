<h2><a href="https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag">Maximum Profit from Valid Topological Order in DAG</a></h2> <img src='https://img.shields.io/badge/Difficulty-Hard-red' alt='Difficulty: Hard' /><hr><p>You are given a <strong>Directed Acyclic Graph (DAG)</strong> with <code>n</code> nodes labeled from <code>0</code> to <code>n - 1</code>, represented by a 2D array <code>edges</code>, where <code>edges[i] = [u<sub>i</sub>, v<sub>i</sub>]</code> indicates a directed edge from node <code>u<sub>i</sub></code> to <code>v<sub>i</sub></code>. Each node has an associated <strong>score</strong> given in an array <code>score</code>, where <code>score[i]</code> represents the score of node <code>i</code>.</p>

<p>You must process the nodes in a <strong>valid topological order</strong>. Each node is assigned a <strong>1-based position</strong> in the processing order.</p>

<p>The <strong>profit</strong> is calculated by summing up the product of each node&#39;s score and its position in the ordering.</p>

<p>Return the <strong>maximum </strong>possible profit achievable with an optimal topological order.</p>

<p>A <strong>topological order</strong> of a DAG is a linear ordering of its nodes such that for every directed edge <code>u &rarr; v</code>, node <code>u</code> comes before <code>v</code> in the ordering.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">n = 2, edges = [[0,1]], score = [2,3]</span></p>

<p><strong>Output:</strong> <span class="example-io">8</span></p>

<p><strong>Explanation:</strong></p>

<p><img src="https://assets.leetcode.com/uploads/2025/03/10/screenshot-2025-03-11-at-021131.png" style="width: 200px; height: 89px;" /></p>

<p>Node 1 depends on node 0, so a valid order is <code>[0, 1]</code>.</p>

<table style="border: 1px solid black;">
	<thead>
		<tr>
			<th style="border: 1px solid black;">Node</th>
			<th style="border: 1px solid black;">Processing Order</th>
			<th style="border: 1px solid black;">Score</th>
			<th style="border: 1px solid black;">Multiplier</th>
			<th style="border: 1px solid black;">Profit Calculation</th>
		</tr>
	</thead>
	<tbody>
		<tr>
			<td style="border: 1px solid black;">0</td>
			<td style="border: 1px solid black;">1st</td>
			<td style="border: 1px solid black;">2</td>
			<td style="border: 1px solid black;">1</td>
			<td style="border: 1px solid black;">2 &times; 1 = 2</td>
		</tr>
		<tr>
			<td style="border: 1px solid black;">1</td>
			<td style="border: 1px solid black;">2nd</td>
			<td style="border: 1px solid black;">3</td>
			<td style="border: 1px solid black;">2</td>
			<td style="border: 1px solid black;">3 &times; 2 = 6</td>
		</tr>
	</tbody>
</table>

<p>The maximum total profit achievable over all valid topological orders is <code>2 + 6 = 8</code>.</p>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">n = 3, edges = [[0,1],[0,2]], score = [1,6,3]</span></p>

<p><strong>Output:</strong> <span class="example-io">25</span></p>

<p><strong>Explanation:</strong></p>

<p><img alt="" src="https://assets.leetcode.com/uploads/2025/03/10/screenshot-2025-03-11-at-023558.png" style="width: 200px; height: 124px;" /></p>

<p>Nodes 1 and 2 depend on node 0, so the most optimal valid order is <code>[0, 2, 1]</code>.</p>

<table data-end="1197" data-start="851" node="[object Object]" style="border: 1px solid black;">
	<thead data-end="920" data-start="851">
		<tr data-end="920" data-start="851">
			<th data-end="858" data-start="851" style="border: 1px solid black;">Node</th>
			<th data-end="877" data-start="858" style="border: 1px solid black;">Processing Order</th>
			<th data-end="885" data-start="877" style="border: 1px solid black;">Score</th>
			<th data-end="898" data-start="885" style="border: 1px solid black;">Multiplier</th>
			<th data-end="920" data-start="898" style="border: 1px solid black;">Profit Calculation</th>
		</tr>
	</thead>
	<tbody data-end="1197" data-start="991">
		<tr data-end="1059" data-start="991">
			<td style="border: 1px solid black;">0</td>
			<td style="border: 1px solid black;">1st</td>
			<td style="border: 1px solid black;">1</td>
			<td style="border: 1px solid black;">1</td>
			<td style="border: 1px solid black;">1 &times; 1 = 1</td>
		</tr>
		<tr data-end="1128" data-start="1060">
			<td style="border: 1px solid black;">2</td>
			<td style="border: 1px solid black;">2nd</td>
			<td style="border: 1px solid black;">3</td>
			<td style="border: 1px solid black;">2</td>
			<td style="border: 1px solid black;">3 &times; 2 = 6</td>
		</tr>
		<tr data-end="1197" data-start="1129">
			<td style="border: 1px solid black;">1</td>
			<td style="border: 1px solid black;">3rd</td>
			<td style="border: 1px solid black;">6</td>
			<td style="border: 1px solid black;">3</td>
			<td style="border: 1px solid black;">6 &times; 3 = 18</td>
		</tr>
	</tbody>
</table>

<p>The maximum total profit achievable over all valid topological orders is <code>1 + 6 + 18 = 25</code>.</p>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= n == score.length &lt;= 22</code></li>
	<li><code>1 &lt;= score[i] &lt;= 10<sup>5</sup></code></li>
	<li><code>0 &lt;= edges.length &lt;= n * (n - 1) / 2</code></li>
	<li><code>edges[i] == [u<sub>i</sub>, v<sub>i</sub>]</code> denotes a directed edge from <code>u<sub>i</sub></code> to <code>v<sub>i</sub></code>.</li>
	<li><code>0 &lt;= u<sub>i</sub>, v<sub>i</sub> &lt; n</code></li>
	<li><code>u<sub>i</sub> != v<sub>i</sub></code></li>
	<li>The input graph is <strong>guaranteed</strong> to be a <strong>DAG</strong>.</li>
	<li>There are no duplicate edges.</li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

The problem asks for a valid topological order of nodes in a Directed Acyclic Graph (DAG) that maximizes the total profit, where each node contributes $\text{score}[i] \times \text{position}$. 

Because $n \le 22$, the key observation in your solution is that the exact relative order of previously selected nodes does not affect the multiplier for the next node—only the **count** of selected nodes matters. The position of the next node added to a subset is always `Integer.bitCount(mask) + 1`.

By using a bitmask to represent which subset of nodes has already been processed, you can build up the topological order step-by-step while ensuring that all incoming prerequisites (`need[i]`) for any candidate node `i` are already contained within the current subset (`mask`).

---

### 🔍 Approach

1. **Prerequisite Bitmask Construction (`need`)**:
   - You create an array `need` of size `n`.
   - For every edge $u \to v$ (`e[0] -> e[1]`), you set the `i`-th bit of `need[j]`:
     `need[j] |= (1 << i);`
   - This stores all direct incoming dependencies of node `j` inside a single integer bitmask.

2. **DP Array Initialization (`dp`)**:
   - You declare an array `dp` of size `1 << n` ($2^n$). `dp[mask]` stores the maximum profit achievable by placing the subset of nodes represented by `mask`.
   - You fill `dp` with `-1` to represent invalid/unreachable states, setting `dp[0] = 0` as the base case (an empty set of nodes has 0 profit).

3. **Bitmask DP Propagation**:
   - You iterate through every integer `mask` from `0` to $2^n - 1$:
     - If `dp[mask] == -1`, the subset `mask` cannot be formed by a valid topological prefix, so you skip it.
     - You calculate `pos = Integer.bitCount(mask) + 1`, which represents the 1-based placement order for the next node.
     - You iterate through each node `i` from `0` to `n - 1`:
       - **Unvisited check**: `((mask >> i) & 1) == 0` checks if node `i` is not yet in `mask`.
       - **Prerequisites check**: `(mask & need[i]) == need[i]` checks if all nodes pointing to `i` are already set in `mask`.
       - If both conditions hold, adding `i` forms a new valid subset `mask2 = mask | (1 << i)`.
       - You update `dp[mask2] = Math.max(dp[mask2], dp[mask] + score[i] * pos)`.

4. **Return Answer**:
   - `dp[(1 << n) - 1]` contains the maximum profit when all $n$ nodes have been processed.

---

### 🧩 Algorithm

1. **Precomputation**:
   $$\text{need}[j] = \sum_{u \to j} 2^u$$

2. **DP State**:
   - `dp[mask]` = maximum profit achieved by placing the subset of nodes marked in `mask` in a valid topological sub-order.

3. **Base Case**:
   - `dp[0] = 0`
   - `dp[mask] = -1` for all $\text{mask} > 0$

4. **Transition**:
   For each valid state `dp[mask] != -1` and each node $i \in [0, n-1]$:
   $$\text{if } (i \notin \text{mask}) \text{ and } (\text{need}[i] \subseteq \text{mask}):$$
   $$\text{dp}[\text{mask} \cup \{i\}] = \max\Big(\text{dp}[\text{mask} \cup \{i\}],\, \text{dp}[\text{mask}] + \text{score}[i] \cdot (\text{bitCount}(\text{mask}) + 1)\Big)$$

---

### ✅ Why This Works

- **Topological Validity**: A node `i` can only be appended to the sequence represented by `mask` if `(mask & need[i]) == need[i]`. This bitwise operation guarantees that every prerequisite node $u \to i$ has already been selected and assigned a smaller position.
- **Optimal Substructure**: The multiplier for the next inserted node depends strictly on the total number of set bits in `mask` (`bitCount(mask) + 1`). Thus, among all topological orderings that produce the exact same set of nodes `mask`, only the one with the maximum total score (`dp[mask]`) needs to be preserved.

---

### ⏱️ Complexity

- **Time Complexity**: $\mathcal{O}(n \cdot 2^n)$
  - There are $2^n$ bitmasks.
  - For each mask, the inner loop iterates $n$ times to evaluate all candidate next nodes.
  - For $n \le 22$, $22 \cdot 2^{22} \approx 9.2 \times 10^7$ operations, which comfortably runs within standard time limits.

- **Space Complexity**: $\mathcal{O}(2^n)$
  - The DP array `dp` requires $2^n$ integers.
  - The `need` array takes $\mathcal{O}(n)$ space.

---

### 🧠 DSA Pattern

- **Dynamic Programming (Bitmask DP)**: Using bitwise integers to represent subsets of graph nodes, combined with DP state transitions to incrementally construct optimal permutations/orderings.

---

### ⚠️ Common Mistakes

1. **Bitwise Operator Precedence**: 
   - `(mask & need[i]) == need[i]` requires parentheses around `mask & need[i]` because `==` has higher precedence than `&` in Java. Your code correctly uses parentheses.
2. **0-based vs. 1-based Position Multipliers**:
   - Missing the $+1$ in `Integer.bitCount(mask) + 1` would incorrectly assign 0-based positions instead of 1-based positions.
3. **Skipping Unreachable States**:
   - Forgetting to check `if (dp[mask] == -1) continue;` could allow transitions from invalid subsets that do not form a valid topological prefix.

---

### 🚀 Optimization Notes

- **Bitwise Subgraph Prerequisites**: Representing graph prerequisites as a bitmask `need[i]` allows checking all incoming edge dependencies in $O(1)$ time via bitwise `AND` (`(mask & need[i]) == need[i]`).
- **Memory Optimization**: The solution uses a single flat `int[]` array of size $2^n$ and performs state updates in forward bitmask order, which avoids recursion overhead.
