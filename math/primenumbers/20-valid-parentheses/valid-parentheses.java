class Solution {
    public boolean isValid(String s) {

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
}