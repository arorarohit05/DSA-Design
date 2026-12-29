import java.util.Arrays;

public class NoOfMeetingRooms {

    public static int meetingRooms(int[][] meetings){
        int n = meetings.length;
        int[] start = new int[n]; //+1
        int[] end = new int[n];

        for(int i=0;i<n;i++){
            start[i] = meetings[i][0];
            end[i] = meetings[i][1];
        }

        Arrays.sort(start);
        Arrays.sort(end);

        int i=0;
        int j=0;
        int rooms=0;//active right now
        int maxRooms = 0; // active maximum

        // 0   5.   10.  15.  20  25.  30
        // s.  s.        s
//.                  e         e        e
        // 1.   2    1   2.    1        0

        //0          //10
        //5          //20 j
        //15         //30
        // i
        // sweeping
        while(i<n){
            if(start[i]<end[j]){
                rooms++;
                maxRooms = Math.max(maxRooms,rooms);
                i++;
            }
            else{
                rooms--;
                j++;
            }
        }

        return maxRooms;
    }

    static void main() {
        int[][] intervals = {{1,3},
                {2,6},
                {5,10},
                {9,12}};//2

        int[][] intervals1 = {{0,30},
                {5,10},
                {15,20}};//2

        System.out.println(meetingRooms(intervals1));
    }
}
