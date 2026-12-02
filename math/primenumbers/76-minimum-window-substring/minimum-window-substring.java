class Solution {

    private static boolean isValid(int[] wfreq, int[] tfreq){
        for(int i=0;i<128;i++){
            if(wfreq[i]<tfreq[i]){
                return false;
            }
        }
        return true;
    }
    public String minWindow(String s, String t) {

        if(t.length()>s.length()){
            return "";
        }
        int[] tfreq=new int[128];
        int[] wfreq=new int[128];
        int min=Integer.MAX_VALUE;
        int start=-1;
        List<Integer> res=new ArrayList<>();

        for(int i=0;i<t.length();i++){
            tfreq[t.charAt(i)]++;
        }

        int left=0;

        for(int right=0;right<s.length();right++){

            char ch=s.charAt(right);
            wfreq[ch]++;

            while(isValid(wfreq,tfreq)){
                char leftch=s.charAt(left);
                
                if(right-left+1<min){
                    min=right-left+1;
                    start=left;
                }
                wfreq[leftch]--;
                left++;
            }
        }

        

        return start==-1?"":s.substring(start,start+min);
        
    }
}