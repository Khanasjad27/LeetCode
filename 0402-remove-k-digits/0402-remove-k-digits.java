class Solution {
    public String removeKdigits(String num, int k) {
        Deque<Character> s = new ArrayDeque<>();

        for(int i=0; i<num.length(); i++){
            // agar hamara stack empty nhi hia n k>0 hai aur peek ki value badhi hia curr se to pop kardo
            // jab pop kareg matlab usko hum hatare hia therefore hum k ko bhi kam karege
            while(!s.isEmpty() && num.charAt(i) < s.peek() && k>0){
                s.pop();
                k--;
            }
            // Current digit ko stack ke top par push karo
            s.push(num.charAt(i));
        }
        // BaseCAse 1
        // agar loop ke baad bhi bacha hia like sirf agar 2nd condition staify nhi hui (i.e  num.charAt(i) < s.peek()) [examole: 123456]
        //  s.push(curr); => isse already saare ele push hue hia therefore jo last me push hue hai unko remove kardo
        while(!s.isEmpty() && k>0){
            s.pop();
            k--;
        }

        // now hum stack se pop karege and usko revrse kardege
        StringBuilder sb = new StringBuilder();
        while(!s.isEmpty()){
            sb.append(s.pop());
        }
        sb.reverse();

        // baseCase 2 
        // agar starting me zero hai to usko hata do
        int idx = 0;
        // iab tak hamara index chota hia hia sb ki length se n agar sble index pe zero aaya to index ko incremnet kardege
        while(idx < sb.length() && sb.charAt(idx) == '0'){ 
            idx++;
        }

        String ans = sb.substring(idx);  //isse kya hu ki hamar index zero se hat ke wo indx pe chala gaya jaha havue staring m non-zero hai n wahi index se hum hamara answer me daal rahi hia

        // Agar saare digits ya zeros hat gaye toh "0" return karo
        return ans.isEmpty() ? "0" : ans;

    }
}