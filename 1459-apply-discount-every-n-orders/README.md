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
The problem requires simulating a supermarket cashier system where every $n$-th customer receives a percentage discount on their bill.

To implement this efficiently:
1. We need fast lookups for product prices by product ID. Store the mapping of `product ID -> price` in a hash map during initialization.
2. Maintain a running counter of total customers served (`customers`).
3. For each customer in `getBill`, calculate their total subtotal, increment the customer counter, and use the modulo operation (`customers % n == 0`) to check if they are the $n$-th customer eligible for the discount.

---

### 🔍 Approach

1. **Initialization (`Cashier` Constructor)**:
   - Save `n` and `discount` in class fields.
   - Populate the `price` map (a `HashMap<Integer, Integer>`) by iterating through the `products` and `prices` parallel arrays.

2. **Calculating Bill (`getBill` Method)**:
   - Increment the customer counter: `customers++`.
   - Initialize a 64-bit integer `bill = 0` to accumulate the total cost.
   - Loop through the customer's items using index `j`: lookup `product[j]` in the `price` hash map, multiply by `amount[j]`, and add to `bill`.
   - Check if this customer is the $n$-th customer:
     - If `customers % n == 0`, apply the discount: `bill * (100 - discount) / 100.0`. Division by `100.0` ensures the operation promotes the result to double floating-point precision.
     - Otherwise, return `bill` (implicitly cast to `double`).

---

### 🧩 Algorithm

1. **Constructor Phase**:
   - For $i = 0$ to $\text{products.length} - 1$:
     $$\text{price.put}(\text{products}[i], \text{prices}[i])$$

2. **`getBill` Phase**:
   - $\text{customers} \leftarrow \text{customers} + 1$
   - $\text{bill} \leftarrow 0$
   - For $j = 0$ to $\text{product.length} - 1$:
     $$\text{bill} \leftarrow \text{bill} + (\text{price.get}(\text{product}[j]) \times \text{amount}[j])$$
   - Condition:
     $$\text{Result} = \begin{cases} \text{bill} \times \frac{100 - \text{discount}}{100.0} & \text{if } \text{customers} \bmod n = 0 \\ \text{bill} & \text{otherwise} \end{cases}$$

---

### ✅ Why This Works

- **Constant-Time Lookups**: `HashMap.get()` allows $O(1)$ average-time price retrieval for each product during `getBill`.
- **Modulo Discount Check**: Instead of resetting the customer count every time it reaches $n$, using `customers % n == 0` correctly identifies every $n$-th customer ($n, 2n, 3n, \dots$) while keeping `customers` strictly increasing.
- **Floating-Point Precision**: Using `/ 100.0` instead of integer division `/ 100` ensures that fractional discount values are correctly calculated as floating-point numbers (`double`).

---

### ⏱️ Complexity

- **Constructor**:
  - **Time Complexity:** $\mathcal{O}(P)$, where $P$ is the number of products (`products.length`), since we insert each product into the `HashMap` once.
  - **Space Complexity:** $\mathcal{O}(P)$ to store all $P$ product-price pairs in the hash map.

- **`getBill` Method**:
  - **Time Complexity:** $\mathcal{O}(K)$ per call, where $K$ is the number of items purchased by the customer (`product.length`), due to iterating over the array and doing $O(1)$ map lookups.
  - **Space Complexity:** $\mathcal{O}(1)$ auxiliary space per call.

---

### 🧠 DSA Pattern

- **Hashing / Hash Map**: Used to achieve $O(1)$ price lookups per product ID.
- **Object-Oriented Design / State Simulation**: Class state maintenance (`customers` counter, stored configurations `n` and `discount`).

---

### ⚠️ Common Mistakes

1. **Integer Division Bug**:
   Writing `(100 - discount) / 100` using integers instead of `/ 100.0` would cause truncation to `0` for any discount less than 100%, resulting in a bill of `0.0`. Your solution correctly uses `100.0`.
2. **Counter Reset vs. Modulo**:
   Attempting to manually reset `customers = 0` when `customers == n` works, but using `customers % n == 0` is cleaner and avoids manual reset logic.
3. **Overflow Risk**:
   While the problem constraints ($200 \text{ items} \times 1000 \text{ price} \times 1000 \text{ amount} = 2 \times 10^8$) fit within standard 32-bit signed integer limits, declaring `long bill = 0;` is good defensive practice to prevent arithmetic overflow.

---

### 🚀 Optimization Notes

- **Array-Based Direct Addressing**:
  Since product IDs are guaranteed to be small integers ($1 \le \text{products}[i] \le 200$), a fixed-size array `int[] price = new int[201]` could be used instead of `HashMap<Integer, Integer>`. This would eliminate object boxing (`Integer`) and hash map overhead, leading to lower memory consumption and faster access times. However, the current `HashMap` approach is clean, readable, and well within time limit bounds.
