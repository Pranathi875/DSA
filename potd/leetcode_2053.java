class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer>hm=new HashMap<>();
        HashSet<String>set=new HashSet<>();
        for(int i=0;i<arr.length;i++){
            String str=arr[i];
            hm.put(str,hm.getOrDefault(str,0)+1);
        }
        for(String keys:hm.keySet()){
            int val=hm.get(keys);
            if(val==1){
               set.add(keys);
            }
        }
        HashMap<Integer,String>hm1=new HashMap<>();
        int j=0;
        for(int i=0;i<arr.length;i++){
            if(set.contains(arr[i])){
                hm1.put(j,arr[i]);
                j++;
            }
        }
        if(hm1.size()>=k){
            return hm1.get(k-1);
        }
        return "";
    }
}
