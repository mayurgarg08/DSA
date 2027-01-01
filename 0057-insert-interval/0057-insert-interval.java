class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
       int n = intervals.length;
       List<int[]> temp = new ArrayList<>();
       int i = 0;
       while(i < n && intervals[i][1] < newInterval[0]) {
        temp.add(intervals[i]);
        i++;
       }
       while(i < n && intervals[i][0] <= newInterval[1]) {
         newInterval[0] = Math.min(intervals[i][0], newInterval[0]);
         newInterval[1] = Math.max(intervals[i][1], newInterval[1]);
         i++;
       }  
       temp.add(newInterval);
       while(i < n) {
         temp.add(intervals[i]);
         i++;
       }
       int[][] ans = new int[temp.size()][2];
       for(int j = 0; j < temp.size(); j++) {
          ans[j] = temp.get(j);
       }
       return ans;
    }
}