class Solution {

    private static int atmost(int[] nums,int k){

        HashMap<Integer,Integer> map=new HashMap<>();
        int cnt=0;
        int left=0;
        for(int right=0;right<nums.length;right++){

            if(map.containsKey(nums[right])){
                map.put(nums[right],map.get(nums[right])+1);
            }
            else{
                map.put(nums[right],1);
            }


            while(map.size()>k){
                 map.put(nums[left],map.get(nums[left])-1);
                
                if(map.get(nums[left])==0){
                    map.remove(nums[left]);
                }
                left++;

            }

            cnt+=(right-left)+1;

        }

          return cnt;

    }
    public int countCompleteSubarrays(int[] nums) {
        //1 six
        //2 4
        //3  4

        HashMap<Integer,Integer> m=new HashMap<>();

        for(int a:nums){
            if(m.containsKey(a)){
                m.put(a,m.get(a)+1);
            }
            else{
                m.put(a,1);
            }
        }
        int k=m.size();

        return atmost(nums,k)-atmost(nums,k-1);
        
    }
}