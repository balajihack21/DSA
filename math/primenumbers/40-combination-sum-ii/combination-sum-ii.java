class Solution {
    static List<List<Integer>> res;

    private static void solve(int i,int[] arr,int target,List<Integer> curr){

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

        for(int j=i;j<arr.length;j++){

            if(j>i && arr[j]==arr[j-1]){
                continue;
            }

            curr.add(arr[j]);

            solve(j+1,arr,target-arr[j],curr);

            curr.remove(curr.size()-1);
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        res=new ArrayList<>();
        Arrays.sort(candidates);

        solve(0,candidates,target,new ArrayList<>());

        return res;
        
    }
}