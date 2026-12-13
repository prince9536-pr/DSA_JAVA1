class Solution {
    public boolean isSameAfterReversals(int num) {
        int original = num;
        int rev1 = 0;

        while(num!=0){
            int digit = num%10;
            rev1 = rev1 *10 + digit;
            num = num/10;
        }
        int rev2 = 0;

        while(rev1!=0){
            int rem = rev1%10;
            rev2 = rev2*10 + rem;
            rev1 = rev1/10;
        }
        if(original!=rev2){
            return false;
        }
        return true;
    }
}