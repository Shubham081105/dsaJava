public class MajorityElement {
    public int majorityElement(int[] nums) {
        int candidate = nums[0];
        int vote = 0;
        for (int a : nums) {
            if (vote > 0) {
                if (a == candidate) {
                    vote++;
                } else {
                    vote--;
                }
            }else{
                candidate=a;
                vote++;
            }
        }
        return candidate;
    }
}
