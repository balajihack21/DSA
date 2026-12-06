class Solution {
    static HashSet<List<Integer>> set;

    private static void solve(int i,int[] arr,List<Integer> curr){

        if(i==arr.length){
            set.add(new ArrayList<>(curr));
            return;
        }


        //pick
        curr.add(arr[i]);
        solve(i+1,arr,curr);

        //not pick

        curr.remove(curr.size()-1);
        solve(i+1,arr,curr);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        set=new HashSet<>();
        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(nums);

        solve(0,nums,new ArrayList<>());

        for(List<Integer> a:set){
            res.add(a);
        }

        return res;

        
    }
}