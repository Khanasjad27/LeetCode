// for shorter explanation see solution 1 => 26 april

class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> s = new Stack<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = nums2.length - 1; i >= 0; i--) {

            // phele we will check ki agar stack khali mhi hai n stack ka top hamare current se chota hia to hum saare ko remove / pop karege
            while (!s.isEmpty() && s.peek() <= nums2[i]) {
                s.pop();
            }

            // now hum check karege ki agar hamara stack abhi bhi empty hai to hum usem -1 daale dege nhi to hum stack ki peek value ko daaldege
            // ye sub hum map ki value waale me daalege
            map.put(nums2[i], (s.isEmpty()) ? -1 : s.peek());

            // ab hum stack me current ele ko daalege
            s.push(nums2[i]);
        }

        // now hum ek answer waale array banare hia jo hum return karege
        int[] ans = new int[nums1.length];

        for (int i = 0; i < nums1.length; i++) {
            ans[i] = map.get(nums1[i]);
        }

        return ans;
    }
}