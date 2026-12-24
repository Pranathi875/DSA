class Solution {
    public int bulbSwitch(int n) {
        if(n==0){
            return 0;
        }
       int arr[]=new int[n];
       for(int i=0;i<n;i++){
         arr[i]=0;
       }
       for(int i=1;i<=n;i++){
          for(int j=0;j<n;j++){
             if((j+1)%i==0){
                if(arr[j]==0){
                    arr[j]=1;
                }
                else{
                    arr[j]=0;
                }
             }
          }
       }
       int cnt=0;
       
       for(int i=0;i<n;i++){
         if(arr[i]==1){
            cnt++;
         }
       }
       return cnt;
    }
}
