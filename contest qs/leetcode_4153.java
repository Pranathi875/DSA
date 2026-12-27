class Solution {
    public int maxLevel(int x, int fr, int sr, int t) {
       while((x<100)&&((x<70&&t>=fr)||(x>=70&&t>=sr))){
           if(x<70){           
                   t=t-fr;
                   x++;           
           }
           else{  
               t=t-sr;
               x++;          
           }
       }
        return x;
    }
}
