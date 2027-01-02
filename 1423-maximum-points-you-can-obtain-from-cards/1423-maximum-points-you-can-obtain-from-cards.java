class Solution {
    public int maxScore(int[] cardPoints, int k) {
       int n = cardPoints.length;
       int i = 0;
       int sum = 0;
       int maxSum = Integer.MIN_VALUE;
       while(i < k) {
         sum += cardPoints[i];
         i++;
       }
       i = n-1;
       int j = k-1;
       maxSum = sum;
       while(i >= n-k && j >= 0) {
        sum -= cardPoints[j];
        sum += cardPoints[i];
        maxSum = Math.max(maxSum, sum);
        i--;
        j--;
       }
       return maxSum;
    }
}