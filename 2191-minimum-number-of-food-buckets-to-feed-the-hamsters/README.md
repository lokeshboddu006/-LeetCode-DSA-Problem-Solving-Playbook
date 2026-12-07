<h2><a href="https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters">Minimum Number of Food Buckets to Feed the Hamsters</a></h2> <img src='https://img.shields.io/badge/Difficulty-Medium-orange' alt='Difficulty: Medium' /><hr><p>You are given a <strong>0-indexed</strong> string <code>hamsters</code> where <code>hamsters[i]</code> is either:</p>

<ul>
	<li><code>&#39;H&#39;</code> indicating that there is a hamster at index <code>i</code>, or</li>
	<li><code>&#39;.&#39;</code> indicating that index <code>i</code> is empty.</li>
</ul>

<p>You will add some number of food buckets at the empty indices in order to feed the hamsters. A hamster can be fed if there is at least one food bucket to its left or to its right. More formally, a hamster at index <code>i</code> can be fed if you place a food bucket at index <code>i - 1</code> <strong>and/or</strong> at index <code>i + 1</code>.</p>

<p>Return <em>the minimum number of food buckets you should <strong>place at empty indices</strong> to feed all the hamsters or </em><code>-1</code><em> if it is impossible to feed all of them</em>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2022/11/01/example1.png" style="width: 482px; height: 162px;" />
<pre>
<strong>Input:</strong> hamsters = &quot;H..H&quot;
<strong>Output:</strong> 2
<strong>Explanation:</strong> We place two food buckets at indices 1 and 2.
It can be shown that if we place only one food bucket, one of the hamsters will not be fed.
</pre>

<p><strong class="example">Example 2:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2022/11/01/example2.png" style="width: 602px; height: 162px;" />
<pre>
<strong>Input:</strong> hamsters = &quot;.H.H.&quot;
<strong>Output:</strong> 1
<strong>Explanation:</strong> We place one food bucket at index 2.
</pre>

<p><strong class="example">Example 3:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2022/11/01/example3.png" style="width: 602px; height: 162px;" />
<pre>
<strong>Input:</strong> hamsters = &quot;.HHH.&quot;
<strong>Output:</strong> -1
<strong>Explanation:</strong> If we place a food bucket at every empty index as shown, the hamster at index 2 will not be able to eat.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= hamsters.length &lt;= 10<sup>5</sup></code></li>
	<li><code>hamsters[i]</code> is either<code>&#39;H&#39;</code> or <code>&#39;.&#39;</code>.</li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

The problem asks for the minimum number of food buckets needed to feed all hamsters. A hamster can eat from a bucket placed at its left or right adjacent empty spot (`'.'`). 

The key observations in your implementation are:
1. **Feasibility Check**: A hamster cannot be fed if it has no adjacent empty spot (`'.'`). By padding the string with `"H"` on both ends (`"H" + hamsters + "H"`), any unfeedable scenario (such as a standalone `"H"`, an `"HH"` at the start/end of the string, or an `"HHH"` in the middle) is unified into checking for the presence of the substring `"HHH"`.
2. **Greedy Reduction**: Every hamster requires 1 bucket by default, except when two hamsters can share a single bucket. Two hamsters can share 1 bucket if and only if they are formatted as `"H.H"`, placing a bucket in the middle spot `'.'`.
3. **Counting via String Replacement**: Instead of writing explicit loops, your solution uses String replacement to count both total hamsters and total non-overlapping `"H.H"` patterns, using the formula:
   $$\text{minimum buckets} = \text{total hamsters} - \text{number of shared buckets ("H.H" pairs)}$$

### 🔍 Approach

1. **Check for Impossible Configurations**:
   - You form `("H" + hamsters + "H")`.
   - If this padded string contains `"HHH"`, it means at least one hamster has `'H'` (or a boundary) on both sides and cannot be fed. The method immediately returns `-1`.

