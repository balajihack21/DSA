class Solution {

    static List<String> res;

    private static void solve(int i,String s, String str){
        if(i==s.length()){
            res.add(str);
            return;
        }


        //check letter and digit
        char ch=s.charAt(i);

        if(Character.isDigit(ch)){
            solve(i+1,s,str+ch);
        }
        else{
            //lowercase
            solve(i+1,s,str+Character.toLowerCase(ch));

            //uppercase
            solve(i+1,s,str+Character.toUpperCase(ch));
           
        }
    }
    public List<String> letterCasePermutation(String s) {
        res=new ArrayList<>();

        solve(0,s,"");

        return res;
    }
}