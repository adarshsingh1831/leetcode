class Solution {
    public boolean isPowerOfThree(int n) {
        for (int i=0;i<n;){
            long t = (long) Math.pow(3, i);
            
            if(t==n){
                return true;

            }
            else if(t<=n){
                i++;
            }
            else{
                return false;
            }
        }
        return false;
    }
}