class Solution {
    static List<String> res;

    private static boolean isValid(String str){
        String[] parts=str.split("\\.");

        if(parts.length!=4){
            return false;
        }

        for(String part:parts){

            if(part.isEmpty() || part.length() > 3){
                return false;
            }

            if(part.charAt(0)=='0' && part.length()>1){
                return false;
            }

            Integer ind=Integer.parseInt(part);

            if(ind>255){
                return false;
            }
        }

        return true;
    }

    private static void solve(int i,String s,int dots,String temp){

        if(i==s.length()){
            if(dots==3 && isValid(temp)){
                res.add(temp);
            }
            return;
        }


        //pick

        if(dots<3 && i<s.length()-1) {
            solve(i+1,s,dots+1,temp+s.charAt(i)+'.');
        }

        //not pick

        solve(i+1,s,dots,temp+s.charAt(i));
    }

    public List<String> restoreIpAddresses(String s) {
        res=new ArrayList<>();
        solve(0,s,0,"");

        return res;
        
    }
}