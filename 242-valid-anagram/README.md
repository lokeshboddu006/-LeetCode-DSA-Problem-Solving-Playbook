<h2><a href="https://leetcode.com/problems/valid-anagram">Valid Anagram</a></h2> <img src='https://img.shields.io/badge/Difficulty-Easy-brightgreen' alt='Difficulty: Easy' /><hr><p>Given two strings <code>s</code> and <code>t</code>, return <code>true</code> if <code>t</code> is an <span data-keyword="anagram">anagram</span> of <code>s</code>, and <code>false</code> otherwise.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = &quot;anagram&quot;, t = &quot;nagaram&quot;</span></p>

<p><strong>Output:</strong> <span class="example-io">true</span></p>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = &quot;rat&quot;, t = &quot;car&quot;</span></p>

<p><strong>Output:</strong> <span class="example-io">false</span></p>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= s.length, t.length &lt;= 5 * 10<sup>4</sup></code></li>
	<li><code>s</code> and <code>t</code> consist of lowercase English letters.</li>
</ul>

<p>&nbsp;</p>
<p><strong>Follow up:</strong> What if the inputs contain Unicode characters? How would you adapt your solution to such a case?</p>

---

## 🧠 AI Explanation

### 💡 Intuition

Two strings are anagrams if they contain the exact same characters with the exact same frequencies. 

Instead of maintaining separate counts or sorting the strings, the code uses a single frequency array of size 26 (for each lowercase English letter). As it iterates through both strings simultaneously:
- It **increments** the count for characters appearing in `s`.
- It **decrements** the count for characters appearing in `t`.

If `s` and `t` are anagrams, every increment operation from `s` will be perfectly offset by a corresponding decrement operation from `t`, leaving all frequency counts in the array equal to `0`.

### 🔍 Approach

1. **Length Check**: 
   The code checks if `s.length() != t.length()`. If their lengths differ, `t` cannot be an anagram of `s`, so it immediately returns `false`.

2. **Frequency Array Initialization**:
   It instantiates an integer array `arr` of size 26, where each index from `0` to `25` corresponds to letters `'a'` to `'z'`.

3. **Single Pass Counting Loop**:
   It runs a single `for` loop from index `i = 0` to `s.length() - 1`:
   - `s.charAt(i) - 'a'` computes the 0-based array index for the character in `s` and increments `arr[s.charAt(i) - 'a']`.
   - `t.charAt(i) - 'a'` computes the 0-based array index for the character in `t` and decrements `arr[t.charAt(i) - 'a']`.

4. **Verification Loop**:
   It iterates over the 26 elements of `arr`. If any value `arr[i]` is not equal to `0`, it means the frequency of character `(char)('a' + i)` is different between `s` and `t`, returning `false`.

5. **Final Result**:
   If all 26 elements are `0`, `s` and `t` have matching character counts, returning `true`.

### 🧩 Algorithm

1. `if |s| != |t| return false`
2. `arr = array of size 26 initialized to 0`
3. `For i = 0 to |s| - 1:`
   - `arr[s[i] - 'a'] = arr[s[i] - 'a'] + 1`
   - `arr[t[i] - 'a'] = arr[t[i] - 'a'] - 1`
4. `For k = 0 to 25:`
   - `if arr[k] != 0 return false`
5. `return true`

### ✅ Why This Works

- **Equal Length Guarantee**: The initial length check ensures both strings have the same number of characters. This allows safe simultaneous traversal using `s.length()` as the loop bound without causing index out-of-bounds errors on `t`.
- **Zero-Sum Frequency Property**: Every character in `s` contributes `+1` to its bucket, and every character in `t` contributes `-1`. If `t` is a rearrangement of `s`, every letter bucket will receive an equal number of `+1`s and `-1`s, resulting in a net count of `0`. If any letter's frequency differs, at least one bucket will end up non-zero.

### ⏱️ Complexity

- **Time Complexity:** $\mathcal{O}(N)$, where $N$ is the length of string `s` (and `t`).
  - Iterating through the strings takes $\mathcal{O}(N)$ time.
  - Verifying the 26 elements of `arr` takes $\mathcal{O}(26) = \mathcal{O}(1)$ time.
  - Overall time complexity is linear, $\mathcal{O}(N)$.

- **Space Complexity:** $\mathcal{O}(1)$ auxiliary space.
  - The array `arr` is fixed at a size of 26 integers regardless of the input string length $N$.

### 🧠 DSA Pattern

- **Hashing / Fixed-Size Frequency Array (Counting Bucket)**: Using a 26-element array as a direct-mapped hash table for lowercase English letters.

### ⚠️ Common Mistakes

1. **Assuming ASCII/Unicode Support Beyond Lowercase English**:
   - The expression `charAt(i) - 'a'` assumes characters are lowercase English letters (`'a'` to `'z'`). If uppercase letters, spaces, or Unicode characters are passed, this expression will cause an `ArrayIndexOutOfBoundsException`.
2. **Checking only `arr[i] > 0`**:
   - In the verification loop, checking `arr[i] != 0` is crucial. Checking only `arr[i] > 0` or `arr[i] < 0` would be insufficient if the length check were omitted or modified.
3. **Omitting the length check**:
   - If `s.length() != t.length()` is omitted, accessing `t.charAt(i)` when `t` is shorter than `s` would throw a `StringIndexOutOfBoundsException`.

### 🚀 Optimization Notes

- The submitted solution is already optimal in terms of time ($\mathcal{O}(N)$) and space ($\mathcal{O}(1)$).
- **Follow-up Context**: If the problem constraints were expanded to support Unicode characters, the fixed array `int[26]` would need to be replaced with a dynamic hash map (e.g., `HashMap<Character, Integer>`) to handle the arbitrarily large character set. For lowercase ASCII letters, your `int[26]` array is the most performant structure in Java.
