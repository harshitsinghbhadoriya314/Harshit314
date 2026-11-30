class Cashier {
    HashMap<Integer, Integer> pr_prices = new HashMap<>();
    int n; 
    int discount;
    int count = 0;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.count = 0; 
        this.n = n;
        this.discount = discount;
        for(int pr = 0; pr < products.length; pr++){
            pr_prices.put(products[pr], prices[pr]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        int bill = 0;
        int total = 0;
        for(int op = 0; op < amount.length; op++){
            bill = amount[op] * pr_prices.get(product[op]);
            total += bill;
        }
        count++;
        if (count % n == 0){
            return total * ((double)(100 - discount) / 100);
        }
        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */