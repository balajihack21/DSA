class Solution {
    static List<List<Integer>> res;

    private static void solve(int[] arr,boolean[] used,List<Integer> curr){

        if(curr.size()==arr.length){
            res.add(new ArrayList<>(curr));
            return;
        }


        for(int i=0;i<arr.length;i++){

            if(used[i]==false){

                //pick
                curr.add(arr[i]);
                used[i]=true;

                solve(arr,used,curr);

                curr.remove(curr.size()-1);
                used[i]=false;
            }
        }



    }

    public List<List<Integer>> permute(int[] nums) {
        boolean[] used=new boolean[nums.length];

        for(int i=0;i<nums.length;i++){
            used[i]=false;
        }

        res=new ArrayList<>();
        solve(nums,used,new ArrayList<>());

        return res;
        
    }
}