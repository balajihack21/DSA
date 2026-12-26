class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res=new ArrayList<>();

        int[] freq=new int[101];


        for(int a:bulbs){
            if(freq[a]==1){
                freq[a]=0;
            }else{
                freq[a]=1;
            }

        }

        for(int i=0;i<freq.length;i++){
            if(freq[i]==1){
                res.add(i);
            }
        }

        return res;
        
    }
}