class Solution {
    public boolean canAliceWin(int n) {
        int t=10;
        if(n<t){
            return false;
        }
        while(n>=t){
            n=n-t;
            t--;
            if(n<t){
               return t%2==1;
            }
        }
        return false;
    }
}
