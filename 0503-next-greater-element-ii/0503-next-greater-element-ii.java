//approch 1 -  hum ek hashmap use karsakte hai jo saare next greate store karllega and agr duplicate number aaege jo uska nxt greater humko miljaaega ->  this approch will not work

// approch 2 - since humko circular dir me gumne hai hum 2*n karge in main loop

class Solution {
    public int[] nextGreaterElements(int[] nums) {
        // Approch 1 (Failed) -> sirf 79 test case fail hue
        // HashMap<Integer, Integer> map = new HashMap<>();
        // Stack<Integer> s = new Stack<>();

        // for(int i =nums.length-1; i>=0; i--){
        //     // agar stack empty hai n stack ka top is less then hamara current then hum pop kardege
        //     while(!s.isEmpty() && s.peek()<= nums[i]){
        //         s.pop();
        //     }

        //     map.put(nums[i], (s.isEmpty()? -1: s.peek()));

        //     s.push(nums[i]);

        // }

        // // now saare element ko hum ek answer array me store kardege n usko return kardege
        // int[] ans = new int[nums.length];
        // for(int i=0; i<ans.length; i++){
        //     ans[i] = map.get(nums[i]);
        // }

        // return ans;

        // Approch 2 -> // yaha approch likhna hai
        // array ki length nikal li taaki bar-bar .length na likhna pade
        int n = nums.length;

        // final answer store karne ke liye array banaya (default sab 0 honge)
        int[] nxtGreater = new int[n];

        // stack me values nahi balki INDEXES store karenge taaki duplicate numbers me confusion na ho
        Stack<Integer> s = new Stack<>();

        // array circular hai (last ke baad 0th index aata hai), isliye 2*n - 1 se 0 tak ulta loop chalaya
        for (int i = (2 * n) - 1; i >= 0; i--) {

            // i ko % n karke actual index nikala (jaise 5 ka % 5 = 0, wrap-around handle karne ke liye)
            int idx = i % n;

            // jab tak stack khali na ho aur stack ke top index ki value current value se choti ya barabar ho, pop karo
            // kyunki chote ya barabar elements aage wale ke liye kabhi "strictly next greater" nahi ban sakte
            while (!s.isEmpty() && nums[s.peek()] <= nums[idx]) {
                s.pop();
            }

            // sirf pehle n indices (i < n) ke liye answer array bharna hai; i >= n sirf stack ko wrap-around elements se warm-up karne ke liye hai
            if (i < n) {
                // agar stack khali hai toh koi greater element nahi mila (-1), warna nums[s.peek()] hi actual next greater value hai
                nxtGreater[idx] = s.isEmpty() ? -1 : nums[s.peek()];
            }

            // current index idx ko stack me push kiya taaki iske left wale elements isko next greater ke roop me dekh sakein
            s.push(idx);
        }

        // saare elements ka next greater array return kar diya
        return nxtGreater;
    }
}