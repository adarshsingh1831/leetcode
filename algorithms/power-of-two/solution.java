class Solution {
    public int findGCD(int[] nums) {
        int max=nums[0];
        int min=nums[0];
        for(int i :nums){
            if(i>max){
                max=i;
            }
            if(i<min){
                min=i;
            }
        }
        int gcd=1;
        for (int j=2;j<=min;j++){
            if(min%j==0 && max%j==0){
                gcd=j;
            }
        }
        return gcd;
    }
}