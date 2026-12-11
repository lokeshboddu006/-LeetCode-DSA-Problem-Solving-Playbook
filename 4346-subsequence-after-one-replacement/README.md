<h2><a href="https://leetcode.com/problems/subsequence-after-one-replacement">Subsequence After One Replacement</a></h2> <img src='https://img.shields.io/badge/Difficulty-Medium-orange' alt='Difficulty: Medium' /><hr><p>You are given two strings <code>s</code> and <code>t</code> consisting of lowercase English letters.</p>

<p>You may choose <strong>at most</strong> one index in <code>s</code> and replace the character at that index with any lowercase English letter.</p>

<p>Return <code>true</code> if it is possible to make <code>s</code> a <span data-keyword="subsequence-string">subsequence</span> of <code>t</code>; otherwise, return <code>false</code>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = &quot;cat&quot;, t = &quot;chat&quot;</span></p>

<p><strong>Output:</strong> <span class="example-io">true</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li>Replace <code>s[1]</code> from <code>&#39;a&#39;</code> to <code>&#39;h&#39;</code>. The resulting string is <code>&quot;cht&quot;</code>.</li>
	<li><code>&quot;cht&quot;</code> is a subsequence of <code>&quot;chat&quot;</code> because we can match <code>&#39;c&#39;</code>, <code>&#39;h&#39;</code>, and <code>&#39;t&#39;</code> in order.</li>
</ul>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = &quot;plane&quot;, t = &quot;apple&quot;</span></p>

<p><strong>Output:</strong> <span class="example-io">false</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li>The characters <code>&#39;p&#39;</code>, <code>&#39;l&#39;</code>, and <code>&#39;e&#39;</code> can be matched in <code>t</code>, but the remaining characters cannot be matched while preserving the required order.</li>
	<li>Even after replacing any one character in <code>s</code>, it is impossible to make <code>s</code> a subsequence of <code>t</code>.</li>
</ul>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= s.length, t.length &lt;= 10<sup>5</sup></code></li>
	<li><code>s</code> and <code>t</code> consist only of lowercase English letters.</li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

Replacing at most one character in `s` at index `p` splits string `s` into three parts:
1. The prefix `s[0 ... p-1]` of length `p`
2. The single character `s[p]` at index `p` (which can be changed to match any character in `t`)
3. The suffix `s[p+1 ... n-1]` starting at index `p+1`

To check if replacing `s[p]` allows `s` to become a subsequence of `t`:
- We need the prefix `s[0 ... p-1]` to match as early as possible in `t`.
- We need the suffix `s[p+1 ... n-1]` to match as late as possible in `t`.
- If the earliest position where the prefix finishes in `t` leaves at least one character gap before the latest position where the suffix begins in `t`, we can replace `s[p]` with the character present in that gap in `t`.

### 🔍 Approach

1. **Initialization:**
   - `n` is `s.length()`, `m` is `t.length()`.
   - Allocate `pre` array of size `n + 1`, filled with `m + 1` (represents unreachable state). Set `pre[0] = 0`.
   - Allocate `suf` array of size `n + 1`, filled with `-1` (represents unreachable state). Set `suf[n] = m`.

2. **Prefix Precomputation (Greedy Forward Pass):**
   - Use two pointers: `j` iterating over `t` (0 to `m - 1`) and `k` iterating over `s` (0 to `n - 1`).
   - Whenever `t.charAt(j) == s.charAt(k)`, record `pre[++k] = j + 1`.
   - `pre[k]` represents the 1-based index in `t` right after matching the prefix `s[0 ... k-1]`.

3. **Suffix Precomputation (Greedy Backward Pass):**
   - Use two pointers: `j` iterating backward over `t` (`m - 1` down to `0`) and `k` iterating backward over `s` (`n` down to `1`).
   - Whenever `t.charAt(j) == s.charAt(k - 1)`, record `suf[--k] = j`.
   - `suf[k]` represents the earliest 0-based index in `t` from which the suffix `s[k ... n-1]` can be matched.

4. **Candidate Replacement Check:**
   - Iterate through every index `p` from `0` to `n - 1` (where `s[p]` is selected as the character to replace).
   - If `pre[p] < suf[p + 1]`, return `true`.
   - If no valid `p` satisfies the condition after checking all positions, return `false`.

### 🧩 Algorithm

- **Prefix Invariant:** `pre[k]` stores the minimum 1-based index in `t` required to match `s[0 ... k-1]`.
- **Suffix Invariant:** `suf[k]` stores the maximum 0-based index in `t` where `s[k ... n-1]` can start.
- **Feasibility Condition:** For a replaced character index `p`:
  $$\text{pre}[p] < \text{suf}[p+1]$$
  - `pre[p]` is the 1-based end position of `s[0 ... p-1]`, which is equivalent to the first 0-based index in `t` available *after* the prefix match.
  - `suf[p+1]` is the 0-based start position of `s[p+1 ... n-1]` in `t`.
  - Strict inequality `<` ensures there is at least one index `idx` in `t` such that $\text{pre}[p] - 1 < idx < \text{suf}[p+1]$. We replace `s[p]` with `t.charAt(idx)`.

### ✅ Why This Works

- The greedy strategy guarantees optimal bounds: matching `s[0 ... p-1]` as far left as possible minimizes `pre[p]`, and matching `s[p+1 ... n-1]` as far right as possible maximizes `suf[p+1]`.
- `pre[p]` is 1-based, meaning the prefix match uses characters up to 0-based index `pre[p] - 1` in `t`.
- `suf[p+1]` is 0-based, meaning the suffix match starts at index `suf[p+1]` in `t`.
- If `pre[p] < suf[p + 1]`, index `pre[p]` is strictly between the prefix match and the suffix match in `t`. Setting `s[p] = t.charAt(pre[p])` consumes position `pre[p]` in `t` and produces a valid subsequence match for the entire string `s`.
