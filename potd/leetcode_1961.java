class Solution {
    public boolean isPrefixString(String s, String[] words) {
      for(int i=0;i<words.length;i++){
        StringBuilder sb=new StringBuilder();
        for(int j=0;j<words.length;j++){
           sb.append(words[j]);
           if(sb.toString().equals(s)){
            return true;
        }
        }
        
      }
      return false;
    


    }
}
