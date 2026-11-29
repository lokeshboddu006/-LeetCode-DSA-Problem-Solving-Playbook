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

The core idea of your solution is to track friend connections using a **Disjoint Set Union (DSU) / Union-Find** data structure.

When a friend request arrives between person `u` and person `v`:
1. You identify the representative "leader" (component root) of `u`'s set and `v`'s set.
2. If `u` and `v` already belong to the same component (`pu == pv`), they are already connected directly or indirectly. Merging them changes nothing, so the request is safely accepted.
3. If they belong to different components (`pu != pv`), merging their components would connect every person in `u`'s component with every person in `v`'s component. Before actually merging them, you iterate through all restrictions to verify if any restricted pair has one person in `u`'s component and the other in `v`'s component.
4. If a restriction would be broken, you decline the request (`false`) and leave the components unchanged. Otherwise, you perform the union (`unite`) and accept the request (`true`).

### 🔍 Approach

1. **Initialization**:
   - `parent`: An array of size `n` initialized so each person is initially in their own independent set (`parent[i] = i`).
   - `rank`: An array of size `n` initialized to `0` for Union by Rank optimization.
   - `ans`: A boolean array of size `requests.length` to store the result of each request.

2. **Processing Each Request**:
   - For each request `[u, v]`:
     - Calculate `pu = find(parent, u)` and `pv = find(parent, v)`.
     - **Already Connected Check**: If `pu == pv`, set `ans[i] = true` and proceed to the next request immediately.
     - **Restriction Check**: Loop through every restriction `r` in `restrictions`:
       - Find the root of both restricted individuals: `x = find(parent, r[0])` and `y = find(parent, r[1])`.
       - Check if one endpoint belongs to component `pu` and the other belongs to component `pv`:
         `((x == pu && y == pv) || (x == pv && y == pu))`
       - If this condition is met, merging `pu` and `pv` would violate this restriction. Set `ok = false` and `break`.
     - **Update State**:
       - If `ok` is `true`, call `unite(parent, rank, u, v)` to merge the sets and record `ans[i] = true`.
       - If `ok` is `false`, leave DSU untouched and record `ans[i] = false`.

3. **DSU Helper Methods**:
   - `find`: Uses an iterative loop with **Path Halving** (`parent[x] = parent[parent[x]]`) to compress the path towards the root.
   - `unite`: Uses **Union by Rank** to attach the tree with smaller rank under the root of the tree with larger rank, incrementing rank when both are equal.

### 🧩 Algorithm

- **Disjoint Set Union (DSU) with Path Halving and Union by Rank**:
  
- **Validation Invariant**:
  For a request between different components $pu$ and $pv$, the request is valid if and only if:
  $$\forall [r_0, r_1] \in \text{restrictions}, \quad \text{find}(r_0) \neq pu \lor \text{find}(r_1) \neq pv$$
  $$\text{and}$$
  $$\forall [r_0, r_1] \in \text{restrictions}, \quad \text{find}(r_0) \neq pv \lor \text{find}(r_1) \neq pu$$

### ✅ Why This Works

- **Preservation of Invariants**: Because you validate the potential merge against every restriction *before* performing `unite`, the DSU structure is guaranteed to never contain any pair of restricted individuals in the same component.
- **Direct/Indirect Connectivity**: DSU roots accurately capture transitive connectivity. Checking if restriction roots match $\{pu, pv\}$ correctly catches both direct and indirect restriction violations.
- **Idempotence**: If `pu == pv`, the two people are already connected. Accepting the request does not add any new connectivity, so no existing restrictions could possibly be violated.

### ⏱️ Complexity

- **Time Complexity**: $O(M \times K \cdot \alpha(N))$
  - $M$ = number of requests (`requests.length`), $K$ = number of restrictions (`restrictions.length`), $N$ = number of people (`n`).
  - For each of the $M$ requests, you scan up to $K$ restrictions and perform `find` operations on their endpoints.
  - The amortized time per `find` / `unite` operation with path halving and union by rank is $O(\alpha(N))$, where $\alpha$ is the Inverse Ackermann function (practically $O(1)$).
  - Given $M, K \le 1000$, total operations are roughly $\approx 10^6$, which easily executes within execution limits.
  
- **Space Complexity**: $O(N + M)$
  - $O(N)$ auxiliary space for the `parent` and `rank` arrays.
  - $O(M)$ space for the return array `ans`.

### 🧠 DSA Pattern

- **Disjoint Set Union (DSU) / Union-Find** (with Path Compression / Halving and Union by Rank)

### ⚠️ Common Mistakes

1. **Order of Operations (Premature Union)**:
   If `unite` were called before running the restriction loop, the DSU state would be mutated prematurely, making rollback difficult if a restriction was violated. Your code correctly validates first and only unites if `ok` is `true`.

2. **Checking Only One Direction of Restriction**:
   A restriction $[r_0, r_1]$ is directional in syntax but undirected in meaning. Checking only `(x == pu && y == pv)` without `(x == pv && y == pu)` would miss cases where $r_0$ is in $pv$ and $r_1$ is in $pu$. Your code handles both directions correctly.

3. **Modifying `parent` array while traversing**:
   Using recursive path compression without care can sometimes exceed call stack limits. Your implementation uses an iterative `while` loop with path halving (`parent[x] = parent[parent[x]]`), which avoids recursion depth issues completely.

### 🚀 Optimization Notes

- The implementation is clean and optimal for the given constraints ($N, M, K \le 1000$).
- The combination of **Path Halving** in `find()` and **Union by Rank** in `unite()` ensures near-constant time operations on the DSU.
- No further structural changes are needed as the code completes well within the time limit.
