class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        // same question as N meeting in meeting room
        // usme start timr and end time given tha and usme humne ek @d array banake kaam kiya tha
        // ilke phele end time ke hisab se sort kardo
        // then ek last end time variable banalo jisme hamara end time update hoga n count varibale total no. of mmetng count karega
        // end_time => currStart timr  >= endtime
        // now isme hum bust count me se length sub kardege to humko answer miljaaega

        
        // Saari meetings ko unke END time (index 1) ke hisaab se ascending order mein sort kar rahe hain
        // Taaki jo meeting sabse jaldi khatam ho, woh pehle aaye
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        int count = 1;

        // count 1 liya coz phele waala count hora hia
        // therefore humara jo last meet hai wo kahi store hoga n then ussse compare hoga
        int lastMeet = intervals[0][1];

        for(int i=1; i<intervals.length; i++){
            if(intervals[i][0] >= lastMeet){ // start time ko comapre karrae hai end se  isliye intervals[i][0] >= interval[0][1](last time) [][0/1] => 1 indicates end time and 0 indicates curr time /ishi liya humne upar a[1], b[1] likha hia coz hum end time ke hisab se compare karrae hia
                count++;
                lastMeet = intervals[i][1];
            }
        }
          return intervals.length - count;
    }
}