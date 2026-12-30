class Solution {
    public boolean lemonadeChange(int[] bills) {
       int n = bills.length;
       int fives = 0;
       int tens = 0;
       int twentys = 0;
       for(int i = 0; i < n; i++) {
        if(bills[i] == 5) {
            fives++;
        } else if(bills[i] == 10) {
            if(fives == 0) return false;
            tens++;
            fives--;
        } else {
            if(fives == 0) return false;
            if(tens == 0 && fives < 3) return false;
            twentys++;
            if(tens > 0 && fives > 0) {
                tens--;
                fives--;
            } else if(fives >= 3) {
                fives -= 3;
            }
        }
       }
        return true;
    }
}