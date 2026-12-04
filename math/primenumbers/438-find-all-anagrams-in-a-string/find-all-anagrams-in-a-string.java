class Solution {

    
    public List<Integer> findAnagrams(String s1, String s2) {
        List<Integer> res=new ArrayList<>();

     if(s2.length()>s1.length()){
            return res;
        }

        int[] s1freq=new int[26];
        int[] s2freq=new int[26];

        for(int i=0;i<s2.length();i++){
            s2freq[s2.charAt(i)-'a']++;
        }

        int left=0;



        for(int right=0;right<s1.length();right++){

            s1freq[s1.charAt(right)-'a']++;

            if(right-left+1==s2.length()){

                if(Arrays.equals(s1freq,s2freq)){
                    res.add(left);
                }

                s1freq[s1.charAt(left)-'a']--;
                left++;


            }
        }
        
        return res;   
    }
}