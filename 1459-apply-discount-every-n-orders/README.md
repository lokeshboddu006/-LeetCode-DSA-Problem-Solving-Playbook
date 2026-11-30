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

The problem requires simulating a supermarket cashier system where every $n$-th customer gets a percentage discount. 

To solve this efficiently:
1. We need $O(1)$ lookups to find the price of any product by its ID. A hash map (`HashMap<Integer, Integer>`) directly maps each product ID to its price.
2. We need to track the customer count. An internal counter incremented on every call to `getBill` keeps track of the 1-based order of customers.
3. We check if the customer qualifies for a discount using modulo arithmetic (`customers % n == 0`).

---

### 🔍 Approach

1. **Initialization (`Cashier` constructor)**:
   - Stores `n` and `discount` in class member variables.
   - Iterates through the given `products` and `prices` arrays simultaneously, inserting each `(product[i], price[i])` key-value pair into the `price` hash map.

2. **Calculating the Bill (`getBill` method)**:
   - **Customer Counter**: Increments `customers` by 1 to record the arrival of the current customer.
   - **Subtotal Accumulation**: Initializes `long bill = 0`. Iterates over the `product` array, retrieves the price of `product[j]` from the `price` map, multiplies it by `amount[j]`, and adds it to `bill`.
   - **Discount Check**: 
     - If `customers % n == 0`, the customer is the $n$-th (or $2n$-th, $3n$-th, etc.) customer. The discount formula `bill * (100 - discount) / 100.0` is applied and returned as a `double`.
     - Otherwise, the full `bill` is returned as a `double`.

---

### 🧩 Algorithm

- **Data Structure**: `HashMap<Integer, Integer>` mapping `product_id -> price`.
- **State Machine / Counter**: `customers` (integer).
- **Subtotal Calculation**:
  $$\text{bill} = \sum_{j=0}^{\text{product.length}-1} \text{price}[product[j]] \times amount[j]$$
- **Discount Condition**:
  $$\text{Total} = \begin{cases} \text{bill} \times \frac{100 - \text{discount}}{100.0} & \text{if } \text{customers} \pmod n = 0 \\ \text{bill} & \text{otherwise} \end{cases}$$

---

### ✅ Why This Works

- **$O(1)$ Product Lookup**: The hash map allows direct querying of prices without scanning the product list for each item in the customer's cart.
- **Sequential Counting**: Incrementing `customers` at the start of `getBill` ensures 1-based indexing for customer visits.
- **Modulo Precision**: `customers % n == 0` accurately flags every $n$-th call to `getBill`.
- **Floating-Point Division**: Diving by `100.0` (a double literal) promotes the expression `bill * (100 - discount)` to floating-point arithmetic, preventing integer division truncation.

---

### ⏱️ Complexity

- **Constructor**:
  - **Time Complexity**: $\mathcal{O}(M)$, where $M$ is the length of the `products` array, as each product is inserted into the hash map once.
  - **Space Complexity**: $\mathcal{O}(M)$ to store the product-to-price mapping in the `HashMap`.

- **`getBill` Method**:
  - **Time Complexity**: $\mathcal{O}(K)$, where $K$ is the length of the customer's `product` array. For each item, the hash map lookup and arithmetic operations take $\mathcal{O}(1)$ time.
  - **Space Complexity**: $\mathcal{O}(1)$ auxiliary space as calculations are performed in-place using scalar variables.

---

### 🧠 DSA Pattern

- **Hashing / Hash Map**: Used for fast key-value lookups (`product ID -> price`).
- **Simulation / State Tracking**: Maintaining internal class state (`customers`) to keep track of invocations and apply business logic conditionally.

---

### ⚠️ Common Mistakes

1. **Integer Division Truncation**: Writing `/ 100` instead of `/ 100.0` would cause Java to perform integer division before converting to `double`, losing the decimal portion of the discounted bill.
2. **Modulo vs Counter Reset**: Trying to reset `customers = 0` after every discount instead of using `customers % n == 0`. While resetting works, modulo is simpler and less prone to off-by-one errors.
3. **Integer Overflow**: Using `int` for `bill` could cause an overflow if a customer buys large quantities of high-priced items. Your solution correctly uses `long bill = 0;` to avoid this issue.

---

### 🚀 Optimization Notes

- The current implementation is optimal for time and space using `HashMap`.
- Since the problem constraints state `1 <= products[i] <= 200`, a fixed-size integer array `int[] price = new int[201]` could technically replace `HashMap<Integer, Integer>` to avoid object overhead and hashing overhead. However, `HashMap` is already well within performance limits and supports arbitrary product IDs seamlessly.
