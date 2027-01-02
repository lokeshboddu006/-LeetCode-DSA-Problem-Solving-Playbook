<h2><a href="https://leetcode.com/problems/second-largest-digit-in-a-string">Second Largest Digit in a String</a></h2> <img src='https://img.shields.io/badge/Difficulty-Easy-brightgreen' alt='Difficulty: Easy' /><hr><p>Given an alphanumeric string <code>s</code>, return <em>the <strong>second largest</strong> numerical digit that appears in </em><code>s</code><em>, or </em><code>-1</code><em> if it does not exist</em>.</p>

<p>An <strong>alphanumeric</strong><strong> </strong>string is a string consisting of lowercase English letters and digits.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> s = &quot;dfa12321afd&quot;
<strong>Output:</strong> 2
<strong>Explanation:</strong> The digits that appear in s are [1, 2, 3]. The second largest digit is 2.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> s = &quot;abc1111&quot;
<strong>Output:</strong> -1
<strong>Explanation:</strong> The digits that appear in s are [1]. There is no second largest digit. 
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= s.length &lt;= 500</code></li>
	<li><code>s</code> consists of only lowercase English letters and digits.</li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

The key observation in your solution is that there are only 10 possible decimal digits (`'0'` through `'9'`). Instead of parsing all digits from the input string `s` and sorting them, you iterate through the digits in descending order from `'9'` down to `'0'` and check if each digit exists in `s`.

Because you check the digits from largest to smallest:
1. The first digit found in `s` is guaranteed to be the largest distinct digit in `s`.
2. The second digit found in `s` is guaranteed to be the second largest distinct digit in `s`.

### 🔍 Approach

1. **Initialize State:** A boolean variable `seen` is initialized to `false`. This flag keeps track of whether the largest digit in `s` has already been found.
2. **Iterate Digits in Descending Order:** Iterate through the array of characters generated from `"9876543210"`.
3. **Check Existence:** For each character `d`, call `s.indexOf(d)`. If the index is `>= 0`, the character `d` exists in `s`.
4. **Determine Rank:**
   - If `d` is present in `s` and `seen` is `true`, this is the second distinct digit found (and therefore the second largest). Convert `d` to an integer using `d - '0'` and return it immediately.
   - If `d` is present in `s` and `seen` is `false`, mark `seen = true` because the largest digit has been identified.
5. **Fallback:** If the loop finishes without finding a second distinct digit (e.g., `s` has no digits or only one unique digit), return `-1`.

### 🧩 Algorithm

- **Search Order Invariant:** Digits are inspected in strictly decreasing numerical order: `'9', '8', '7', '6', '5', '4', '3', '2', '1', '0'`.
- **First Match Rule:** The first `d` where `s.indexOf(d) >= 0` sets `seen = true`.
- **Second Match Rule:** The second `d` where `s.indexOf(d) >= 0` returns `d - '0'`.
- **Termination:** Returns `-1` if loop completes without finding two distinct digits.

### ✅ Why This Works

- **Descending Order Guarantee:** By iterating from `'9'` down to `'0'`, the first digit matching `s` is strictly greater than any subsequent digit present in `s`.
- **Automatic De-duplication:** Because the loop iterates over the distinct set of all possible digits (`"9876543210"`) rather than iterating through string `s` directly, duplicate occurrences of a digit in `s` (like `"abc1111"`) are checked only once. `seen` is only flipped to `true` for unique digit characters.

### ⏱️ Complexity

- **Time Complexity:** $\mathcal{O}(N)$, where $N$ is the length of string `s`. 
  - The outer loop runs at most $10$ times (constant).
  - Inside the loop, `s.indexOf(d)` scans the string `s` of length $N$ in $\mathcal{O}(N)$ time.
  - Overall worst-case time is $10 \times \mathcal{O}(N) = \mathcal{O}(N)$. Given $N \le 500$, this takes at most $5000$ basic operations.
- **Space Complexity:** $\mathcal{O}(1)$ auxiliary space. The solution only allocates a fixed 10-element character array and a few primitive variables.

### 🧠 DSA Pattern

- **Greedy / Fixed Domain Search:** Iterating over a small, fixed domain of possible answer values (digits 9 to 0) in order of preference (descending).

### ⚠️ Common Mistakes

- **Returning the Character Instead of Integer:** Returning `d` directly instead of converting it to its integer equivalent with `d - '0'`.
- **Handling Duplicates Incorrectly:** If you iterated through `s` directly instead of iterating through unique digit characters `'9'` through `'0'`, identical digits (e.g., two `'1'`s in `"abc1111"`) could be mistakenly counted as both the largest and second largest. Your approach avoids this risk completely.

### 🚀 Optimization Notes

- **Multiple Passes over String:** `s.indexOf(d)` scans string `s` from left to right up to 10 times in the worst case.
- **Practical Efficiency:** Since the constraints specify `1 <= s.length <= 500`, scanning the short string up to 10 times is extremely fast in Java and avoids extra data structures like hash sets or frequency arrays.
- The code is optimal in terms of conciseness and low memory overhead.
