class Solution {
    static List<List<Integer>> res;

    private static void swap(int[] arr,int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }

    private static void solve(int i, int[] arr){

        if(i==arr.length){
            
            List<Integer> temp=new ArrayList<>();

            for(int a:arr){
                temp.add(a);
            }

            res.add(temp);
            return;
        }


        for(int j=i;j<arr.length;j++){

            //swap
            swap(arr,i,j);

            //explore
            solve(i+1,arr);

            //swap back backtrack
            swap(arr,i,j);
        }
    }

    public List<List<Integer>> permute(int[] nums) {

        res=new ArrayList<>();

        solve(0,nums);
        return res;
        
    }
}