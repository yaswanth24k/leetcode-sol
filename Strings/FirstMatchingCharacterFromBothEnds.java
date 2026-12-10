class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        char[] res=s.toCharArray();
        for(int i=0;i<n;i++){
            if(res[i]==res[n-i-1]){
                return i;
            }
        }
        return -1;
    }
}
