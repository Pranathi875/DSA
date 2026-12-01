class Solution {
    public long maximumHappinessSum(int[] happiness, int k) {
        Arrays.sort(happiness);
        long sum=0;
        long count=0;//no. of child picked
        for(int i=happiness.length-1;i>=happiness.length-k;i--){
            sum+=Math.max(happiness[i]-count,0);
            count++;
        }
        return sum;
    }
}
