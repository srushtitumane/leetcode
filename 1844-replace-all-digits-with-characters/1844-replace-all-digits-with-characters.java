class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder(s);
        for(int i=1;i<s.length();i+=2){
            int j=sb.charAt(i)-'0';
            int ch=sb.charAt(i-1)+j;
            sb.setCharAt(i,(char)ch);

        }
        return sb.toString();
        
    }
}