class Solution {
    public int minDeletions(String s) {
        HashMap<Character,Integer>hm=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        HashSet<Integer>hs=new HashSet<>();
        int del=0;
        for(int freq:hm.values()){
            while(freq>0&&hs.contains(freq)){
                freq--;
                del++;
            }
            hs.add(freq);
        }
        return del;
    }
}
