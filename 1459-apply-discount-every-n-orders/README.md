<h2><a href="https://leetcode.com/problems/apply-discount-every-n-orders">Apply Discount Every n Orders</a></h2> <img src='https://img.shields.io/badge/Difficulty-Medium-orange' alt='Difficulty: Medium' /><hr><p>There is a supermarket that is frequented by many customers. The products sold at the supermarket are represented as two parallel integer arrays <code>products</code> and <code>prices</code>, where the <code>i<sup>th</sup></code> product has an ID of <code>products[i]</code> and a price of <code>prices[i]</code>.</p>

<p>When a customer is paying, their bill is represented as two parallel integer arrays <code>product</code> and <code>amount</code>, where the <code>j<sup>th</sup></code> product they purchased has an ID of <code>product[j]</code>, and <code>amount[j]</code> is how much of the product they bought. Their subtotal is calculated as the sum of each <code>amount[j] * (price of the j<sup>th</sup> product)</code>.</p>

<p>The supermarket decided to have a sale. Every <code>n<sup>th</sup></code> customer paying for their groceries will be given a <strong>percentage discount</strong>. The discount amount is given by <code>discount</code>, where they will be given <code>discount</code> percent off their subtotal. More formally, if their subtotal is <code>bill</code>, then they would actually pay <code>bill * ((100 - discount) / 100)</code>.</p>

<p>Implement the <code>Cashier</code> class:</p>

<ul>
	<li><code>Cashier(int n, int discount, int[] products, int[] prices)</code> Initializes the object with <code>n</code>, the <code>discount</code>, and the <code>products</code> and their <code>prices</code>.</li>
	<li><code>double getBill(int[] product, int[] amount)</code> Returns the final total of the bill with the discount applied (if any). Answers within <code>10<sup>-5</sup></code> of the actual value will be accepted.</li>
</ul>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input</strong>
[&quot;Cashier&quot;,&quot;getBill&quot;,&quot;getBill&quot;,&quot;getBill&quot;,&quot;getBill&quot;,&quot;getBill&quot;,&quot;getBill&quot;,&quot;getBill&quot;]
[[3,50,[1,2,3,4,5,6,7],[100,200,300,400,300,200,100]],[[1,2],[1,2]],[[3,7],[10,10]],[[1,2,3,4,5,6,7],[1,1,1,1,1,1,1]],[[4],[10]],[[7,3],[10,10]],[[7,5,3,1,6,4,2],[10,10,10,9,9,9,7]],[[2,3,5],[5,3,2]]]
<strong>Output</strong>
[null,500.0,4000.0,800.0,4000.0,4000.0,7350.0,2500.0]
<strong>Explanation</strong>
Cashier cashier = new Cashier(3,50,[1,2,3,4,5,6,7],[100,200,300,400,300,200,100]);
cashier.getBill([1,2],[1,2]);                        // return 500.0. 1<sup>st</sup> customer, no discount.
                                                     // bill = 1 * 100 + 2 * 200 = 500.
cashier.getBill([3,7],[10,10]);                      // return 4000.0. 2<sup>nd</sup> customer, no discount.
                                                     // bill = 10 * 300 + 10 * 100 = 4000.
cashier.getBill([1,2,3,4,5,6,7],[1,1,1,1,1,1,1]);    // return 800.0. 3<sup>rd</sup> customer, 50% discount.
                                                     // Original bill = 1600
                                                     // Actual bill = 1600 * ((100 - 50) / 100) = 800.
cashier.getBill([4],[10]);                           // return 4000.0. 4<sup>th</sup> customer, no discount.
cashier.getBill([7,3],[10,10]);                      // return 4000.0. 5<sup>th</sup> customer, no discount.
cashier.getBill([7,5,3,1,6,4,2],[10,10,10,9,9,9,7]); // return 7350.0. 6<sup>th</sup> customer, 50% discount.
                                                     // Original bill = 14700, but with
                                                     // Actual bill = 14700 * ((100 - 50) / 100) = 7350.
cashier.getBill([2,3,5],[5,3,2]);                    // return 2500.0.  7<sup>th</sup> customer, no discount.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= n &lt;= 10<sup>4</sup></code></li>
	<li><code>0 &lt;= discount &lt;= 100</code></li>
	<li><code>1 &lt;= products.length &lt;= 200</code></li>
	<li><code>prices.length == products.length</code></li>
	<li><code>1 &lt;= products[i] &lt;= 200</code></li>
	<li><code>1 &lt;= prices[i] &lt;= 1000</code></li>
	<li>The elements in <code>products</code> are <strong>unique</strong>.</li>
	<li><code>1 &lt;= product.length &lt;= products.length</code></li>
	<li><code>amount.length == product.length</code></li>
	<li><code>product[j]</code> exists in <code>products</code>.</li>
	<li><code>1 &lt;= amount[j] &lt;= 1000</code></li>
	<li>The elements of <code>product</code> are <strong>unique</strong>.</li>
	<li>At most <code>1000</code> calls will be made to <code>getBill</code>.</li>
	<li>Answers within <code>10<sup>-5</sup></code> of the actual value will be accepted.</li>
