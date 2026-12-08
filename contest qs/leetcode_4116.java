class Solution {
    public String[] assignUmbrella(int[] rain) {
        String ans[]=new String[rain.length];
        int alice=0;
        int bob=0;
        for(int i=0;i<rain.length-1;i++){
            boolean aliceNeed=false;
            boolean bobNeed=false;
            if(rain[i]==rain[i+1]){
                if(rain[i]==1)
                  aliceNeed=true;
            }
            if(rain[i]==1){
                bobNeed=true;
            }
            if((aliceNeed==true&&bobNeed==false)||(aliceNeed==false&&bobNeed==true)){
                if(aliceNeed){
                    ans[i]="Alice";
                    alice++;
                }
                else{
                    ans[i]="Bob";
                    bob++;
                }
            }
            else if(aliceNeed==true&&bobNeed==true){
                if(alice<=bob){
                    alice++;
                    ans[i]="Alice";
                }
                else{
                    bob++;
                    ans[i]="Bob";
                }
            }
            else{
                ans[i]="None";
            }
        }
        if(rain[rain.length-1]==1){
            ans[ans.length-1]="Bob";
        }
        else{
            ans[ans.length-1]="None";
        }
        return ans;
    }
}
