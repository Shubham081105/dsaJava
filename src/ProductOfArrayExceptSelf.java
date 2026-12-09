public class ProductOfArrayExceptSelf{
    /*In this solution we are using something similar to prefix ans suffix
    * sum but instead of addition we are multiplying
    * Time Complexity:O(N) as we traverse the entire array twice
    * Space Complexity:O(N) to store the output*/
    public int[] productExceptSelf(int[] nums) {
        int[] ans=new int[nums.length];
        int factor=1;
        for(int i=0;i<nums.length;i++){
            if(i==0){
                ans[i]=1;
            }else{
                ans[i]=factor;
            }
            factor*=nums[i];
        }
        factor=1;
        for(int i=nums.length-1;i>=0;i--){
            if(i==nums.length-1){
                ans[i]*=1;
            }else{
                ans[i]*=factor;
            }
            factor*=nums[i];
        }
        return ans;
    }
}
