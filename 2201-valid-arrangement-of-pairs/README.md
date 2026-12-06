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

The problem requires arranging all given pairs into a continuous chain where the second element of each pair matches the first element of the next pair. In graph terms, each pair `[u, v]` represents a directed edge from vertex `u` to vertex `v`, and the problem asks for an **Eulerian Path** (a path that visits every edge in the graph exactly once).

Instead of building the standard graph (from start to end) and running Hierholzer's algorithm from the starting node, your solution builds the **reverse graph** (mapping `end -> start`) and starts from the **end vertex** of the path (where `in-degree > out-degree`). 

By performing Hierholzer's algorithm in reverse:
1. You backtrack when a node has no remaining incoming edges.
2. The order in which edges are finalized (popped off the stack) naturally builds the valid arrangement in **forward order** directly into the result array without needing to reverse the output at the end.

---

### 🔍 Approach

1. **Build the Reverse Graph and Count Degrees:**
   - `into`: A `Map<Integer, Deque<Integer>>` where the key is an `end` node (`p[1]`) and the value is a stack (`ArrayDeque`) of `start` nodes (`p[0]`) pointing to it. This represents the incoming edges to each vertex.
   - `exits`: A `Map<Integer, Integer>` counting the out-degree (number of outgoing edges) for each node `p[0]`.

2. **Identify the Ending Vertex (`last`):**
   - Initialize `last = pairs[0][1]` as a fallback (valid if the graph forms a closed Eulerian circuit).
   - Iterate over `into.entrySet()`. The size of the `Deque` associated with key `k` is the **in-degree** of vertex `k`.
   - If `in_degree > out_degree` (`e.getValue().size() > exits.getOrDefault(e.getKey(), 0)`), this vertex must be the destination of the Eulerian path. Assign `last = e.getKey()` and break early.

3. **Hierholzer's Algorithm on Reverse Graph:**
   - Maintain a stack `stack` initialized with `last`.
   - Maintain a pointer `n = 0` to fill `ans[n++]`.
   - While `stack` is not empty:
     - Inspect the top node `stack.peek()`. Look up its incoming edges in `into`.
     - If there are remaining incoming edges (`starts != null && !starts.isEmpty()`), pop an incoming node from `starts` and push it onto `stack`.
     - If no incoming edges remain, pop the node `a` from `stack`. If `stack` is still not empty, `[a, stack.peek()]` forms a valid pair in forward order! Place `new int[] {a, stack.peek()}` into `ans[n++]`.

4. **Return Result:**
   - Return `ans`.

---

### 🧩 Algorithm

#### Hierholzer's Algorithm (Reverse Traversal)

1. **Graph Inversion & Degree Count:**
   $$\text{into}[v] \leftarrow \text{stack of incoming neighbors } u \text{ for edge } (u, v)$$
   $$\text{exits}[u] \leftarrow \text{out-degree of } u$$

2. **Terminal Node Search:**
   $$\text{last} = \text{vertex } v \text{ such that } \text{in-degree}(v) > \text{out-degree}(v) \quad (\text{or default to } pairs[0][1])$$

3. **Reverse Post-Order Edge Construction:**
   - Push `last` to `stack`.
   - While `stack` non-empty:
     - `curr = stack.peek()`
     - If `into[curr]` has edges:
       - `prev = into[curr].pop()`
       - `stack.push(prev)`
     - Else:
       - `a = stack.pop()`
       - If `stack` non-empty:
         - `ans[n++] = [a, stack.peek()]`

---

### ✅ Why This Works

- **Eulerian Path Property:** A directed graph has an Eulerian path ending at vertex $E$ if and only if $\text{in-degree}(E) - \text{out-degree}(E) = 1$ (or all vertices have $\text{in-degree} = \text{out-degree}$ for a circuit). Finding this node guarantees starting at the correct terminal node for the reverse traversal.
- **Direct Output Generation:** Standard Hierholzer's algorithm explores forward edges and outputs vertices in reverse post-order (requiring an array reversal). Because your code traverses incoming edges backwards starting from the destination node, post-order popping naturally generates edges in the correct forward sequence `[a, stack.peek()]`, filling `ans` sequentially from left to right.

---

### ⏱️ Complexity

- **Time Complexity:** $\mathcal{O}(V + E)$
  - Constructing `into` and `exits` takes $\mathcal{O}(E)$ time where $E = \text{pairs.length}$.
  - Finding `last` takes $\mathcal{O}(V)$ time by iterating over map entries.
  - In the traversal loop, every edge is pushed to and popped from `into` exactly once, and pushed/popped from `stack` at most twice.
  - Overall time complexity is linear: $\mathcal{O}(V + E)$.

- **Space Complexity:** $\mathcal{O}(V + E)$
  - `into` map stores all $E$ directed edges across its deques.
  - `exits` map stores up to $V$ distinct start vertices.
  - `stack` can hold up to $E + 1$ elements in the worst case.
  - `ans` array requires $\mathcal{O}(E)$ space.

---

### 🧠 DSA Pattern

- **Graph / Eulerian Path (Hierholzer's Algorithm)**
- **Reverse Graph Traversal (DFS via explicit Stack)**

---

### ⚠️ Common Mistakes

1. **Confusing Edge Directions:**
   - Notice that `into` maps `p[1]` (end node) to `p[0]` (start node). Misinterpreting `into` as a standard adjacency list (`start -> end`) would break the reverse Eulerian path traversal logic.
2. **Missing Circuit Fallback:**
   - If the graph forms an Eulerian circuit (where every vertex has $\text{in-degree} == \text{out-degree}$), no vertex will satisfy `in_degree > out_degree`. Setting `last = pairs[0][1]` as the default ensures the algorithm correctly starts from a valid node in circuits.
3. **Array Indexing during Stack Pop:**
   - When popping `a = stack.pop()`, checking `if (!stack.isEmpty())` is essential before reading `stack.peek()`. The very last node popped will leave the stack empty, representing the end of the entire traversal.

---

### 🚀 Optimization Notes

- **No Output Reversal Needed:** By reversing the graph representation and running Hierholzer's algorithm from the destination vertex, this implementation completely avoids reversing the result array, saving an extra $\mathcal{O}(E)$ pass over the answer list.
- **ArrayDeque Performance:** Using `ArrayDeque` for both adjacency stacks (`into.get(...)`) and the traversal stack provides fast amortized $\mathcal{O}(1)$ push and pop operations without memory overhead compared to `LinkedList`.
