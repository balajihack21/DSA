class Solution {

    static List<String> res;

    private static void solve(int i,String s, StringBuilder str){
        if(i==s.length()){
            res.add(str.toString());
            return;
        }


        //check letter and digit
        char ch=s.charAt(i);

        if(Character.isDigit(ch)){
            str.append(ch);
            solve(i+1,s,str);
            str.deleteCharAt(str.length()-1);
        }
        else{
            //lowercase
            str.append(Character.toLowerCase(ch));
            solve(i+1,s,str);
            str.deleteCharAt(str.length()-1);

            //uppercase

            str.append(Character.toUpperCase(ch));
            solve(i+1,s,str);
            str.deleteCharAt(str.length()-1);
        }
    }
    public List<String> letterCasePermutation(String s) {
        res=new ArrayList<>();

        solve(0,s,new StringBuilder());

        return res;
    }
}