class Solution {
    public int minDeletion(String s, int k) {
        int ans=0;
        HashMap<Character,Integer>hm=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        int temp[]=new int[hm.size()];
        int j=0;
        for(char key:hm.keySet()){
            int val=hm.get(key);
            temp[j]=val;
            j++;
        }
        Arrays.sort(temp);
        int remove=hm.size()-k;
        for(int i=0;i<remove;i++){
            ans+=temp[i];
        }
        return ans;
    }
}
