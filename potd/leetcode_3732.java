class Solution {
    public long maxProduct(int[] nums) {
        long  max=0;
        long  max2=0;
        for(int x:nums){
            long temp=Math.abs(x);
            if(temp>max){
                max2=max;
                max=temp;
            }
            else if(temp>max2){
                max2=temp;
            }
        }
        return max*max2*100000L;

    }
}
