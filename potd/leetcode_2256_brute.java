class Solution {
    public int minimumAverageDifference(int[] nums) {
        int ans=0;
       int min=Integer.MAX_VALUE;
       int preAvg=0,suffAvg=0;
       int prefSum=0,suffSum=0;
       for(int i=0;i<nums.length;i++){
         for(int j=i+1;j<nums.length;j++){
            suffSum+=nums[j];
         }
         for(int j=0;j<=i;j++){
            prefSum+=nums[j];
         }
         preAvg=prefSum/(i+1);
         suffAvg=(i==nums.length-1)?0:suffSum/(nums.length-i-1);
         if(Math.abs(preAvg-suffAvg)<min){
            min=Math.abs(preAvg-suffAvg);
            ans=i;
         }
         prefSum=0;
         suffSum=0;
       }
       return ans;
    }
}
