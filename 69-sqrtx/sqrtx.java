class Solution {
    public int mySqrt(int x) {
        if(x==0){
            return 0;
        }
        if(x<2){
            return 1;
        }
        int ans=0;
        for(int i=1;i<=x/i;i++){
            ans=i;
        }
        return ans;
    }
}