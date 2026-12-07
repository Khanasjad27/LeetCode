class MinStack {
    // hamara mai kaam ya hia ki 2 stack banana, 1st jo saari values store karga n 2nd jo min valve store karega (next value should be less than prev value)
    // Ex: st1: [7,8,6,3]  but minSt : [7,6,3] yaha 8 strore nhi hua coz 8 > 7 
    Stack<Integer> st1;
    Stack<Integer> minSt;

    public MinStack() {
        st1 = new Stack<>();
        minSt = new Stack<>();
    }

    public void push(int value) {
        st1.push(value);
        if (minSt.isEmpty() || minSt.peek() >= value) {
            minSt.push(value);
        }
    }

    public void pop() {
        int removedEle = st1.pop();
        if (removedEle == minSt.peek()) {
            minSt.pop();
        }
    }

    public int top() {
        // ya hamara top elements retuen karra hai, therefore direct mai ne main stack ka top return kardiya
        return st1.peek();
    }

    public int getMin() {
        return minSt.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */