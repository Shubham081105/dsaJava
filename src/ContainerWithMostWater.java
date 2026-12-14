public class ContainerWithMostWater {
    /*In this solution we have to find the two height which can hold most of the water
    to calculate it we must find the area but it depends on the height as well the distance
    between two heights so we use two pointer where one pointer start at left extreme and one at
    right extreme so we claculate the area and check if final answer is more the current
    and change value of answer based on that after that there is possibilty there might the
    height between this two height whose height can be equal or greater than the current height
    with most length and it can give the correct answer so based on that we move the pointer
    left or right and at the end return the answer stored in maxWater.
    Time Complexity:O(N)
    Space Complexity:O(1);
    */
    public int maxArea(int[] height) {
        int maxWater=Integer.MIN_VALUE;
        int i=0;
        int j=height.length-1;
        while(i<j){
            int currWater=Math.min(height[i],height[j])*(j-i);
            maxWater=Math.max(currWater,maxWater);
            if(height[i]<height[j]){
                i++;
            }else{
                j--;
            }
        }
        return maxWater;
    }
}
