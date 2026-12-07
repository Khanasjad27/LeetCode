class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> s = new ArrayDeque<>();

        for (int i = 0; i < asteroids.length; i++) {

            // agar hamara ele postive hai to hi hum add karege initially
            if (asteroids[i] > 0) {
                s.push(asteroids[i]);
            } else {
                int curr = Math.abs(asteroids[i]);
                // agar hamara jo absolutr of current value hai agar w bada hia matlab collision -vs side hai therfore hum stack me se pop kardege
                while (!s.isEmpty() && curr > s.peek() && s.peek() > 0) {
                    s.pop();
                }

                // ye ek check laga rahe hai coz
                if (!s.isEmpty() && curr == s.peek()) {
                    s.pop();
                } else if (s.isEmpty() || s.peek() < 0) {
                    // agar hamar list me already -ve inserted hai ya to list empty hai to hi -ve add hoga
                    s.push(asteroids[i]);
                }
            }
        }
        // humne ek array banaya res naam se and usko ulte dir me loop chalaya and pop karke store karliya
        int[] res = new int[s.size()];
        for (int i = res.length - 1; i >= 0; i--) {
            res[i] = s.pop();
        }
        return res;
    }
}