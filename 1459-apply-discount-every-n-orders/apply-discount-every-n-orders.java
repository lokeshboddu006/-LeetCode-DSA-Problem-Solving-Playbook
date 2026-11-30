class Cashier {
private final int n, discount;
    private final Map<Integer, Integer> price = new HashMap<>();
    private int customers = 0;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for (int i = 0; i < products.length; i++) price.put(products[i], prices[i]);
    }
    public double getBill(int[] product, int[] amount) {
        customers++;
        long bill = 0; 
        for (int j = 0; j < product.length; j++) bill += price.get(product[j]) * amount[j];
        if (customers % n == 0) return bill * (100 - discount) / 100.0;
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */