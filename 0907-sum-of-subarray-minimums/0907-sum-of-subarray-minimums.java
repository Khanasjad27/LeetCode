import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    private static final long MOD = 1_000_000_007L;

    // NSE = Next Smaller Element ka INDEX (right side mein pehla strictly chhota element, nahi mila toh arr.length)
    private int[] nse(int[] arr) {
        int n = arr.length;
        int[] NSE = new int[n];
        // Stack mein VALUE nahi, INDEX store karna hai taaki distance (nse[i] - i) nikal sakein
        Deque<Integer> s = new ArrayDeque<>();

        // Right se left chalenge kyunki humein right side ka next smaller element chahiye
        for (int i = n - 1; i >= 0; i--) {
            // Agar stack top index ki value >= arr[i] hai, toh woh arr[i] ke aage wale elements ke liye
            // kaam ka nahi hai, isliye pop kar do (yahan '>=' liya hai taaki duplicate minimums double count na hon)
            while (!s.isEmpty() && arr[s.peek()] >= arr[i]) {
                s.pop();
            }

            // Stack khali hai matlab right mein koi chhota element nahi mila, toh boundary 'n' hogi
            NSE[i] = s.isEmpty() ? n : s.peek();

            // Current index 'i' ko stack mein push kar do
            s.push(i);
        }

        return NSE;
    }

    // PSEE = Previous Smaller or Equal Element ka INDEX (left side mein pehla chhota ya barabar element, nahi mila toh -1)
    private int[] psee(int[] arr) {
        int n = arr.length;
        int[] PSEE = new int[n];
        // Yahan bhi INDEX store hoga, array ki value nahi
        Deque<Integer> s = new ArrayDeque<>();

        // Left se right chalenge ('i++' aur 'i < n' taaki last element bhi cover ho)
        for (int i = 0; i < n; i++) {
            // Strictly '>' liya hai taaki NSE ('>=') ke saath milkar har subarray sirf ek baar count ho
            while (!s.isEmpty() && arr[s.peek()] > arr[i]) {
                s.pop();
            }

            // Left mein kuch nahi mila toh boundary -1 hogi
            PSEE[i] = s.isEmpty() ? -1 : s.peek();

            // Index 'i' push karo, arr[i] nahi
            s.push(i);
        }

        return PSEE;
    }

    public int sumSubarrayMins(int[] arr) {
        // 'long' rakha hai taaki addition aur multiplication mein int overflow na ho
        long total = 0;
        int[] psee = psee(arr);
        int[] nse = nse(arr);

        for (int i = 0; i < arr.length; i++) {
            // arr[i] ko minimum maan kar left side mein kitne starting points ban sakte hain
            long leftCount = i - psee[i];

            // arr[i] ko minimum maan kar right side mein kitne ending points ban sakte hain
            long rightCount = nse[i] - i;

            // Total subarrays jahan arr[i] minimum hai = leftCount * rightCount
            long subarrays = (leftCount * rightCount) % MOD;

            // Un saare subarrays ka sum contribution = subarrays * arr[i]
            long contribution = (subarrays * arr[i]) % MOD;

            total = (total + contribution) % MOD;
        }

        return (int) total;
    }
}