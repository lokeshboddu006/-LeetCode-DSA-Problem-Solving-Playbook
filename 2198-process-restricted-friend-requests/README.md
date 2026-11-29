<h2><a href="https://leetcode.com/problems/process-restricted-friend-requests">Process Restricted Friend Requests</a></h2> <img src='https://img.shields.io/badge/Difficulty-Hard-red' alt='Difficulty: Hard' /><hr><p>You are given an integer <code>n</code> indicating the number of people in a network. Each person is labeled from <code>0</code> to <code>n - 1</code>.</p>

<p>You are also given a <strong>0-indexed</strong> 2D integer array <code>restrictions</code>, where <code>restrictions[i] = [x<sub>i</sub>, y<sub>i</sub>]</code> means that person <code>x<sub>i</sub></code> and person <code>y<sub>i</sub></code> <strong>cannot </strong>become <strong>friends</strong>,<strong> </strong>either <strong>directly</strong> or <strong>indirectly</strong> through other people.</p>

<p>Initially, no one is friends with each other. You are given a list of friend requests as a <strong>0-indexed</strong> 2D integer array <code>requests</code>, where <code>requests[j] = [u<sub>j</sub>, v<sub>j</sub>]</code> is a friend request between person <code>u<sub>j</sub></code> and person <code>v<sub>j</sub></code>.</p>

<p>A friend request is <strong>successful </strong>if <code>u<sub>j</sub></code> and <code>v<sub>j</sub></code> can be <strong>friends</strong>. Each friend request is processed in the given order (i.e., <code>requests[j]</code> occurs before <code>requests[j + 1]</code>), and upon a successful request, <code>u<sub>j</sub></code> and <code>v<sub>j</sub></code> <strong>become direct friends</strong> for all future friend requests.</p>

<p>Return <em>a <strong>boolean array</strong> </em><code>result</code>,<em> where each </em><code>result[j]</code><em> is </em><code>true</code><em> if the </em><code>j<sup>th</sup></code><em> friend request is <strong>successful</strong> or </em><code>false</code><em> if it is not</em>.</p>

<p><strong>Note:</strong> If <code>u<sub>j</sub></code> and <code>v<sub>j</sub></code> are already direct friends, the request is still <strong>successful</strong>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> n = 3, restrictions = [[0,1]], requests = [[0,2],[2,1]]
<strong>Output:</strong> [true,false]
<strong>Explanation:
</strong>Request 0: Person 0 and person 2 can be friends, so they become direct friends. 
Request 1: Person 2 and person 1 cannot be friends since person 0 and person 1 would be indirect friends (1--2--0).
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> n = 3, restrictions = [[0,1]], requests = [[1,2],[0,2]]
<strong>Output:</strong> [true,false]
<strong>Explanation:
</strong>Request 0: Person 1 and person 2 can be friends, so they become direct friends.
Request 1: Person 0 and person 2 cannot be friends since person 0 and person 1 would be indirect friends (0--2--1).
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> n = 5, restrictions = [[0,1],[1,2],[2,3]], requests = [[0,4],[1,2],[3,1],[3,4]]
<strong>Output:</strong> [true,false,true,false]
<strong>Explanation:
</strong>Request 0: Person 0 and person 4 can be friends, so they become direct friends.
Request 1: Person 1 and person 2 cannot be friends since they are directly restricted.
Request 2: Person 3 and person 1 can be friends, so they become direct friends.
Request 3: Person 3 and person 4 cannot be friends since person 0 and person 1 would be indirect friends (0--4--3--1).
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>2 &lt;= n &lt;= 1000</code></li>
	<li><code>0 &lt;= restrictions.length &lt;= 1000</code></li>
	<li><code>restrictions[i].length == 2</code></li>
	<li><code>0 &lt;= x<sub>i</sub>, y<sub>i</sub> &lt;= n - 1</code></li>
	<li><code>x<sub>i</sub> != y<sub>i</sub></code></li>
	<li><code>1 &lt;= requests.length &lt;= 1000</code></li>
	<li><code>requests[j].length == 2</code></li>
	<li><code>0 &lt;= u<sub>j</sub>, v<sub>j</sub> &lt;= n - 1</code></li>
	<li><code>u<sub>j</sub> != v<sub>j</sub></code></li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

The problem asks us to dynamically maintain connected components of friends while ensuring that no forbidden pairs end up in the same connected component. 

The core idea of your solution is to maintain connected components using a **Disjoint Set Union (DSU)** data structure. For every friend request `[u, v]`:
1. Check which connected component `u` belongs to (`pu`) and which `v` belongs to (`pv`).
2. If `u` and `v` are already in the same component (`pu == pv`), the request is trivially valid and changes nothing.
3. If they are in different components, check every restriction `[r0, r1]`. A restriction is violated if merging component `pu` and component `pv` would bring `r0` and `r1` into the exact same component.
4. If no restriction is violated, perform the merge using DSU `unite` and approve the request; otherwise, reject it without modifying the DSU structure.

---

### 🔍 Approach

