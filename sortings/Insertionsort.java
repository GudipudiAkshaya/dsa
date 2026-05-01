class Insertionsort{
    static int[] insert(int[] arr,int n){
        for(int i=1;i<n;i++){
           int  temp=arr[i];
            int j=i-1;
            while(j>=0&&arr[j]>temp){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=temp;
        }
        return arr;
    }
    public static void main(String[] args){
            int[] arr={6,3,8,2,9,1,7};
            int n=arr.length;
            insert(arr,n);
            for(int i=0;i<n;i++){
               System.out.println(arr[i]);
        }
    }
}