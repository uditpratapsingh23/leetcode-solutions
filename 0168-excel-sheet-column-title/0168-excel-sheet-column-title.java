class Solution {
    public String convertToTitle(int columnNumber) {
        StringBuilder sb=new StringBuilder();
        for(int n=columnNumber;n>0;n=(n-1)/26)
        {
            int r=(n-1)%26;
            sb.append((char)('A'+r));
        }
        return sb.reverse().toString();
    }
}