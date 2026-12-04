<h2><a href="https://leetcode.com/problems/balanced-binary-tree">Balanced Binary Tree</a></h2> <img src='https://img.shields.io/badge/Difficulty-Easy-brightgreen' alt='Difficulty: Easy' /><hr><p>Given a binary tree, determine if it is <span data-keyword="height-balanced"><strong>height-balanced</strong></span>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2020/10/06/balance_1.jpg" style="width: 342px; height: 221px;" />
<pre>
<strong>Input:</strong> root = [3,9,20,null,null,15,7]
<strong>Output:</strong> true
</pre>

<p><strong class="example">Example 2:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2020/10/06/balance_2.jpg" style="width: 452px; height: 301px;" />
<pre>
<strong>Input:</strong> root = [1,2,2,3,3,null,null,4,4]
<strong>Output:</strong> false
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> root = []
<strong>Output:</strong> true
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li>The number of nodes in the tree is in the range <code>[0, 5000]</code>.</li>
	<li><code>-10<sup>4</sup> &lt;= Node.val &lt;= 10<sup>4</sup></code></li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

The core idea behind this solution is to perform a **bottom-up Depth-First Search (DFS)** (post-order traversal) that computes the height of subtrees while simultaneously checking for height imbalance.

Instead of computing the height of left and right subtrees separately for every node (which would cause redundant computations), this approach combines height calculation and balance validation in a single pass. The value `-1` is used as a **sentinel value** to signal that a subtree is unbalanced. As soon as an imbalance is detected anywhere in the tree, the `-1` flag bubbles all the way up to short-circuit further processing.

### 🔍 Approach

1. **Main Method (`isBalanced`)**:
   - Calls the recursive helper function `dfsHeight(root)`.
   - If `dfsHeight(root)` returns anything other than `-1`, the tree is balanced (`true`). Otherwise, it returns `false`.

2. **Helper Method (`dfsHeight`)**:
   - **Base Case**: If `node == null`, its height is `0`.
   - **Left Subtree Processing**:
     - Compute `leftHeight = dfsHeight(node.left)`.
     - Check if `leftHeight == -1`. If so, immediately return `-1` to propagate the failure upward without executing the right branch.
   - **Right Subtree Processing**:
     - Compute `rightHeight = dfsHeight(node.right)`.
     - Check if `rightHeight == -1`. If so, immediately return `-1`.
   - **Balance Check**:
     - Compute the absolute difference between `leftHeight` and `rightHeight`.
     - If `Math.abs(leftHeight - rightHeight) > 1`, the current node is unbalanced, so return `-1`.
   - **Height Return**:
     - If balanced, return the height of the current node: `1 + Math.max(leftHeight, rightHeight)`.

### 🧩 Algorithm

This is a **Post-Order DFS Traversal (Left, Right, Root)** with sentinel value propagation.

- **State Definition**: `dfsHeight(node)` returns:
  - `-1` if the tree rooted at `node` is **not** height-balanced (or contains an unbalanced subtree).
  - The actual height ($\ge 0$) of the tree rooted at `node` if it **is** height-balanced.

- **Recurrence Relation / Logic**:
  $$\text{dfsHeight}(\text{node}) = \begin{cases} 
  0 & \text{if } \text{node} = \text{null} \\
  -1 & \text{if } \text{leftHeight} = -1 \text{ or } \text{rightHeight} = -1 \text{ or } |\text{leftHeight} - \text{rightHeight}| > 1 \\
  1 + \max(\text{leftHeight}, \text{rightHeight}) & \text{otherwise}
  \end{cases}$$

### ✅ Why This Works

- **Post-Order Property**: Evaluating left and right children before evaluating the current node guarantees that child heights are known before checking the balance condition at the current node.
- **Sentinel Propagation**: Using `-1` allows immediate failure detection. Once a subtree violates the height-balance property ($|\text{leftHeight} - \text{rightHeight}| > 1$), that failure is passed up the execution stack, guaranteeing that `isBalanced` will evaluate to `false`.
- **Correct Height Calculation**: For all balanced subtrees, returning `1 + Math.max(leftHeight, rightHeight)` correctly accurately reports tree depth upward.

### ⏱️ Complexity

- **Time Complexity**: $\mathcal{O}(N)$, where $N$ is the number of nodes in the tree. Every node is visited at most once because height calculation and balance checking happen concurrently in a single traversal.
- **Space Complexity**: $\mathcal{O}(H)$, where $H$ is the height of the tree, representing the maximum call stack depth.
  - Worst case (completely skewed tree): $\mathcal{O}(N)$
  - Best/Average case (balanced tree): $\mathcal{O}(\log N)$

### 🧠 DSA Pattern

- **DFS (Depth-First Search)** / **Post-Order Traversal**
- **Recursion with Sentinel / Signal Value** (`-1` returned for short-circuiting)

### ⚠️ Common Mistakes

1. **Forgetting early returns**: Omitting the check `if (leftHeight == -1) return -1;` before computing `dfsHeight(node.right)` would lose the performance benefit of short-circuiting.
2. **Confusing sentinel with tree height**: If someone forgets to check for `-1` before performing `Math.abs(leftHeight - rightHeight)`, `-1` would be treated as a numerical height, leading to incorrect calculations.

### 🚀 Optimization Notes

- This solution is **already optimal** in terms of both time ($\mathcal{O}(N)$) and space ($\mathcal{O}(H)$).
- The short-circuit checks (`leftHeight == -1` and `rightHeight == -1`) prevent unnecessary recursion into the right subtree if an imbalance has already been discovered in the left subtree.
