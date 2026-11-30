class Solution {
    public int maxVowels(String s, int k) {
        int cnt=0;
        int max=0;

        int left=0;

        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);

            if(ch=='a' || ch=='e' || ch=='i'|| ch=='o'|| ch=='u'){
                cnt++;
            }

            if(right-left+1==k){

                max=Math.max(max,cnt);
                 char leftChar = s.charAt(left);

    if (leftChar == 'a' || leftChar == 'e' ||
        leftChar == 'i' || leftChar == 'o' ||
        leftChar == 'u') {
        cnt--;
    }
                left++;
               

            }
        }

        return max;
        
    }
}