class Solution {
    public boolean isPowerOfThree(int n) {
        if(n<=0)
        return false;
        for(int i=n;i>1;i=i/3)
        {
            if(i%3!=0)
            return false;
        }
        return true;
    }
}