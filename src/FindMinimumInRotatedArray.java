public class FindMinimumInRotatedArray {
    /*In this solution we applied modified binary search as the array is rotated so we check the
    middle element with the end element of valid window if middle element is small then
    we do end=mid as there is chance that middle element can also be the answer else
    we do start=mid+1 as middle element is bigger then answer lies in right half
    Time Complexity:O(log N)
    Space Complexity:O(1)
    */
    public int findMin(int[] nums) {
        int start=0,end=nums.length-1;
        while(start<end){
            int mid=start+(end-start)/2;
            if(nums[mid]>nums[end]){
                start=mid+1;
            }else{
                end=mid;
            }
        }
        return nums[start];
    }
}
