class Solution {

    static List<List<Integer>> result;


    private static void solve(int i, int[] arr,int k,List<Integer> curr){

        if(curr.size()==k){
            result.add(new ArrayList<>(curr));
            return;
        }
        if(i==arr.length){
            return;
        }


        //pick
        curr.add(arr[i]);
        solve(i+1,arr,k,curr);



        //not pick
        curr.remove(curr.size()-1);
        solve(i+1,arr,k,curr);
    }

    public List<List<Integer>> combine(int n, int k) {


        int[] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=i+1;
        }

       
        result=new ArrayList<>();   

        solve(0,arr,k,new ArrayList<>());
        return result;
        
    }
}