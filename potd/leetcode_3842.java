class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int temp[]=new int[101];
        List<Integer>ls=new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
            temp[bulbs.get(i)]=0;
        }
        for(int i=0;i<bulbs.size();i++){
           if(temp[bulbs.get(i)]==0){
              temp[bulbs.get(i)]=1;
           }
           else{
             temp[bulbs.get(i)]=0;
           }
        }
        for(int i=0;i<bulbs.size();i++){
            if(temp[bulbs.get(i)]==1){
               ls.add(bulbs.get(i));
            }
        }
        ls=new ArrayList<>(new HashSet<>(ls));
        Collections.sort(ls);
         return ls;
    }
}
