<h2><a href="https://leetcode.com/problems/course-schedule">Course Schedule</a></h2> <img src='https://img.shields.io/badge/Difficulty-Medium-orange' alt='Difficulty: Medium' /><hr><p>There are a total of <code>numCourses</code> courses you have to take, labeled from <code>0</code> to <code>numCourses - 1</code>. You are given an array <code>prerequisites</code> where <code>prerequisites[i] = [a<sub>i</sub>, b<sub>i</sub>]</code> indicates that you <strong>must</strong> take course <code>b<sub>i</sub></code> first if you want to take course <code>a<sub>i</sub></code>.</p>

<ul>
	<li>For example, the pair <code>[0, 1]</code>, indicates that to take course <code>0</code> you have to first take course <code>1</code>.</li>
</ul>

<p>Return <code>true</code> if you can finish all courses. Otherwise, return <code>false</code>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> numCourses = 2, prerequisites = [[1,0]]
<strong>Output:</strong> true
<strong>Explanation:</strong> There are a total of 2 courses to take. 
To take course 1 you should have finished course 0. So it is possible.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> numCourses = 2, prerequisites = [[1,0],[0,1]]
<strong>Output:</strong> false
<strong>Explanation:</strong> There are a total of 2 courses to take. 
To take course 1 you should have finished course 0, and to take course 0 you should also have finished course 1. So it is impossible.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= numCourses &lt;= 2000</code></li>
	<li><code>0 &lt;= prerequisites.length &lt;= 5000</code></li>
	<li><code>prerequisites[i].length == 2</code></li>
	<li><code>0 &lt;= a<sub>i</sub>, b<sub>i</sub> &lt; numCourses</code></li>
	<li>All the pairs prerequisites[i] are <strong>unique</strong>.</li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

The code models course prerequisites as a **Directed Graph**. Each course is a node, and an edge is drawn from a prerequisite course (`pre[1]`) to the course that depends on it (`pre[0]`).

The key observation is that you can finish all courses if and only if there are **no circular dependencies** in the graph. A circular dependency means there is a directed cycle (e.g., Course A needs Course B, which needs Course C, which needs Course A).

To detect cycles, the solution uses **Depth-First Search (DFS)** while keeping track of two states:
1. Courses that have been visited at any point (`vis`).
2. Courses that are currently in the **active path** (the current DFS call stack) (`path`).

If DFS encounters a node that is already in the active `path`, a cycle exists, making it impossible to finish all courses.

---

### 🔍 Approach

1. **Adjacency List Construction**:
   - Creates a list of lists `adj` of size `numCourses`.
   - Iterates through the `prerequisites` array and adds a directed edge from `pre[1]` to `pre[0]`.

2. **Tracking Arrays**:
   - `boolean[] vis`: Marks nodes that have been fully processed across all DFS calls to avoid re-visiting them.
   - `boolean[] path`: Marks nodes currently in the active recursion call stack for cycle detection.

3. **Outer Loop**:
   - Loops through every course `i` from `0` to `numCourses - 1`.
   - If course `i` has not been visited (`!vis[i]`), it launches a `dfs`.
   - If `dfs` returns `true` (meaning a cycle was found), `canFinish` immediately returns `false`.

4. **Recursive DFS Helper (`dfs`)**:
   - Marks the current `node` as visited (`vis[node] = true`) and adds it to the active path (`path[node] = true`).
   - Iterates through all outgoing neighbors `next` of `node`:
     - If `next` has not been visited, recursively calls `dfs`. If that call returns `true`, a cycle was found in the subtree, so it returns `true`.
     - Else if `path[next]` is `true`, it means `next` is already in the current recursion stack (a back-edge exists), confirming a cycle. It returns `true`.
   - If no cycle is found after checking all neighbors, it backtracks by removing `node` from the active path (`path[node] = false`) and returns `false`.

5. **Final Result**:
   - If all nodes are processed without detecting any cycles, returns `true`.

---

### 🧩 Algorithm

- **Graph Model**: Directed Graph represented as an adjacency list.
- **Cycle Detection State Machine**:
  - `!vis[node]`: Unvisited node.
  - `vis[node] && path[node]`: Node is currently being visited (in recursion stack). Back-edge detected if re-encountered $\rightarrow$ **Cycle Found**.
  - `vis[node] && !path[node]`: Node was completely explored in a prior DFS run and proved cycle-free. Safe to skip.

---

### ✅ Why This Works

- **Back-Edge Detection**: In a directed graph, a cycle exists if and only if DFS finds a back-edge to an ancestor in the current recursion stack. The `path` array accurately tracks current ancestors.
- **Pruning with `vis`**: Once a node and all its reachable paths are verified to be cycle-free, `vis[node]` remains `true` while `path[node]` becomes `false`. Any future traversal reaching `node` can immediately skip it because it was already proven not to lead to a cycle.

---

### ⏱️ Complexity

- **Time Complexity**: $\mathcal{O}(V + E)$, where $V = \text{numCourses}$ and $E = \text{prerequisites.length}$.
  - Building the adjacency list takes $\mathcal{O}(E)$ time.
  - Each node ($V$) and each edge ($E$) is traversed at most once during DFS because visited nodes are never re-explored.

- **Space Complexity**: $\mathcal{O}(V + E)$.
  - Adjacency list storage: $\mathcal{O}(V + E)$.
  - `vis` and `path` arrays: $\mathcal{O}(V)$.
  - Call stack depth for recursion: $\mathcal{O}(V)$ in the worst-case (a linear graph).

---

### 🧠 DSA Pattern

- **Graph** (Directed Graph)
- **DFS (Depth-First Search)** for Cycle Detection / Topological Sorting check

---

### ⚠️ Common Mistakes

1. **Forgetting to unmark `path[node]` (Backtracking step)**:
   - If `path[node] = false;` is forgotten before returning from `dfs`, nodes from previous non-cyclic branches remain marked in `path`, causing false-positive cycle reports on separate branches.

2. **Using only one boolean array instead of two**:
   - Using only a single `vis` array without a separate `path` array makes it impossible to distinguish between a node visited in the *current active path* vs. a node visited in a *previously completed path*.

3. **Not handling disconnected components**:
   - The outer loop over `0` to `numCourses - 1` ensures that even if the prerequisite graph has disconnected subgraphs or isolated nodes, every component is checked.

---

### 🚀 Optimization Notes

- The submitted solution is already **optimal** in both time ($\mathcal{O}(V + E)$) and space ($\mathcal{O}(V + E)$).
- Memory allocation for `vis` and `path` arrays is minimal ($\mathcal{O}(V)$).
- Pruning via `vis` ensures optimal linear traversal runtime.
