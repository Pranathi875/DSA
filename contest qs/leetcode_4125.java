class Solution {
    public int findMirrorException(int[] nums) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int key=nums[i];
            hm.put(key,hm.getOrDefault(key,0)+1);
        }
        for(int keys:hm.keySet()){
            String str=String.valueOf(keys);
            StringBuilder sb=new StringBuilder(str);
            sb=sb.reverse();
            str=sb.toString();
            int rev=Integer.parseInt(str);
            if(!hm.containsKey(Integer.parseInt(str))){
                return keys;
            }
        }
        return -1;
    }
}
