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

To maximize the product of three elements after replacing one element with a value in the range `[-10^5, 10^5]`, we want the overall product to have the maximum possible absolute magnitude and a positive sign. 

Since we are allowed to set the replaced element to any value between `-10^5` and `10^5`, we can choose either `10^5` or `-10^5`. Choosing the sign of the replaced element properly allows us to always make the final product positive (or zero, if zero is forced). Therefore, the magnitude of the product is maximized by selecting the two elements in `nums` with the largest absolute values, and multiplying them by the maximum achievable absolute magnitude of the replaced element, which is `100000` ($10^5$).

### 🔍 Approach

1. **Initialize State**: Maintain two `long` variables, `a` and `b`, both initialized to `0`. These will hold the largest and second-largest absolute values in `nums`.
2. **Iterate & Update Top 2 Absolute Magnitudes**:
   - Loop through every integer `x` in `nums`.
   - Compute `ax = Math.abs(x)` (promoted to `long`).
   - If `ax >= a`: Shift `a` into `b` (`b = a`), and set `a = ax`.
   - Else if `ax > b`: Update `b = ax`.
3. **Calculate Maximum Product**:
   - Return `100000L * a * b`.

### 🧩 Algorithm

- **Top 2 Absolute Value Scan (Greedy)**:
  - Maintain `a` (largest absolute value) and `b` (second largest absolute value).
  - For each `x` in `nums`:
    $$\text{ax} = |\text{x}|$$
    $$\text{if } \text{ax} \ge a \implies b = a, \; a = \text{ax}$$
    $$\text{else if } \text{ax} > b \implies b = \text{ax}$$
  - Compute the result as:
    $$\text{Result} = 100000 \times a \times b$$

### ✅ Why This Works

- **Absolute Magnitude Maximization**: The maximum absolute value for the replaced element is $10^5$. To maximize the product, the remaining two distinct elements must be the ones with the largest possible absolute values ($a$ and $b$).
- **Sign Selection**: The product of the two remaining elements will be either positive, negative, or zero. By replacing the 3rd element with $+10^5$ or $-10^5$, we can always align the signs to make the product non-negative ($\ge 0$). Thus, the maximum product achievable is always $100000 \times a \times b$.

### ⏱️ Complexity

- **Time Complexity**: $\mathcal{O}(N)$, where $N$ is the number of elements in `nums`. The array is scanned once in a single linear loop.
- **Space Complexity**: $\mathcal{O}(1)$ auxiliary space. Only two `long` variables (`a` and `b`) are used to track the top two absolute values.

### 🧠 DSA Pattern

- **Greedy**: Finding the top two absolute values in a single linear pass to greedily form the maximum product.

### ⚠️ Common Mistakes

- **Integer Overflow**: Multiplying three numbers up to $10^5$ yields values up to $10^{15}$, which exceeds standard 32-bit signed integer limits ($2 \times 10^9$). The code correctly avoids this by using `long` variables and the literal `100000L`.
- **Ignoring Negative Values**: Assuming negative numbers produce smaller products. Taking `Math.abs(x)` correctly treats large negative numbers as large magnitudes.

### 🚀 Optimization Notes

- The solution is optimal in both time ($\mathcal{O}(N)$) and space ($\mathcal{O}(1)$).
- Using a single pass instead of sorting `nums` avoids the $\mathcal{O}(N \log N)$ time overhead.
