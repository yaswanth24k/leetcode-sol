class Solution {
    public int findKthPositive(int[] arr, int k) {
        HashSet<Integer> set=new HashSet<>(); 
        int n=arr.length;
        for(int num:arr){
            set.add(num);
        }
        int i=1;
        int count=0;
        while(count<k){
            if(!set.contains(i)){
                count++;
            }
            if(count==k){
                return i;
            }
            i++;
        }
        return i;
    }
}
