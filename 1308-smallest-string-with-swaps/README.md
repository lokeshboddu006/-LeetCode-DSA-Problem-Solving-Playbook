<h2><a href="https://leetcode.com/problems/smallest-string-with-swaps">Smallest String With Swaps</a></h2> <img src='https://img.shields.io/badge/Difficulty-Medium-orange' alt='Difficulty: Medium' /><hr><p>You are given a string <code>s</code>, and an array of pairs of indices in the string&nbsp;<code>pairs</code>&nbsp;where&nbsp;<code>pairs[i] =&nbsp;[a, b]</code>&nbsp;indicates 2 indices(0-indexed) of the string.</p>

<p>You can&nbsp;swap the characters at any pair of indices in the given&nbsp;<code>pairs</code>&nbsp;<strong>any number of times</strong>.</p>

<p>Return the&nbsp;lexicographically smallest string that <code>s</code>&nbsp;can be changed to after using the swaps.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> s = &quot;dcab&quot;, pairs = [[0,3],[1,2]]
<strong>Output:</strong> &quot;bacd&quot;
<strong>Explaination:</strong> 
Swap s[0] and s[3], s = &quot;bcad&quot;
Swap s[1] and s[2], s = &quot;bacd&quot;
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> s = &quot;dcab&quot;, pairs = [[0,3],[1,2],[0,2]]
<strong>Output:</strong> &quot;abcd&quot;
<strong>Explaination: </strong>
Swap s[0] and s[3], s = &quot;bcad&quot;
Swap s[0] and s[2], s = &quot;acbd&quot;
Swap s[1] and s[2], s = &quot;abcd&quot;</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> s = &quot;cba&quot;, pairs = [[0,1],[1,2]]
<strong>Output:</strong> &quot;abc&quot;
<strong>Explaination: </strong>
Swap s[0] and s[1], s = &quot;bca&quot;
Swap s[1] and s[2], s = &quot;bac&quot;
Swap s[0] and s[1], s = &quot;abc&quot;
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= s.length &lt;= 10^5</code></li>
	<li><code>0 &lt;= pairs.length &lt;= 10^5</code></li>
	<li><code>0 &lt;= pairs[i][0], pairs[i][1] &lt;&nbsp;s.length</code></li>
	<li><code>s</code>&nbsp;only contains lower case English letters.</li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

If index `a` can be swapped with index `b`, they belong to the same connected component. Because swaps can be performed any number of times, transitivity applies: any character within a connected component can be moved to any position occupied by that same component.

To get the lexicographically smallest string, you want the smallest available characters placed at the smallest available indices. Therefore, the problem reduces to:
1. Finding all connected groups of indices.
2. Sorting the characters present within each connected group.
3. Placing the sorted characters back into the component's indices in ascending index order.

Your code uses a **Disjoint Set Union (DSU)** data structure to identify these connected components efficiently.

---

### 🔍 Approach

1. **DSU Initialization**:
   - An array `parent` of size `n` (string length) is created where each index initially points to itself (`parent[i] = i`).

2. **Connecting Swappable Indices**:
   - The code iterates through each pair `[u, v]` in `pairs` and calls `union(u, v)`.
   - `union` connects the sets containing `u` and `v` by pointing the root of `u` to the root of `v`.

3. **Grouping Indices by Root**:
   - The code iterates from index `0` to `n - 1`.
   - For each index `i`, `find(i)` is called to determine its component root.
   - A `HashMap<Integer, List<Integer>>` called `groups` maps each root index to the list of string indices that belong to that component.

4. **Sorting and Building the Answer**:
   - An array `ans` is initialized with `s.toCharArray()`.
   - For each connected group of indices (`idxs`):
     - Collect the characters at those indices into `chars`.
     - `Collections.sort(idxs)` sorts the index list (though indices were already added in increasing order).
     - `Collections.sort(chars)` sorts the characters alphabetically.
     - Place `chars[i]` back into `ans` at position `idxs[i]`.
   - Convert `ans` back into a String and return it.

5. **Helper Methods**:
   - `find(int x)`: Recursively finds the representative root of `x` while applying **path compression** (`parent[x] = find(parent[x])`) to flatten the tree structure.
   - `union(int a, int b)`: Finds the root of `a` and sets its parent to the root of `b`.

