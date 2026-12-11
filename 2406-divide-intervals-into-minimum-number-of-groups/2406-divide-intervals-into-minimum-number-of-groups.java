class Solution {
    public int minGroups(int[][] intervals) {

        // humne isko as a tarin arivial n depature time ke hisam se solve kiya in that qustion 2 differnt array diya hota hia nad we need to ass find the cur total number of platform ki kitna min platform lagega ki we can plass a tarin

        // musT see striver 150. Minimum number of platforms required for a railway => solution and question
        int[] Arrival = new int[intervals.length];
        int[] Departure = new int[intervals.length];

        for (int i = 0; i < intervals.length; i++) {
            Arrival[i] = intervals[i][0];
            Departure[i] = intervals[i][1];
        }

        Arrays.sort(Arrival);
        Arrays.sort(Departure);
        int i = 0;
        int j = 0;
        int curr = 0;
        int totalPlatform = 0;

        while (i < Arrival.length) {
            if (Arrival[i] <= Departure[j]) {
                curr++;
                totalPlatform = Math.max(totalPlatform, curr);
                i++;
            } else {
                curr--;
                totalPlatform = Math.max(totalPlatform, curr);
                j++;
            }
        }

        return totalPlatform;
    }
}