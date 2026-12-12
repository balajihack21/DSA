class Solution {
    static List<List<String>> res;
    private static boolean ispalindrome(String s,int i,int j){
        
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

private static void solve(int i,String s,List<String> curr){

    if(i==s.length()){
        res.add(new ArrayList<>(curr));
        return;
    }


    for(int j=i;j<s.length();j++){

        if(ispalindrome(s,i,j)){
            curr.add(s.substring(i,j+1));

        solve(j+1,s,curr);

        curr.remove(curr.size()-1);
        }

    }
}

    public List<List<String>> partition(String s) {
        res=new ArrayList<>();

        solve(0,s,new ArrayList<>());

        return res;


        
    }
}