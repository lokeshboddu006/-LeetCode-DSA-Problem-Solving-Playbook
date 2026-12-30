<h2><a href="https://leetcode.com/problems/kth-distinct-string-in-an-array">Kth Distinct String in an Array</a></h2> <img src='https://img.shields.io/badge/Difficulty-Easy-brightgreen' alt='Difficulty: Easy' /><hr><p>A <strong>distinct string</strong> is a string that is present only <strong>once</strong> in an array.</p>

<p>Given an array of strings <code>arr</code>, and an integer <code>k</code>, return <em>the </em><code>k<sup>th</sup></code><em> <strong>distinct string</strong> present in </em><code>arr</code>. If there are <strong>fewer</strong> than <code>k</code> distinct strings, return <em>an <strong>empty string </strong></em><code>&quot;&quot;</code>.</p>

<p>Note that the strings are considered in the <strong>order in which they appear</strong> in the array.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> arr = [&quot;d&quot;,&quot;b&quot;,&quot;c&quot;,&quot;b&quot;,&quot;c&quot;,&quot;a&quot;], k = 2
<strong>Output:</strong> &quot;a&quot;
<strong>Explanation:</strong>
The only distinct strings in arr are &quot;d&quot; and &quot;a&quot;.
&quot;d&quot; appears 1<sup>st</sup>, so it is the 1<sup>st</sup> distinct string.
&quot;a&quot; appears 2<sup>nd</sup>, so it is the 2<sup>nd</sup> distinct string.
Since k == 2, &quot;a&quot; is returned. 
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> arr = [&quot;aaa&quot;,&quot;aa&quot;,&quot;a&quot;], k = 1
<strong>Output:</strong> &quot;aaa&quot;
<strong>Explanation:</strong>
All strings in arr are distinct, so the 1<sup>st</sup> string &quot;aaa&quot; is returned.
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> arr = [&quot;a&quot;,&quot;b&quot;,&quot;a&quot;], k = 3
<strong>Output:</strong> &quot;&quot;
<strong>Explanation:</strong>
The only distinct string is &quot;b&quot;. Since there are fewer than 3 distinct strings, we return an empty string &quot;&quot;.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= k &lt;= arr.length &lt;= 1000</code></li>
	<li><code>1 &lt;= arr[i].length &lt;= 5</code></li>
	<li><code>arr[i]</code> consists of lowercase English letters.</li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

To determine the $k$-th distinct string while preserving the original relative order of the array, the code uses a two-pass strategy:
1. **Count frequencies**: First, count how many times each string appears in the array.
2. **Filter and locate**: Next, traverse the array in its original order, filter out strings that appear more than once (keeping only those with a count of 1), and pick the $k$-th string in that sequence.

By streaming the original array standard order in the second pass, you preserve order without needing to maintain complex ordering structures inside the map itself.

---

### 🔍 Approach

The solution leverages Java Streams to implement this two-pass logic concise functional code:

1. **Frequency Counting Map (`count`)**:
   ```java
   Map<String, Long> count = Arrays.stream(arr)
       .collect(Collectors.groupingBy(s -> s, Collectors.counting()));
   ```
   - `Arrays.stream(arr)` converts the string array into a stream.
   - `Collectors.groupingBy(s -> s, Collectors.counting())` groups identical strings together and counts their total occurrences.
   - The result is stored in `count`, mapping each string (`String`) to its occurrence count (`Long`).

2. **Filtering & Extraction**:
   ```java
   return Arrays.stream(arr)
       .filter(s -> count.get(s) == 1)
       .skip(k - 1)
       .findFirst()
       .orElse("");
   ```
   - `Arrays.stream(arr)` re-streams the original array in its exact order of appearance.
   - `.filter(s -> count.get(s) == 1)` keeps only strings whose frequency in `count` is exactly `1`.
   - `.skip(k - 1)` skips the first $k - 1$ distinct strings to align with 1-based indexing.
   - `.findFirst()` extracts the next element, which corresponds to the $k$-th distinct string.
   - `.orElse("")` returns an empty string `""` if there are fewer than $k$ distinct strings in total.

---

### 🧩 Algorithm

1. **Build Frequency Map**:
   - Construct a map $M$ where $M[s] = \text{frequency of string } s \text{ in } \text{arr}$.

2. **Sequential Filter**:
   - Iterate over elements $s \in \text{arr}$ sequentially:
     - Keep $s$ if $M[s] = 1$.

3. **Select $k$-th Element**:
   - Return the $(k-1)$-th zero-indexed element of the filtered sequence, or `""` if the sequence has length $< k$.

---

### ✅ Why This Works

- **Preserving Original Order**: Re-streaming `arr` in the second pass guarantees that strings are evaluated in the order they originally appeared.
- **Accurate Distinct Check**: Checking `count.get(s) == 1` ensures duplicates are excluded correctly.
- **Correct Indexing**: `k` is 1-indexed (e.g., $k = 1$ means the 1st distinct string). Skipping $k - 1$ items places the stream pointer directly at the 1-based $k$-th item.

---

### ⏱️ Complexity

- **Time Complexity**: $\mathcal{O}(N \cdot L)$
  - Let $N$ be the number of strings in `arr`, and $L$ be the maximum length of a string.
  - Pass 1 processes $N$ strings, hashing each string of length $L$ into the map in $\mathcal{O}(N \cdot L)$ time.
  - Pass 2 streams through up to $N$ strings and performs map lookups in $\mathcal{O}(L)$ time per element.
  - Overall time complexity is linear with respect to the input size, $\mathcal{O}(N \cdot L)$.

- **Space Complexity**: $\mathcal{O}(U \cdot L)$
  - Let $U$ be the number of unique strings in `arr` ($U \le N$).
  - The map `count` stores at most $U$ entries, each taking space proportional to string length $L$.

---

### 🧠 DSA Pattern

- **Hashing (Frequency Map)**: Used to count string frequencies for $\mathcal{O}(1)$ average lookups.
- **Functional Programming / Java Streams**: Used for concise pipeline operations (`groupingBy`, `filter`, `skip`, `findFirst`).

---

### ⚠️ Common Mistakes

1. **Off-by-One in `skip()`**: Using `.skip(k)` instead of `.skip(k - 1)`. Since `skip(n)` skips $n$ elements, `.skip(k)` would mistakenly select the $(k+1)$-th distinct string.
2. **Iterating over Map Keys Instead of Array**: Iterating over `count.keySet()` directly would lose the original insertion order because standard `HashMap` keys are unordered. Re-streaming `arr` avoids this issue.
3. **Using `==` for Long Object Comparison**: `count.get(s)` returns a `Long` object wrapper. Comparing `count.get(s) == 1` relies on Java unboxing `Long` to primitive `long` before comparing with int `1`. While it works cleanly here, mixing object types can sometimes introduce subtle bugs if not unboxed.

---

### 🚀 Optimization Notes

- **Stream Overhead**: Java Streams provide clean and concise code, but create stream pipeline objects, lambda instances, and autoboxing (`Long` values from `Collectors.counting()`). 
- **Primitive Loop Alternative**: Replacing the stream pipeline with a explicit `HashMap<String, Integer>` and two traditional `for-each` loops reduces object allocation and autoboxing overhead, though for $N \le 1000$ the runtime difference is minimal.