</ul>

---

## 🧠 AI Explanation

### 💡 Intuition

The problem requires tracking the sequence of incoming customers, calculating the total bill for each customer based on product prices, and applying a percentage discount every time the $n$-th customer pays.

To implement this:
1. Fast product price lookup is needed. A **Hash Table (`HashMap`)** allows mapping each `product_id` directly to its `price` in $O(1)$ average time.
2. A single counter `customers` tracks the total number of customers processed so far.
3. Checking `customers % n == 0` determines whether the current customer is eligible for the discount.

---

### 🔍 Approach

1. **Initialization (`Cashier` Constructor):**
   - Stores `n` and `discount` in class member variables.
   - Loops through the `products` and `prices` arrays and populates the `price` hash map (`products[i] -> prices[i]`).

2. **Calculating Bill (`getBill` Method):**
   - **Customer Counter:** Increments `customers` by 1 at the start of each `getBill` invocation.
   - **Subtotal Calculation:** Iterates through the given `product` array, looks up each product's unit price in `price`, multiplies it by the corresponding quantity in `amount`, and accumulates the sum into `bill`. 
   - Note that `bill` is defined as a `long` to guard against potential integer overflow during accumulative multiplication.
   - **Discount Condition:** Checks if `customers % n == 0`:
     - If `true`, applies the discount: `bill * (100 - discount) / 100.0` and returns the resulting `double`.
     - If `false`, returns the total `bill` as a `double` without discount.

---

### 🧩 Algorithm

- **Data Structures:** 
  - `HashMap<Integer, Integer>` to store product ID to unit price mapping.
- **State Variables:** 
  - `customers` (integer counter starting at 0).
- **Formula:**
  - Standard bill calculation: $\text{bill} = \sum (\text{price}[\text{product}[j]] \times \text{amount}[j])$
  - Discounted bill calculation: $\text{bill} \times \frac{100 - \text{discount}}{100.0}$

---

### ✅ Why This Works

- **Correct Pricing:** The `HashMap` maps each unique product ID to its exact price, allowing immediate retrieval during the subtotal calculation.
- **Correct Discount Trigger:** Incrementing `customers` on every `getBill` call ensures that every $n$-th call (when `customers % n == 0`) correctly receives the discount.
- **Floating-Point Precision:** Dividing by `100.0` (a floating-point literal) promotes the operation to `double` arithmetic, avoiding integer division truncation (e.g., avoiding `50 / 100` evaluating to `0`).

---

### ⏱️ Complexity

- **Constructor (`Cashier`):**
  - **Time Complexity:** $O(M)$, where $M$ is the length of `products`. Each product is inserted into the map once.
  - **Space Complexity:** $O(M)$ auxiliary space to store the mapping in the `HashMap`.

- **`getBill` Method:**
  - **Time Complexity:** $O(K)$, where $K$ is the length of the input array `product`. Each lookup and arithmetic operation takes $O(1)$ time on average.
  - **Space Complexity:** $O(1)$ auxiliary space as it only uses local primitive variables.

---

### 🧠 DSA Pattern

- **Hashing (`HashMap`):** Used to map product IDs to their respective prices for $O(1)$ average time lookups.
- **Class Design / Simulation:** State management using instance variables to track total customers across multiple method calls.

---

### ⚠️ Common Mistakes

1. **Integer Division Truncation:** Writing `(100 - discount) / 100` using integer division yields `0` for any `discount < 100`. The code correctly uses floating-point division `/ 100.0`.
2. **Timing of Counter Increment:** Incrementing `customers` *after* the modulo check or forgetting to increment it at all would cause incorrect customers to receive discounts.
3. **Data Type Overflow:** Using a standard 32-bit `int` for `bill` could risk overflow if prices or amounts are large; using `long` prevents this.

---

### 🚀 Optimization Notes

- **Array-based Lookup:** The constraints state `1 <= products[i] <= 200`. Instead of a `HashMap<Integer, Integer>`, a flat array `int[] price = new int[201]` could be used. This avoids auto-boxing `Integer` objects and hash collisions, improving runtime efficiency and memory usage.
- **Counter Reset:** Resetting `customers = 0` whenever `customers % n == 0` prevents `customers` from growing infinitely large over millions of queries (though given the 1000 call constraint, overflow is not an issue in this specific problem).
