<h2><a href="https://leetcode.com/problems/traffic-signal-color">Traffic Signal Color</a></h2> <img src='https://img.shields.io/badge/Difficulty-Easy-brightgreen' alt='Difficulty: Easy' /><hr><p>You are given an integer <code>timer</code> representing the remaining time (in seconds) on a traffic signal.</p>

<p>The signal follows these rules:</p>

<ul>
	<li>If <code>timer == 0</code>, the signal is <code>&quot;Green&quot;</code></li>
	<li>If <code>timer == 30</code>, the signal is <code>&quot;Orange&quot;</code></li>
	<li>If <code>30 &lt; timer &lt;= 90</code>, the signal is <code>&quot;Red&quot;</code></li>
</ul>

<p>Return the current state of the signal. If none of the above conditions are met, return <code>&quot;Invalid&quot;</code>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">timer = 60</span></p>

<p><strong>Output:</strong> <span class="example-io">&quot;Red&quot;</span></p>

<p><strong>Explanation:</strong></p>

<p>Since <code>timer = 60</code>, and <code>30 &lt; timer &lt;= 90</code>, the answer is <code>&quot;Red&quot;</code>.</p>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">timer = 5</span></p>

<p><strong>Output:</strong> <span class="example-io">&quot;Invalid&quot;</span></p>

<p><strong>Explanation:</strong></p>

<p>Since <code>timer = 5</code>, it does not satisfy any of the given conditions, the answer is <code>&quot;Invalid&quot;</code>.</p>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>0 &lt;= timer &lt;= 1000</code></li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

The code directly maps the `timer` value to its corresponding signal state using conditional logic (`if-else if-else`). It sequentially evaluates the target values and ranges to immediately return the appropriate string result, falling back to `"Invalid"` if no valid state matches.

### 🔍 Approach

1. **Check for "Green" Signal (`timer == 0`)**:
   The function checks if `timer` is exactly `0`. If so, it immediately returns `"Green"`.

2. **Check for "Orange" Signal (`timer == 30`)**:
   If `timer` is not `0`, the next condition checks if `timer` is equal to `30`. If true, it returns `"Orange"`.

3. **Check for "Red" Signal (`30 < timer && timer <= 90`)**:
   If the prior conditions fail, it evaluates whether `timer` lies strictly above `30` and up to `90` inclusive (`30 < timer && timer <= 90`). If true, it returns `"Red"`.

4. **Fallback Default (`else`)**:
   If none of the specific values or range conditions are met, execution hits the `else` block and returns `"Invalid"`.

### 🧩 Algorithm

The algorithm follows a simple deterministic decision tree:

1. **Condition 1**: `timer == 0` $\rightarrow$ return `"Green"`
2. **Condition 2**: `timer == 30` $\rightarrow$ return `"Orange"`
3. **Condition 3**: `30 < timer` and `timer <= 90` $\rightarrow$ return `"Red"`
4. **Fallback**: Default case $\rightarrow$ return `"Invalid"`

### ✅ Why This Works

The logic maps every valid input condition directly to its precise requirement:
- Exact matches handle point values (`0` and `30`).
- The compound boolean expression `30 < timer && timer <= 90` precisely captures values strictly greater than 30 and up to 90.
- The `else` statement ensures that any unhandled inputs (such as numbers between 1 and 29, numbers between 31 and 29 if non-integers were used, or numbers > 90) safely return `"Invalid"`.

### ⏱️ Complexity

- **Time Complexity:** $\mathcal{O}(1)$ — The function performs at most 3 basic conditional evaluations before returning a result.
- **Space Complexity:** $\mathcal{O}(1)$ — The code uses constant auxiliary memory with no allocations.

### 🧠 DSA Pattern

- **Conditional Logic / Control Flow**

### ⚠️ Common Mistakes

- **Boundary Condition Errors**: Misconfiguring strict (`<`) vs. non-strict (`<=`) operators on the range condition `30 < timer && timer <= 90` (for example, accidentally writing `timer < 90` instead of `timer <= 90`, which would incorrectly classify `90` as `"Invalid"`).
- **Missing Fallback**: Omitting the catch-all `else` branch, which would lead to unhandled inputs.

### 🚀 Optimization Notes

- This implementation is already fully optimal in terms of both time ($\mathcal{O}(1)$) and space ($\mathcal{O}(1)$).
- No further structural or algorithmic optimizations are necessary.
