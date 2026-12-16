public class TrappingRainWater {
    /* In this solution we use suffix and prefix max to solve in this question we have
    find in given elevated map how much water can be trapped to water to be trapped at
    particular position it must be surrounded by something higher from both side and it can
    only store the water from it height to the minimum height between from both side.
    Time Complexity:O(N)
    Space Complexity:O(N)
    */
    public int trap(int[] height) {
        int water=0;
        int[] suffixArr=new int[height.length];
        suffixArr[height.length-1]=0;
        for(int i=height.length-2;i>=0;i--){
            suffixArr[i]=Math.max(suffixArr[i+1],height[i+1]);
        }
        int maxPrefix=height[0];
        for(int i=1;i<height.length-1;i++){
            water+=Math.min(suffixArr[i],maxPrefix)<height[i]?0:Math.min(suffixArr[i],maxPrefix)-height[i];
            maxPrefix=Math.max(maxPrefix,height[i]);
        }
        return water;
    }
}
