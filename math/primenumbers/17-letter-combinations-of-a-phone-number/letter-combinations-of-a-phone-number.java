class Solution {
    static List<String> res;

    private static void solve(int i,String digits,String str,String[] freq){



        if(i==digits.length()){
            res.add(str);
            return;
        }


        String characters=freq[digits.charAt(i)-'0'];

        for(int j=0;j<characters.length();j++){

            char ch=characters.charAt(j);

            solve(i+1,digits,str+ch,freq);
        }


    }
    public List<String> letterCombinations(String digits) {
        res=new ArrayList<>();

        if(digits.isEmpty()){
            return res;
        }
        
        String[] freq={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};

        solve(0,digits,"",freq);

        return res;

        
    }
}