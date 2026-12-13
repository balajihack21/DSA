class Solution {
    public String replaceDigits(String s) {

        // int[] arr=new int[26];

        StringBuilder res=new StringBuilder();
        res.append(s.charAt(0));


        for(int i=1;i<s.length();i++){

            if(Character.isDigit(s.charAt(i))){
                int c=s.charAt(i)-'0';
                int prev=(s.charAt(i-1)-'a');

                res.append((char)(c+prev+97));
            }
            else{
                res.append(s.charAt(i));
            }
        }

        return res.toString();
        
    }
}