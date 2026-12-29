class Solution {

    static List<List<Integer>> res;
    static HashSet<List<Integer>> set;

    private static void solve(int i,int[] nums,List<Integer> curr){

        if(i==nums.length){
            set.add(new ArrayList<>(curr));
            return;
        }


        //pick
        curr.add(nums[i]);
        solve(i+1,nums,curr);

        //backtrack
        curr.remove(curr.size()-1);
        //not pick
        solve(i+1,nums,curr);

    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        res=new ArrayList<>();

        set=new HashSet<>();
        Arrays.sort(nums);

        solve(0,nums,new ArrayList<>());

        for(List<Integer> a:set){
            res.add(a);
        }
        
        return res;
    }
}