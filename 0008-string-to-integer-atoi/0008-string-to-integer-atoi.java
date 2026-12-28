class Solution {
    public int myAtoi(String s) {
        int n=s.length();
        int i=0;
        //skip leading space
        for(;i<n;i++)
        {
            if(s.charAt(i)!=' ')
            break;
        }
        //read sign
        int sign=1;
        if(i<n&&(s.charAt(i)=='-'||s.charAt(i)=='+'))
        {
            if(s.charAt(i)=='-'){
            sign=-1;
            }
            i++;
        }
        //read digit with overflow stack
        int result=0;
        for(;i<n;i++)
        {
            char ch=s.charAt(i);
            if(ch<'0'||ch>'9'){
            break;
        }
        int d=ch-'0';
          if(result>Integer.MAX_VALUE/10||(result==Integer.MAX_VALUE/10&&d>7)){
            return sign==1?Integer.MAX_VALUE:Integer.MIN_VALUE;
          }
          result=result*10+d;
        }
        return result*sign;
    }
}