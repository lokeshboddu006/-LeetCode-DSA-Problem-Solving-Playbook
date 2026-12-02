<h2><a href="https://leetcode.com/problems/binary-tree-level-order-traversal">Binary Tree Level Order Traversal</a></h2> <img src='https://img.shields.io/badge/Difficulty-Medium-orange' alt='Difficulty: Medium' /><hr><p>Given the <code>root</code> of a binary tree, return <em>the level order traversal of its nodes&#39; values</em>. (i.e., from left to right, level by level).</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2021/02/19/tree1.jpg" style="width: 277px; height: 302px;" />
<pre>
<strong>Input:</strong> root = [3,9,20,null,null,15,7]
<strong>Output:</strong> [[3],[9,20],[15,7]]
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> root = [1]
<strong>Output:</strong> [[1]]
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> root = []
<strong>Output:</strong> []
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li>The number of nodes in the tree is in the range <code>[0, 2000]</code>.</li>
	<li><code>-1000 &lt;= Node.val &lt;= 1000</code></li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

The standard way to traverse a binary tree level by level (from top to bottom, left to right) is **Breadth-First Search (BFS)** using a FIFO (First-In, First-Out) queue data structure. 

The core challenge in level-order traversal is distinguishing where one tree level ends and the next begins. Your solution solves this by capturing the exact number of nodes present in the queue at the start of each level (`int size = queue.size()`). This snapshot guarantees that the inner loop processes only the nodes belonging to the current depth level before moving on to the next.

### 🔍 Approach

1. **Base Case Check**: 
   - Check if `root == null`. If so, return the empty list `ans`.

2. **Initialization**:
   - Create a result list `ans` of type `List<List<Integer>>`.
   - Initialize a `Queue<TreeNode>` using a `LinkedList` and enqueue the `root`.

3. **Level-by-Level Traversal Loop**:
   - Loop while `queue` is not empty.
   - **Snapshot Level Size**: Capture `int size = queue.size()`. This `size` represents the total number of nodes at the current level.
   - Create a temporary list `level` to hold node values for this specific level.

4. **Process Current Level**:
   - Run a loop `size` times (`for (int i = 0; i < size; i++)`):
     - Dequeue the front node: `TreeNode curr = queue.poll()`.
     - Append `curr.val` to the `level` list.
     - If `curr.left` exists, enqueue `curr.left`.
     - If `curr.right` exists, enqueue `curr.right`.

5. **Collect Results**:
   - After the inner loop completes processing all nodes of the current depth, append `level` to `ans`.
   - Repeat until the queue is empty, then return `ans`.

### 🧩 Algorithm

- **Loop Invariant**: At the start of each iteration of the outer `while(!queue.isEmpty())` loop, the queue contains exclusively all nodes of depth $d$, ordered from left to right.
- **Queue State Transition**: 
  - Dequeue $k$ nodes of level $d$ ($k = \text{size}$).
  - Enqueue all non-null children of those $k$ nodes, which together form level $d + 1$.

### ✅ Why This Works

- **Order Preservation**: A queue enforces FIFO processing. Nodes are visited in the exact sequence they were inserted. Since children are inserted left-to-right as parents are dequeued left-to-right, the traversal strictly maintains left-to-right order.
- **Level Boundary Control**: By recording `int size = queue.size()` *before* enqueuing any child nodes, the inner loop processes exactly the nodes that were already in the queue for that level, preventing newly enqueued children from spilling into the current level's output list.

### ⏱️ Complexity

- **Time Complexity**: $\mathcal{O}(N)$, where $N$ is the total number of nodes in the binary tree. Every node is enqueued once and dequeued once, performing $\mathcal{O}(1)$ work per node.
- **Space Complexity**: $\mathcal{O}(N)$ total space.
  - The queue holds at most the maximum number of nodes at any level (the maximum width of the tree $W$), which in the worst case (a full binary tree) is $\lceil N / 2 \rceil = \mathcal{O}(N)$.
  - The output list `ans` stores all $N$ node values.

### 🧠 DSA Pattern

- **Breadth-First Search (BFS)** using a **Queue**.

### ⚠️ Common Mistakes

1. **Dynamic Queue Size in Loop Condition**: 
   Writing `for (int i = 0; i < queue.size(); i++)` directly without storing `queue.size()` in a separate `size` variable beforehand. Because child nodes are added inside the loop, `queue.size()` grows, breaking level boundaries.
2. **Missing Null Check**: 
   Failing to handle `root == null` before pushing `root` to the queue, which would cause an issue when trying to access properties of a null node.
3. **Enqueuing Null Children**: 
   Omitting `if (curr.left != null)` / `if (curr.right != null)` checks would cause `null` pointers to enter the queue and lead to `NullPointerException` when calling `curr.val`.

### 🚀 Optimization Notes

- **Data Structure Selection**: Your algorithm is optimal in terms of time and space complexity ($\mathcal{O}(N)$).
- **Implementation Detail (Java Specific)**: In Java, `ArrayDeque<TreeNode>` is generally preferred over `LinkedList<TreeNode>` for implementing a `Queue`. `ArrayDeque` has lower memory overhead and better cache locality because it uses a contiguous array under the hood rather than allocated heap nodes.
