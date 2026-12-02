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
    public int subarraysWithKDistinct(int[] nums, int k) {
        
        return atmost(nums,k)-atmost(nums,k-1);

    }
}