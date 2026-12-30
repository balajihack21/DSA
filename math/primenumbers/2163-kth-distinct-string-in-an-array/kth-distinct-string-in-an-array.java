class Solution {
    public String kthDistinct(String[] arr, int k) {

        HashMap<String,Integer> map=new HashMap<>();
        int cnt=0;


        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                arr[map.get(arr[i])]="";
                map.put(arr[i],i);
                arr[i]="";
            }
            else{
                map.put(arr[i],i);
            }
        }

        System.out.print(Arrays.toString(arr));

        for(int i=0;i<arr.length;i++){
            if(arr[i]!=""){
                cnt++;
                if(cnt==k){
                return arr[i];
            }
            }
            
        }


        return "";
        
    }
}