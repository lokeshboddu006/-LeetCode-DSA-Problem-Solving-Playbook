<h2><a href="https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement">Maximum Product of Three Elements After One Replacement</a></h2> <img src='https://img.shields.io/badge/Difficulty-Medium-orange' alt='Difficulty: Medium' /><hr><p>You are given an integer array <code>nums</code>.</p>

<p>You <strong>must</strong> replace <strong>exactly one</strong> element in the array with <strong>any</strong> integer value in the range <code>[-10<sup>5</sup>, 10<sup>5</sup>]</code> (inclusive).</p>

<p>After performing this single replacement, determine the <strong>maximum possible product</strong> of <strong>any three</strong> elements at <strong>distinct indices</strong> from the modified array.</p>

<p>Return an integer denoting the <strong>maximum product</strong> achievable.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">nums = [-5,7,0]</span></p>

<p><strong>Output:</strong> <span class="example-io">3500000</span></p>

<p><strong>Explanation:</strong></p>

<p>Replacing 0 with -10<sup>5</sup> gives the array <code>[-5, 7, -10<sup>5</sup>]</code>, which has a product <code>(-5) * 7 * (-10<sup>5</sup>) = 3500000</code>. The maximum product is 3500000.</p>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">nums = [-4,-2,-1,-3]</span></p>

<p><strong>Output:</strong> <span class="example-io">1200000</span></p>

<p><strong>Explanation:</strong></p>

<p>Two ways to achieve the maximum product include:</p>

<ul>
	<li><code>[-4, -2, -3]</code> &rarr; replace -2 with 10<sup>5</sup> &rarr; product = <code>(-4) * 10<sup>5</sup> * (-3) = 1200000</code>.</li>
	<li><code>[-4, -1, -3]</code> &rarr; replace -1 with 10<sup>5</sup> &rarr; product = <code>(-4) * 10<sup>5</sup> * (-3) = 1200000</code>.</li>
</ul>
The maximum product is 1200000.</div>

<p><strong class="example">Example 3:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">nums = [0,10,0]</span></p>

<p><strong>Output:</strong> <span class="example-io">0</span></p>

<p><strong>Explanation:</strong></p>

<p>There is no way to replace an element with another integer and not have a 0 in the array. Hence, the product of all three elements will always be 0, and the maximum product is 0.</p>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>3 &lt;= nums.length &lt;= 10<sup>5</sup></code></li>
	<li><code>-10<sup>5</sup> &lt;= nums[i] &lt;= 10<sup>5</sup></code></li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

When replacing one element in the array with any integer in the range $[-10^5, 10^5]$, we can always pick the optimal replacement to maximize the overall product of three elements:

1. We keep two numbers from the array, say $u$ and $v$.
2. The third number is our replaced element $r \in [-10^5, 10^5]$.
3. The product of the three numbers will be $u \cdot v \cdot r$.
   - If $u \cdot v > 0$, we pick $r = 10^5$ to get the positive maximum product: $|u| \cdot |v| \cdot 10^5$.
   - If $u \cdot v < 0$, we pick $r = -10^5$ to flip the negative sign to positive: $|u| \cdot |v| \cdot 10^5$.
   - If $u \cdot v = 0$, the product will be $0$ regardless of $r$.

In all cases, the maximum product achievable from any pair of kept numbers $(u, v)$ is $|u| \cdot |v| \cdot 10^5$.

To maximize this value, your solution makes the greedy observation that we only need to find the **two numbers with the largest absolute values** in the entire array.

---

### 🔍 Approach

Your solution finds the top two maximum absolute values in a single pass over `nums`:

1. **Variable Initialization**:
   - `long a = 0`: Stores the largest absolute value seen so far.
   - `long b = 0`: Stores the second-largest absolute value seen so far.

2. **Single Pass Loop**:
   - Iterate through every integer `x` in `nums`.
   - Take the absolute value: `x = Math.abs(x)`.
   - Compare `x` with `a` and `b`:
     - If `x > a`, `x` becomes the new largest absolute value (`a`), and the previous largest shifts to second place (`b = a`).
     - Otherwise, if `x > b`, `x` becomes the new second-largest absolute value (`b = x`).

3. **Compute and Return Result**:
   - Return `a * b * 100_000`, which represents $|u_{\text{max}}| \cdot |v_{\text{max}}| \cdot 10^5$.

---

### 🧩 Algorithm

1. Initialize `a = 0` and `b = 0` as 64-bit integers (`long`).
2. For each element `x` in `nums`:
   - $x \leftarrow |x|$
   - If $x > a$:
     - $b \leftarrow a$
     - $a \leftarrow x$
   - Else if $x > b$:
     - $b \leftarrow x$
3. Return $a \times b \times 100\,000$.

---

### ✅ Why This Works

- **Sign Flexibility**: Because we can set the replacement element to either $+10^5$ or $-10^5$, any negative sign resulting from the two chosen elements can be neutralized to yield a positive product. Thus, sign signs of the original elements do not restrict us; only their magnitudes matter.
- **Top 2 Absolute Magnitudes**: The product $|u| \cdot |v| \cdot 10^5$ is strictly non-decreasing with respect to $|u|$ and $|v|$. Selecting the two elements with the maximum absolute values ($a$ and $b$) guarantees that $|u| \cdot |v|$ is maximized.
- **Correct Index Handling**: Since the problem requires 3 distinct indices and array length $N \ge 3$, keeping 2 elements and replacing 1 element guarantees using 3 distinct positions.

---

### ⏱️ Complexity

- **Time Complexity**: $\mathcal{O}(N)$, where $N$ is the length of `nums`. The algorithm scans the array exactly once and does $\mathcal{O}(1)$ operations per element.
- **Space Complexity**: $\mathcal{O}(1)$ auxiliary space. Only two scalar variables (`a` and `b`) are used.

---

### 🧠 DSA Pattern

- **Greedy**: Selecting the locally maximum absolute values to achieve the globally optimal product.
- **Top-K Tracking**: Finding the top 2 elements in an array in $\mathcal{O}(N)$ time without sorting.

---

### ⚠️ Common Mistakes

1. **Integer Overflow**: 
   - The maximum possible result can be $10^5 \times 10^5 \times 10^5 = 10^{15}$, which exceeds the standard 32-bit signed integer limit ($\approx 2 \times 10^9$).
   - Your solution correctly avoids overflow by declaring `a` and `b` as `long`.

2. **Unnecessary Case Analysis**:
   - A common pitfall is trying to separately track positive maximums, negative minimums, and edge cases with zero.
   - Using `Math.abs(x)` bypasses complex condition checks entirely because the replacement value range $[-10^5, 10^5]$ can absorb any negative sign.

---

### 🚀 Optimization Notes

- Your implementation is already **optimal** in both time complexity ($\mathcal{O}(N)$) and space complexity ($\mathcal{O}(1)$).
- Sorting the array would take $\mathcal{O}(N \log N)$, whereas your single-pass approach achieves $\mathcal{O}(N)$ efficiently.
