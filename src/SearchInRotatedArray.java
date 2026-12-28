public class SearchInRotatedArray {
    /* In this solution we use modified binary search as the array is right rotated
    we know if the we find there is possiblity that from start to mid it is been rotated then we
    check if target lies in that range if not then check in other half similarily if the
    start is rotated part but mid is the starting part of original array so we check if the target
    lies in mid to end range if yes then check there if not then left half part
    Time Complexity:O(log n)
    Space Complexity:O(1)
    */
    public int search(int[] nums, int target) {
        int start=0,end=nums.length-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(target==nums[mid]){
                return mid;
            }else if(nums[start]<=nums[mid]){
                if(nums[start]<=target && target<nums[mid]){
                    end=mid-1;
                }else{
                    start=mid+1;
                }
            }else{
                if(nums[mid]<target && nums[end]>=target){
                    start=mid+1;
                }else{
                    end=mid-1;
                }
            }
        }
        return -1;
    }
}
