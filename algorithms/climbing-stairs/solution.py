class Solution(object):
    def climbStairs(self, n):
        a=1
        b=2
        if n==1 or n==2:
            return n
        for _ in range(3,n+1):
            a,b=b,a+b
        return b
        
       

