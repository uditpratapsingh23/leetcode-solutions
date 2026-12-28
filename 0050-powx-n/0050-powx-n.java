class Solution {
    public double myPow(double x, int n) {
        long exp=n;
        boolean negative=exp<0;
       if(negative)
       {
        exp=-exp;
       }
        double result=1;
        for(;exp>0;exp=exp/2)
        {
            if(exp%2==1)
            {
                 result *=x;
            }
            x*=x;
        }
        return negative?1/result:result;
    }
}