1. **DSU Initialization**:
   - Create `parent` array where `parent[i] = i` initially (each person is in their own component).
   - Create `rank` array of size `n` initialized to 0 to balance trees during unions.

2. **Processing Friend Requests**:
   - Loop through each request `requests[i] = [u, v]`.
   - Find the root representative of `u` (`pu`) and `v` (`pv`) using `find(parent, u)` and `find(parent, v)`.
   
3. **Already Connected Check**:
   - If `pu == pv`, `u` and `v` are already part of the same group. Setting `ans[i] = true` and continuing directly is safe because no new connection is formed.

4. **Restriction Validation**:
   - Set a flag `ok = true`.
   - Loop through each pair `r` in `restrictions`:
     - Find the root representatives `x = find(parent, r[0])` and `y = find(parent, r[1])`.
     - Check if merging component `pu` and component `pv` would merge `x` and `y`.
     - This happens if `x` belongs to component `pu` and `y` belongs to component `pv` (or vice versa).
     - If `(x == pu && y == pv) || (x == pv && y == pu)` is true, setting `ok = false` and breaking out of the loop prevents an invalid connection.

5. **Merge or Reject**:
   - If `ok` is `true`, call `unite(parent, rank, u, v)` to actually join the two sets and set `ans[i] = true`.
   - If `ok` is `false`, keep the DSU unchanged and set `ans[i] = false`.

6. **DSU Helper Functions**:
   - `find`: Uses iterative path halving (`parent[x] = parent[parent[x]]`) to compress the tree path.
   - `unite`: Uses union by rank to attach the shorter tree under the root of the taller tree.

---

### 🧩 Algorithm

#### DSU Find (with Path Halving)
- `while parent[x] != x`:
  - `parent[x] = parent[parent[x]]`
  - `x = parent[x]`
- Return `x`

#### Processing Logic
- For each request `[u, v]`:
  - `pu = find(u)`, `pv = find(v)`
  - If `pu == pv`, set `ans[i] = true`.
  - Else:
    - `ok = true`
    - For each `[r0, r1]` in `restrictions`:
      - `rx = find(r0)`, `ry = find(r1)`
      - If `(rx == pu && ry == pv) || (rx == pv && ry == pu)`:
        - `ok = false`; break
    - If `ok`:
      - `unite(u, v)`
      - `ans[i] = true`
    - Else:
      - `ans[i] = false`

---

### ✅ Why This Works

- **Component Representative Equivalence**: In a DSU, every element in a component shares the same root representative. Therefore, merging person `u` and person `v` is identical to merging component `pu` and component `pv`.
- **Pre-Validation Prevents Illegal Merges**: By testing all restrictions *before* modifying the DSU state, the implementation guarantees that invalid unions are never executed.
- **Safety of Direct Friends**: If `pu == pv`, the two people are already connected directly or indirectly. Granting the request adds no new indirect paths, so no restriction can be newly violated.

---

### ⏱️ Complexity

- **Time Complexity**: 
  - Let $M$ be the number of requests and $R$ be the number of restrictions.
  - For each request, if $pu \neq pv$, the code loops over all $R$ restrictions. Inside the loop, it calls `find` twice per restriction.
  - The `find` operation with path halving takes near-constant time $O(\alpha(N))$.
  - Thus, for each request, validation takes $O(R \cdot \alpha(N))$ time.
  - Total Time Complexity: $\mathcal{O}(M \cdot R \cdot \alpha(N))$, where $\alpha$ is the Inverse Ackermann function. Given $M, R \le 1000$, $M \cdot R \approx 10^6$ operations, which easily runs within time limits.

- **Space Complexity**: $\mathcal{O}(N)$ to store the `parent` and `rank` arrays, plus $\mathcal{O}(M)$ for the boolean output array.

---

### 🧠 DSA Pattern

- **Disjoint Set Union (DSU) / Union-Find**: Used with both **Path Compression (Path Halving)** and **Union by Rank** optimizations.

---

### ⚠️ Common Mistakes

1. **Checking raw node IDs instead of component roots**: Checking `if (r[0] == u && r[1] == v)` instead of comparing their `find()` representatives would fail to detect indirect restriction violations. Your code correctly calls `find()` on restriction elements.
2. **Modifying DSU state before validation**: Mutating `parent` pointers before checking all restrictions would corrupt the components if a restriction is later violated. Your code correctly performs all checks first and only calls `unite` if `ok` remains `true`.
3. **Forgetting symmetric check**: A restriction `[x, y]` is violated if `(x == pu && y == pv)` OR `(x == pv && y == pu)`. Missing one direction would lead to wrong answers.

---

### 🚀 Optimization Notes

- **Current Implementation Efficiency**: Given the problem constraints ($N, M, R \le 1000$), your approach of checking all $R$ restrictions per request is simple, clean, and well within execution limits.
- **Path Halving**: Your `find` method uses `parent[x] = parent[parent[x]]`, which reduces tree height inline during traversal without needing extra recursive stack frames.
- **No Undo Stack Needed**: Because you only call `unite()` after confirming the request is valid, you don't need a rollback mechanism (undo stack) for DSU merges.
