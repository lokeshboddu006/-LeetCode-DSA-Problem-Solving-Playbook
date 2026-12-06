<h2><a href="https://leetcode.com/problems/valid-arrangement-of-pairs">Valid Arrangement of Pairs</a></h2> <img src='https://img.shields.io/badge/Difficulty-Hard-red' alt='Difficulty: Hard' /><hr><p>You are given a <strong>0-indexed</strong> 2D integer array <code>pairs</code> where <code>pairs[i] = [start<sub>i</sub>, end<sub>i</sub>]</code>. An arrangement of <code>pairs</code> is <strong>valid</strong> if for every index <code>i</code> where <code>1 &lt;= i &lt; pairs.length</code>, we have <code>end<sub>i-1</sub> == start<sub>i</sub></code>.</p>

<p>Return <em><strong>any</strong> valid arrangement of </em><code>pairs</code>.</p>

<p><strong>Note:</strong> The inputs will be generated such that there exists a valid arrangement of <code>pairs</code>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> pairs = [[5,1],[4,5],[11,9],[9,4]]
<strong>Output:</strong> [[11,9],[9,4],[4,5],[5,1]]
<strong>Explanation:
</strong>This is a valid arrangement since end<sub>i-1</sub> always equals start<sub>i</sub>.
end<sub>0</sub> = 9 == 9 = start<sub>1</sub> 
end<sub>1</sub> = 4 == 4 = start<sub>2</sub>
end<sub>2</sub> = 5 == 5 = start<sub>3</sub>
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> pairs = [[1,3],[3,2],[2,1]]
<strong>Output:</strong> [[1,3],[3,2],[2,1]]
<strong>Explanation:</strong>
This is a valid arrangement since end<sub>i-1</sub> always equals start<sub>i</sub>.
end<sub>0</sub> = 3 == 3 = start<sub>1</sub>
end<sub>1</sub> = 2 == 2 = start<sub>2</sub>
The arrangements [[2,1],[1,3],[3,2]] and [[3,2],[2,1],[1,3]] are also valid.
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> pairs = [[1,2],[1,3],[2,1]]
<strong>Output:</strong> [[1,2],[2,1],[1,3]]
<strong>Explanation:</strong>
This is a valid arrangement since end<sub>i-1</sub> always equals start<sub>i</sub>.
end<sub>0</sub> = 2 == 2 = start<sub>1</sub>
end<sub>1</sub> = 1 == 1 = start<sub>2</sub>
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= pairs.length &lt;= 10<sup>5</sup></code></li>
	<li><code>pairs[i].length == 2</code></li>
	<li><code>0 &lt;= start<sub>i</sub>, end<sub>i</sub> &lt;= 10<sup>9</sup></code></li>
	<li><code>start<sub>i</sub> != end<sub>i</sub></code></li>
	<li>No two pairs are exactly the same.</li>
	<li>There <strong>exists</strong> a valid arrangement of <code>pairs</code>.</li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

The problem asks us to arrange a set of directed pairs `[start, end]` such that every adjacent pair shares a common node (`end_{i-1} == start_i`). In graph theory, each pair represents a directed edge from `start` to `end`. Ordering all pairs such that every pair is used exactly once corresponds to finding an **Eulerian Path** in a directed graph.

Your solution builds the graph, determines the correct starting vertex by tracking node degree balances, and then uses an iterative version of **Hierholzer's Algorithm** to traverse all edges exactly once and reconstruct the valid sequence of edges in reverse order.

---

### 🔍 Approach

1. **Graph Construction and Degree Balance**:
   - You use a `Map<Integer, Deque<Integer>> adj` to represent the adjacency list of directed edges.
   - You use a `Map<Integer, Integer> balance` to track `outDegree - inDegree` for each node:
     - Increment `balance[u]` for `start` node `edge[0]`.
     - Decrement `balance[v]` for `end` node `edge[1]`.

2. **Identifying the Start Node**:
   - You default `start` to `pairs[0][0]`.
   - You iterate through the `balance` map. If any node has a net out-degree balance of `1` (`outDegree - inDegree == 1`), that node must be the start of the Eulerian Path, so you set `start` to that key and break early.

3. **Iterative Hierholzer's Algorithm with Stack**:
   - You initialize an explicit stack `st` with `st.push(start)`.
   - You set `write_idx = pairs.length - 1` to fill the `result` matrix from right to left (back-to-front).
   - You use `prev_node` and `has_prev` to keep track of the node popped in the previous step.

