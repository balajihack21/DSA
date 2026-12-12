class Solution {

    static List<List<Integer>> res;

    private static void solve(int i,int[] arr,int k,int target,List<Integer> curr){

        if(curr.size()==k){
            if(target==0){
                res.add(new ArrayList<>(curr));
                return;
            }
        }

        if(target<0){
            return;
        }

        if(i==arr.length){
            return;
        }

        //pick
        curr.add(arr[i]);
        solve(i+1,arr,k,target-arr[i],curr);

        //not pick
        curr.remove(curr.size()-1);
        solve(i+1,arr,k,target,curr);
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        
        res=new ArrayList<>();

        int[] temp=new int[9];

        for(int i=0;i<9;i++){
            temp[i]=i+1;
        }
        System.out.print(Arrays.toString(temp));

        solve(0,temp,k,n,new ArrayList<>());

        return res;
    }
}