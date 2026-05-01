class Bubblesort{
    static int[] bubble(int[] arr,int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i-1;j++){
                 if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                 }
            }
        }
        return arr;
    }
    public static void main(String[] args){
        int[] arr={6,3,8,2,9,1,7};
        int n=arr.length;
        bubble(arr,n);
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }
    }
}