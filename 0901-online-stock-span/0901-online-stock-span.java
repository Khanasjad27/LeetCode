class StockSpanner { // Main class jo stock span ka state maintain karegi.
    private final Deque<int[]> stack; // Har entry ek int[]{price, span} array hogi.

    public StockSpanner() { // Constructor jo naya StockSpanner object initialize karta hai.
        stack = new ArrayDeque<>(); // Khali ArrayDeque banaya gaya hai.
    }

    public int next(int price) { // Naya daily price aane par uska span calculate karta hai.
        int span = 1; // Aaj ka din khud count hoga, isliye initial span 1 hai.

        while (!stack.isEmpty() && stack.peek()[0] <= price) { // Jab tak stack khali na ho aur top price aaj ke price se kam ya barabar ho.
            span += stack.pop()[1]; // Purane price ko pop karke uska span aaj ke span mein jod do.
        }

        stack.push(new int[]{price, span}); // Aaj ka price aur total span stack mein push kar do.
        return span; // Final span value return karo.
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */