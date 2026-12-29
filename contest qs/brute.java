class Solution {
    public long extremumRatioSum(int[] nums) {
        long sum=0;
       for(int i=0;i<nums.length;i++){
           int min=Integer.MAX_VALUE;
           int max=Integer.MIN_VALUE;
           for(int j=i;j<nums.length;j++){
               min=Math.min(min,nums[j]);
               max=Math.max(max,nums[j]);
               long div=min/max;
               sum+=div;
           }
           
       }
     return sum;
    }
}
