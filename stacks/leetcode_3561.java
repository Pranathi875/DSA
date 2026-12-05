class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        Stack<Character>st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(!st.isEmpty()&&((Math.abs(st.peek()-ch)==1)||Math.abs(st.peek()-ch)==25)){
                st.pop();
            }
            else{
                st.push(ch);
            }
        }
        while(!st.isEmpty()){
            char ch=st.pop();
            sb.append(ch);
        }
        sb.reverse();
        return sb.toString();
    }
}
