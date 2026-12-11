class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> temp = new ArrayList<>();
        long ans = 1;
        temp.add(1);
        for(int j = 1; j <= rowIndex; j++) {
            ans = ans * (rowIndex + 1 - j);
            ans = ans / j;
            temp.add((int)ans);
        }
        return temp;
    }
}