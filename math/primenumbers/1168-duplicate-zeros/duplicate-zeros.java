class Solution {
    public void duplicateZeros(int[] arr) {

        int[] temp=new int[arr.length];

        for(int i=0;i<arr.length;i++){
            temp[i]=arr[i];
        }


        int i=0;
        int j=0;

        while(i<arr.length && j<temp.length){

            if(temp[j]==0){
                arr[i++]=0;
                if(i<arr.length){
                arr[i++]=0;
                }
                j++;
            }
            else{
                arr[i++]=temp[j++];
            }
        }
        
    }
}