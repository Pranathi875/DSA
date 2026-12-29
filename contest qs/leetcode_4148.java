class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
       HashMap<Character,Integer>hm=new HashMap<>();
       int count=0;
       for(int i=0;i<limits.length;i++){
           char ch=chars.charAt(i);
           hm.put(ch,limits[i]);
       }
       for(int i=0;i<word.length();i++){
           char ch=word.charAt(i);
           if(!hm.isEmpty()){
               if(hm.containsKey(ch)){
                   if(hm.get(ch)>0){
                       hm.put(word.charAt(i),hm.get(word.charAt(i))-1);
                       count++;
                   }
               }
           }
       }
        return count;
    }
}
