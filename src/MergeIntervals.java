import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// comparator comparable...
public class MergeIntervals {

    // 1,10
    // 2,6

    // 1,10
    public static int[][] mergeIntervals(int[][] intervals){
        Arrays.sort(intervals,(a,b)-> Integer.compare(a[0],b[0]));

        List<int[]> result = new ArrayList<>();

        int start = intervals[0][0];//1 // what to merge next
        int end = intervals[0][1];//3

        for(int i=1;i<intervals.length;i++){
            int currentStart = intervals[i][0];//2
            int currentEnd = intervals[i][1];//6

            //overlap
            if(currentStart<=end){
                end = Math.max(end,currentEnd);
            }
            else{
                result.add(new int[]{start,end});
                start=currentStart;
                end = currentEnd;
            }
        }

        result.add(new int[]{start,end});// 8,10
        return result.toArray(new int[result.size()][]);
    }

    //1,3    2,6      8,10     9 10
    // 0     1         2        3
    //.                 c

    // start = 8
    // end = 10
    static void main() {
        int[][] intervals = {{1,3},
                            {2,6},
                            {5,10},
                            {9,12}};

        int[][] mergedIntervals = mergeIntervals(intervals);
        for(int i=0;i<mergedIntervals.length;i++){
            for(int j=0;j<2;j++){
                System.out.print(mergedIntervals[i][j]+" ");
            }
            System.out.println();
        }
    }
}
