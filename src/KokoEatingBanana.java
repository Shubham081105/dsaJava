public class KokoEatingBanana {
    public int minEatingSpeed(int[] piles, int h) {
        int start=1,end=Integer.MIN_VALUE;
        for(int a:piles){
            end=Math.max(end,a);
        }
        long ans=-1;
        while(start<=end){
            int speed=start+(end-start)/2;
            if(calculateHours(piles,speed)<=h){
                ans=speed;
                end=speed-1;
            }else{
                start=speed+1;
            }
        }
        return (int)ans;
    }
    private long calculateHours(int[] piles,int speed){
        long hour=0;
        for(int banana:piles){
            hour+=banana/speed;
            if(banana%speed!=0){
                hour+=1;
            }
        }
        return hour;
    }
}
