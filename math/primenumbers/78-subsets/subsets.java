class Solution {

    static List<List<Integer>> res=new ArrayList<>();

    private static void ss(int i,int[] arr,List<Integer> curr){
        if(i==arr.length){
            res.add(new ArrayList<>(curr));
            return ;
        }

        //Pick
        curr.add(arr[i]);
        ss(i+1,arr,curr);

        curr.remove(curr.size()-1);

        //NOt pick
        ss(i+1,arr,curr);


    }
    public List<List<Integer>> subsets(int[] nums) {

        res=new ArrayList<>();

        ss(0,nums,new ArrayList<>());


        return res;
        
    }
}