---

### 🧩 Algorithm

#### Disjoint Set Union (DSU) Operations
- **Find with Path Compression**:
  $$\text{find}(x) = \begin{cases} x & \text{if } \text{parent}[x] = x \\ \text{parent}[x] = \text{find}(\text{parent}[x]) & \text{otherwise} \end{cases}$$
- **Union**:
  $$\text{parent}[\text{find}(a)] = \text{find}(b)$$

#### Component Sorting Logic
For each component $C$:
$$\text{ans}[\text{idxs}[i]] = \text{chars}[i] \quad \forall \, 0 \le i < |C|$$
where $\text{idxs}$ contains sorted indices of component $C$ and $\text{chars}$ contains sorted characters at those indices.

---

### ✅ Why This Works

- **Correctness of Graph Equivalence**: Any two indices connected via a chain of swaps can exchange characters arbitrarily without affecting other indices outside their component. Union-Find correctly partitions all indices into these independent equivalence classes.
- **Greedy Correctness**: To minimize a string lexicographically, smaller characters must appear at earlier positions. Sorting characters within each component independently guarantees that the smallest possible character is assigned to the smallest available index in that component.

---

### ⏱️ Complexity

- **Time Complexity**: $\mathcal{O}(N \log N + P \cdot \alpha(N))$
  - **DSU Operations**: Processing $P$ pairs takes $\mathcal{O}(P \cdot \alpha(N))$ time, where $\alpha$ is the Inverse Ackermann function.
  - **Grouping**: Iterating through $N$ indices takes $\mathcal{O}(N \cdot \alpha(N))$ time.
  - **Sorting**: Across all components, sorting characters takes $\mathcal{O}(N \log N)$ in the worst case (if all characters belong to a single component of size $N$). Sorting indices takes $\mathcal{O}(N \log N)$ (or $\mathcal{O}(N)$ since they are already in order).
  - Total Time: $\mathcal{O}(N \log N + P \cdot \alpha(N))$ where $N$ is `s.length()` and $P$ is `pairs.size()`.

- **Space Complexity**: $\mathcal{O}(N)$
  - `parent` array requires $\mathcal{O}(N)$ space.
  - `groups` HashMap stores a total of $N$ indices across all lists, requiring $\mathcal{O}(N)$ space.
  - `ans` character array and temporary `chars`/`idxs` lists take $\mathcal{O}(N)$ space.

---

### 🧠 DSA Pattern

- **Disjoint Set Union (DSU / Union-Find)**: Used to identify connected components formed by swapping pairs.
- **Greedy + Sorting**: Sorting elements within each independent component to construct the optimal answer.

---

### ⚠️ Common Mistakes

1. **Using `parent[i]` instead of `find(i)` when grouping**:
   - Accessing `parent[i]` directly without calling `find(i)` can lead to incorrect grouping because path compression might not have updated every intermediate parent to the absolute root yet. Your code correctly uses `int root = find(i);`.

2. **Missing Path Compression**:
   - Without `parent[x] = find(parent[x])`, tree height can become $O(N)$, degrading runtime to $O(N^2)$. Your implementation includes path compression.

3. **Modifying the string directly while iterating**:
   - Overwriting characters in the original string before extracting all characters in a component would corrupt data. Your code safely reads all characters into a temporary `chars` list first.

---

### 🚀 Optimization Notes

1. **Unnecessary `Collections.sort(idxs)`**:
   - In the grouping phase, you loop `i` from `0` to `n - 1`. Thus, indices are inserted into `groups.get(root)` in strictly ascending order. Calling `Collections.sort(idxs)` is redundant and can be safely removed.

2. **Union by Rank/Size**:
   - Your `union` method (`parent[find(a)] = find(b)`) doesn't check tree size/rank. While path compression alone is extremely fast in practice, adding Union by Rank/Size strictly guarantees logarithmic depth before path compression.

3. **Counting Sort for Characters**:
   - Since the problem guarantees lowercase English letters (`'a'` to `'z'`), you could replace `Collections.sort(chars)` with a size-26 frequency array (Counting Sort), reducing character sorting from $\mathcal{O}(K \log K)$ to $\mathcal{O}(K)$ per component of size $K$.
