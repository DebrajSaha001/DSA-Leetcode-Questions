class ProductOfNumbers {
    List<Integer> prefix;

    public ProductOfNumbers() {
        prefix = new ArrayList<>();
    }
    
    public void add(int num) {
        // If zero appears, reset prefix products.
        if (num == 0) {
            prefix.clear();
            return;
        }

        // First number after the last zero.
        if (prefix.isEmpty())
            prefix.add(num);

        else {
            int lastProduct = prefix.get(prefix.size() - 1);
            prefix.add(lastProduct * num);
        }
    }
    
    public int getProduct(int k) {
        int n = prefix.size();
        // The requested range contains a zero.
        if (k > n)
            return 0;

        // Product of all numbers after the last zero.
        if (k == n)
            return prefix.get(n - 1);

        // Divide prefix products.
        return prefix.get(n - 1) / prefix.get(n - k - 1);
    }
}

/**
 * Your ProductOfNumbers object will be instantiated and called as such:
 * ProductOfNumbers obj = new ProductOfNumbers();
 * obj.add(num);
 * int param_2 = obj.getProduct(k);
 */