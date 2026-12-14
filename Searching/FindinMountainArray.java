/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */
 
class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int high=mountainArr.length()-1;
        int low=0;
        while(low<high){
            int mid=low+(high-low)/2;
            if(mountainArr.get(mid)<mountainArr.get(mid+1)){
                low=mid+1;
            }
            else{
                high=mid;
            }
        }
        int peak=high;
        low=0;
        high=peak;
       while(low<=high){
        int mid=low+(high-low)/2;
        int n=mountainArr.get(mid);
        if(n==target){
            return mid;
        }
        else if(n>target){
            high=mid-1;
        }
        else{
            low=mid+1;
        }
       }
    low=peak;
    high=mountainArr.length()-1;
     while(low<=high){
       int mid=low+(high-low)/2;
        int n=mountainArr.get(mid);
        if(n==target){
            return mid;
        }
        else if(n>target){
            low=mid+1;
        }
        else{
            high=mid-1;
        }
       }
       return -1;
    }
}
