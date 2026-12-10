class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalSum=0;
        long min=Long.MAX_VALUE;
        int ans=0;
        long prefixSum=0;
        long suffixSum=0;
        for(int i=0;i<nums.length;i++){
            totalSum+=nums[i];
        }
        for(int i=0;i<nums.length;i++){
            prefixSum+=nums[i];
            long prefixAvg=prefixSum/(i+1);
            suffixSum=totalSum-prefixSum;
            long suffixAvg=(i==nums.length-1)?0:suffixSum/(nums.length-i-1);
            long diff=Math.abs(prefixAvg-suffixAvg);
            if(diff<min){
                min=diff;
                ans=i;
            }
        }
        return ans;
    }
}
