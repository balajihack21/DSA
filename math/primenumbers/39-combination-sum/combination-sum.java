class Solution {
    static List<List<Integer>> res;

    private static void solve(int i, int[] arr,int target,List<Integer> curr){

        if(target==0){
            res.add(new ArrayList<>(curr));
            return;
        }
        if(target<0){
            return;
        }

        if(i==arr.length){
            return;
        }


        //pick

        curr.add(arr[i]);

        solve(i,arr,target-arr[i],curr);

        //not pick

        curr.remove(curr.size()-1);
        solve(i+1,arr,target,curr);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        

        res=new ArrayList<>();

        solve(0,candidates,target,new ArrayList<>());

        return res;
    }
}