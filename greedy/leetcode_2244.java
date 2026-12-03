class Solution {
    public int minimumRounds(int[] tasks) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<tasks.length;i++){
            int key=tasks[i];
            hm.put(key,hm.getOrDefault(key,0)+1);
        }
        int ans=0;
        for(int keys:hm.keySet()){
            int val=hm.get(keys);
            if(val==1){
                return -1;
            }
            ans=ans+(val+2)/3;
        }
        return ans;
    }
}
