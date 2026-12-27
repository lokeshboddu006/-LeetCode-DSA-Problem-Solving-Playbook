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
The solution evaluates the value of `timer` directly against specified target values and numeric ranges using conditional branching (`if` statements). It returns the designated traffic signal state immediately upon finding a matching condition, falling back to a default state if no condition is met.

### 🔍 Approach
1. **Check for "Green":** The function first checks `if (timer == 0)`. If true, it returns `"Green"` immediately.
2. **Check for "Orange":** Next, it checks `if (timer == 30)`. If true, it returns `"Orange"`.
3. **Check for "Red" range:** It then checks `if (30 < timer && timer <= 90)`. If `timer` is strictly greater than 30 and less than or equal to 90, it returns `"Red"`.
4. **Default fallback:** If none of the conditional checks pass, the execution reaches `return "Invalid";` at the end of the method.

### 🧩 Algorithm
The implementation executes a simple conditional flow:

- **Condition 1:** `timer == 0` $\rightarrow$ Return `"Green"`
- **Condition 2:** `timer == 30` $\rightarrow$ Return `"Orange"`
- **Condition 3:** `timer > 30` AND `timer <= 90` $\rightarrow$ Return `"Red"`
- **Fallback:** Return `"Invalid"`

Because early `return` statements are used, each step acts as a guard clause, eliminating the need for nested `else-if` blocks.

### ✅ Why This Works
The explicit condition checks directly map each input range to its expected result. The early return pattern ensures that once a valid condition is satisfied, execution stops and the string is returned. If an input value falls outside all allowed conditions (for example, `timer = 5` or `timer = 100`), execution naturally falls through to return `"Invalid"`.

### ⏱️ Complexity
- **Time Complexity:** $\mathcal{O}(1)$ — Performs at most 3 basic comparison operations regardless of the input value.
- **Space Complexity:** $\mathcal{O}(1)$ — Uses a constant amount of memory with no additional memory allocation or data structures.

### 🧠 DSA Pattern
- **Control Flow / Basic Conditionals:** Straightforward logic using conditional statements (`if`) and guard clauses for decision-making.

### ⚠️ Common Mistakes
- **Boundary Errors:** Using `timer < 30` or `timer >= 30` instead of the strict comparison `30 < timer && timer <= 90`.
- **Order of Conditions:** If the range condition checked `timer >= 30` before checking `timer == 30`, it would incorrectly match 30 as `"Red"` instead of `"Orange"`. The submitted code avoids this by checking exact matches first or using `30 < timer`.

### 🚀 Optimization Notes
This solution is already optimal in both time ($\mathcal{O}(1)$) and space ($\mathcal{O}(1)$). There are no unnecessary allocations or extra operations to remove.
