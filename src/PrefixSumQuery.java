public class PrefixSumQuery {
    private int[] prefixSum;
    public PrefixSumQuery(int[] nums) {
        this.prefixSum=new int[nums.length+1];
        prefixSum[0]=0;
        for(int i=1;i<prefixSum.length;i++){
            prefixSum[i]=prefixSum[i-1]+nums[i-1];
        }
    }

    public int sumRange(int left, int right) {
        return prefixSum[right+1]-prefixSum[left];
    }
}
