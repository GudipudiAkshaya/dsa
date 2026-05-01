class Quicksort{
    static int partision(int [] arr,int start,int end){
       int pivot=arr[start];
       int s=start,e=end;
           while(s<e){
                while(arr[s]<=pivot){
                    s++;
                }
                while(arr[e]>pivot){
                    e--;
                }
                if(s<e){
                    int temp=arr[s];
                    arr[s]=arr[e];
                    arr[e]=temp;
                }
            }
            int temp=arr[start];
            arr[start]=arr[e];
            arr[e]=temp;
            return e;
    }
    static void quick(int []arr,int start,int end){
        if(start<end){
          int p=partision(arr,start,end);
        quick(arr,start,p-1);
        quick(arr,p+1,end);
        }
       
    }
    public static void main(String[] args) {
           int[] arr={8,2,7,5,1,0,4,3,9};
           int n=arr.length;
           quick(arr,0,n-1);  
           for(int i=0;i<n;i++){
            System.err.println(arr[i]);
           } 
    }
}