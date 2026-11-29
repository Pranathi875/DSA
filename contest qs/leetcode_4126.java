class Solution {
    public int countValidStrings(int n, int k) {
        int v[]={n,k};
        long ans=1;
        long mod=1000000007;
        for(int i=0;i<v[1];i++){
          ans=(ans*26)%mod;
        }
        for(int i=v[1];i<v[0];i++){
            ans=(ans*25)%mod;
        }
        return (int)ans;
    }
}