2. **Count Total Hamsters (`count`)**:
   - `hamsters.replace("H", "")` removes all `'H'` characters from the original string.
   - Subtracting the length of the remaining string from original length `n` gives the exact number of `'H'` characters (`count`).

3. **Count Shared Bucket Pairs (`pairs`)**:
   - `hamsters.replace("H.H", "")` removes non-overlapping occurrences of `"H.H"`.
   - Each removal reduces the string length by $3$.
   - Dividing the total length difference by $3$ gives the number of `"H.H"` patterns (`pairs`).

4. **Calculate Final Result**:
   - Return `count - pairs`. Since each `"H.H"` pair saves $1$ bucket by feeding $2$ hamsters with $1$ bucket, the total buckets needed is `count - pairs`.

### 🧩 Algorithm

1. **Validation (Padded String Check)**:
   $$\text{If } \text{"HHH"} \in \text{("H" } + \text{ hamsters } + \text{ "H") } \implies \text{return } -1$$

2. **Hamster Count Calculation**:
   $$\text{count} = n - \text{length}(\text{replace}(hamsters, \text{"H"}, \text{""}))$$

3. **Disjoint Pair Count Calculation**:
   $$\text{pairs} = \lfloor (n - \text{length}(\text{replace}(hamsters, \text{"H.H"}, \text{""}))) / 3 \rfloor$$

4. **Greedy Bucket Count**:
   $$\text{return } \text{count} - \text{pairs}$$

### ✅ Why This Works

- **Boundary Normalization via Padding**:
  - A hamster at index `0` has no left neighbor; a hamster at index `n-1` has no right neighbor.
  - Prepending `"H"` treats index `0`'s missing left neighbor as another `'H'`. Appending `"H"` treats index `n-1`'s missing right neighbor as another `'H'`.
  - Thus, an unfeedable hamster at any position (edge or middle) is guaranteed to create an `"HHH"` sequence in the padded string.

- **Greedy Maximization of Shared Buckets**:
  - Placing a bucket between two hamsters (`"H.H"`) feeds $2$ hamsters for the cost of $1$ bucket.
  - Java's `replace("H.H", "")` replaces occurrences from left to right without overlapping. Because every `"H.H"` pair optimally saves $1$ bucket, maximizing disjoint `"H.H"` patterns directly minimizes total buckets.

### ⏱️ Complexity

- **Time Complexity**: $\mathcal{O}(N)$, where $N$ is the length of the string `hamsters`.
  - Concatenation and `.contains("HHH")` scan a string of size $N + 2$ in $\mathcal{O}(N)$ time.
  - `.replace("H", "")` and `.replace("H.H", "")` perform linear scans of the string of length $N$.
- **Space Complexity**: $\mathcal{O}(N)$ auxiliary space.
  - Java's `String.replace()` creates new string objects in memory proportional to the length of $N$.

### 🧠 DSA Pattern

- **Greedy** (maximizing shared buckets via the `"H.H"` pattern)
- **String Manipulation** (using string substitution and length arithmetic to avoid manual pointer loops)

### ⚠️ Common Mistakes

- **Memory overhead with string operations**: Calling `.replace()` multiple times creates multiple temporary `String` objects of size up to $N$. While optimal in time complexity ($\mathcal{O}(N)$), it allocates extra memory.
- **Confusing string replacement order**: Relying on string replacement requires understanding that `replace("H.H", "")` evaluates non-overlapping left-to-right matches, which happens to match the greedy choice required for this problem.

### 🚀 Optimization Notes

- **Language-level string trick**: The solution is exceptionally concise and clever by using `replace()` and length differences to count occurrences without writing explicit loops or array traversals.
- **Space Optimization**: To achieve $\mathcal{O}(1)$ auxiliary space, the string replacements could be replaced with a single pass over the string using character iteration to count total `'H'`s and greedy `"H.H"` pairs directly without allocating new strings.
