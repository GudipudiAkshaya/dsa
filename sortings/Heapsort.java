class Heapsort{
    static void heapify(int[] arr,int i,int n){
        int largest=i;
        int left=2*i+1;
        int right=2*i+2;
        if(arr[largest]<arr[left]&&left<n){
            largest=left;
        }
        if(arr[largest]<arr[right]&&right<n){
            largest=right;
        }
        if(i!=largest){
            int temp=arr[i];
            arr[i]=arr[largest];
            arr[largest]=temp;
            heapify(arr, largest, n);
        }
        
    }
       static void heapsort(int[] arr,int n){
             for(int i=n/2-1;i>=n;i--){
                 heapify(arr,i,n);
             }
             for(int i=n-1;i>0;i++){
                int temp=arr[0];
                arr[0]=arr[i];
                arr[i]=temp;
                heapify(arr, i, n);
             }
       }
       public static void main(String[] args){
            int [] arr={8,2,7,5,1,0,4,3,9};
            int n=arr.length;
            heapsort(arr,n);
       }
}