class Solution {
    static List<String> res;

     private static  boolean isValid(String s) {

        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            if (!st.isEmpty()) {

                Character t = st.peek();

                if (s.charAt(i) == ')' && t == '(') {
                    st.pop();
                } else if (s.charAt(i) == ']' && t == '[') {
                    st.pop();
                } else if (s.charAt(i) == '}' && t == '{') {
                    st.pop();
                } else {
                    st.push(s.charAt(i));
                }

            } else {
                st.push(s.charAt(i));
            }
        }
        return st.isEmpty();

    }

private static void solve(int n, String curr){

    if(n*2==curr.length()){
        res.add(curr);
        return;
    }


    //take '('

    solve(n,curr+'(');
    

    //take ')'
    solve(n,curr+')');
}

    public List<String> generateParenthesis(int n) {

        res=new ArrayList<>();

        solve(n,"");

        List<String> result=new ArrayList<>();

        for(String s:res){
            if(isValid(s)){
                result.add(s);
            }
        }
        

        return result;
    }
}