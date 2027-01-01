class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;
        List<int[]> temp = new ArrayList<>();
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        temp.add(intervals[0]);
        for(int i = 1; i < n; i++) {
            if(intervals[i][0] <= temp.get(temp.size()-1)[1]) {
                int j = temp.size()-1;
                int minStart = 0;
                int maxEnd = 0;
                while(temp.size() > 0 && intervals[i][0] <= temp.get(temp.size()-1)[1]) {
                   minStart = Math.min(temp.get(temp.size()-1)[0], intervals[i][0]);
                   maxEnd = Math.max(temp.get(temp.size()-1)[1], intervals[i][1]);
                   temp.remove(temp.size()-1);
                }
                temp.add(new int[]{minStart, maxEnd});
            } else {
                temp.add(intervals[i]);
            }
        }
        int[][] result = new int[temp.size()][2];
        for(int i = 0; i < temp.size(); i++) {
            result[i] = temp.get(i);
        }
        return result;
     }
}