4. **Traversal and Edge Construction**:
   - In the `while (!st.isEmpty())` loop:
     - Peek the top node `curr`.
     - If `curr` has unused outgoing edges in `adj.get(curr)`, pop one outgoing neighbor `next` and push `next` onto `st`.
     - If `curr` has no remaining outgoing edges, pop `curr` from `st`.
     - When a node is popped from `st`, it means we have exhausted all paths from it and are backtracking. Consecutive popped vertices `curr` and `prev_node` form a directed edge `[curr, prev_node]` in reverse path order.
     - You place `[curr, prev_node]` into `result[write_idx--]`.

---

### 🧩 Algorithm

- **Graph Structure**: Adjacency list stored via `HashMap<Integer, Deque<Integer>>`.
- **Node Degree Rule**:
  $$\text{balance}[u] = \text{outDegree}(u) - \text{inDegree}(u)$$
- **Start Node Selection**:
  $$\text{start} = \begin{cases} u & \text{if } \text{balance}[u] = 1 \\ \text{pairs}[0][0] & \text{otherwise} \end{cases}$$
- **Hierholzer's Euler Path Traversal**:
  1. Push `start` to stack `st`.
  2. While `st` is non-empty:
     - If `st.peek()` has outgoing edges: consume edge $(u \to v)$, push $v$ onto `st`.
     - Else: pop $u$ from `st`. The order of popped vertices corresponds to the reversed Eulerian path sequence.
  3. Form edge $[u, \text{prev}]$ upon backtrack and insert at `result[write_idx--]`.

---

### ✅ Why This Works

1. **Correct Starting Point**:
   - In a directed Eulerian path, either all nodes have equal in-degree and out-degree (Eulerian Circuit), or exactly one node has $\text{outDegree} - \text{inDegree} = 1$ (the start node) and one node has $\text{inDegree} - \text{outDegree} = 1$ (the end node). By picking the node with `balance == 1`, the traversal correctly starts from the true beginning of the path.

2. **Hierholzer's Algorithm Correctness**:
   - By popping edges out of the adjacency deque as they are traversed, every edge is visited exactly once.
   - When a vertex runs out of outgoing edges, it must be part of the final path tail or a completed cycle. Backtracking pops nodes in reverse path order.

3. **Right-to-Left Result Reconstruction**:
   - Since nodes finish traversal in reverse order (from sink/destination back to source), building the edge `[curr, prev_node]` and writing it at index `write_idx--` automatically restores the correct forward Eulerian path.

---

### ⏱️ Complexity

- **Time Complexity**: $\mathcal{O}(V + E)$
  - $E = \text{pairs.length}$, $V \le 2E$ (number of distinct nodes).
  - Graph construction takes $\mathcal{O}(E)$.
  - Finding the start node takes $\mathcal{O}(V)$ time searching through the `balance` map.
  - The stack operations visit each edge and node a constant number of times.
  - Total Time: $\mathcal{O}(V + E)$.

- **Space Complexity**: $\mathcal{O}(V + E)$
  - `adj` map stores $E$ total edges across $V$ keys.
  - `balance` map stores up to $V$ key-value pairs.
  - Explicit stack `st` holds at most $E + 1$ nodes.
  - `result` array requires $\mathcal{O}(E)$ space.

---

### 🧠 DSA Pattern

- **Graph / Directed Graph**
- **Eulerian Path (Hierholzer's Algorithm)**
- **Explicit Stack / Iterative DFS**
- **Hashing (HashMap)**

---

### ⚠️ Common Mistakes

1. **Assuming Node Values are $0 \dots N$**:
   - Node values can be up to $10^9$. Your code correctly handles non-contiguous, large node values by using `Map<Integer, Deque<Integer>>` instead of flat arrays.

2. **Stack Overflow via Recursion**:
   - Recursively implementing Hierholzer's algorithm on graph sizes up to $10^5$ edges can cause a `StackOverflowError` in Java. Your code avoids this completely by using an explicit `ArrayDeque<Integer>` as an iterative stack `st`.

3. **Reversing Edges Incorrectly**:
   - When backtracking, nodes are processed in reverse order. Reconstructing edges forward instead of backward or writing into `result` left-to-right without reversing would result in an invalid sequence. Your code handles this correctly via `write_idx--` and `[curr, prev_node]`.

---

### 🚀 Optimization Notes

- **Optimal Time Complexity**: The solution runs in linear time $\mathcal{O}(V + E)$, which is optimal for Eulerian Path problems.
- **Fast Stack Implementation**: Using `ArrayDeque` instead of `java.util.Stack` avoids synchronization overhead.
- **In-Place Output Construction**: Inserting edges directly into `result` from right to left (`write_idx--`) avoids needing a separate `Collections.reverse()` step after the Eulerian path is computed.
