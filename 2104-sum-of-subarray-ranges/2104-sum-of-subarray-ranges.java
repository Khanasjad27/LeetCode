class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        // 1. Maximum ke liye boundaries:
        // pge[i]  -> left mein pehla element jo STRICTLY bada ho (> nums[i]), ya -1
        // ngee[i] -> right mein pehla element jo BADA YA BARABAR ho (>= nums[i]), ya n
        int[] pge = prevGreater(nums);
        int[] ngee = nextGreaterOrEqual(nums);

        // 2. Minimum ke liye boundaries:
        // pse[i]  -> left mein pehla element jo STRICTLY chhota ho (< nums[i]), ya -1
        // nsee[i] -> right mein pehla element jo CHHOTA YA BARABAR ho (<= nums[i]), ya n
        int[] pse = prevSmaller(nums);
        int[] nsee = nextSmallerOrEqual(nums);

        long sumMax = 0;
        long sumMin = 0;

        for (int i = 0; i < n; i++) {
            // Kitne subarrays mein nums[i] maximum banega
            long leftMax = i - pge[i];
            long rightMax = ngee[i] - i;
            sumMax += (long) nums[i] * leftMax * rightMax;

            // Kitne subarrays mein nums[i] minimum banega
            long leftMin = i - pse[i];
            long rightMin = nsee[i] - i;
            sumMin += (long) nums[i] * leftMin * rightMin;
        }

        return sumMax - sumMin;
    }

    // Left se right chalenge: strictly bada element (> arr[i]) dhoondhne ke liye
    private int[] prevGreater(int[] arr) {
        int n = arr.length;
        int[] res = new int[n];
        Deque<Integer> stack = new ArrayDeque<>(); // indices store karega

        for (int i = 0; i < n; i++) {
            // Agar stack top ki value chhoti ya barabar hai, toh wo left strictly greater nahi ban sakti
            while (!stack.isEmpty() && arr[stack.peek()] <= arr[i]) {
                stack.pop();
            }
            res[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        return res;
    }

    // Right se left chalenge: bada ya barabar element (>= arr[i]) dhoondhne ke liye
    private int[] nextGreaterOrEqual(int[] arr) {
        int n = arr.length;
        int[] res = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) {
            // Yahan strictly '<' rakha hai taaki '==' wale elements pop na hon aur >= boundary mile
            while (!stack.isEmpty() && arr[stack.peek()] < arr[i]) {
                stack.pop();
            }
            res[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }
        return res;
    }

    // Left se right chalenge: strictly chhota element (< arr[i]) dhoondhne ke liye
    private int[] prevSmaller(int[] arr) {
        int n = arr.length;
        int[] res = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            // Agar stack top ki value badi ya barabar hai, toh wo left strictly smaller nahi ban sakti
            while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
                stack.pop();
            }
            res[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        return res;
    }

    // Right se left chalenge: chhota ya barabar element (<= arr[i]) dhoondhne ke liye
    private int[] nextSmallerOrEqual(int[] arr) {
        int n = arr.length;
        int[] res = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) {
            // Yahan strictly '>' rakha hai taaki '==' wale elements pop na hon aur <= boundary mile
            while (!stack.isEmpty() && arr[stack.peek()] > arr[i]) {
                stack.pop();
            }
            res[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }
        return res;
    }
}