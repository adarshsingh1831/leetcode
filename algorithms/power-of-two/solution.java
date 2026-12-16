class Solution {
    public boolean isPowerOfTwo(int n) {
        for (int i=0;i<n;){
            if(1L<<i==n){
                return true;

            }
            else if(1L<<i<=n){
                i++;
            }
            else{
                return false;
            }
        }
        return false;
    }
}