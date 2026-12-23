class Solution {
    static List<List<Integer>> res;

   private static void solve(int[] arr,List<Integer> temp){

    if(temp.size()==arr.length){
        res.add(new ArrayList<>(temp));
        return;
    }


    for(int num:arr){

        if(temp.contains(num)){
            continue;
        }

        temp.add(num);


        solve(arr,temp);

        temp.remove(temp.size()-1);
    }
   }
    public List<List<Integer>> permute(int[] nums) {

        res=new ArrayList<>();

        solve(nums,new ArrayList<>());
        return res;
        
    }
}