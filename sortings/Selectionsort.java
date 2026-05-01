// class Selectionsort{
//     static int[] selection(int[] arr,int n){
//         for(int i=0;i<n;i++){
//             for(int j=i+1;j<n;j++){
//                  if(arr[i]>arr[j]){
//                     int temp=arr[j];
//                     arr[j]=arr[i];
//                     arr[i]=temp;
//                  }
//             }
//         }
//         return arr;
//     }
//     public static void main(String[] args) {
//        int[] arr={6,3,8,2,9,1,7};
//         int n=arr.length;
//         selection(arr,n);
//         for(int i=0;i<n;i++){
//             System.out.println(arr[i]);
//         }   
//     }
// }



// class Selectionsort{
//     static void selection(int []arr,int n){
//           for(int i=0;i<n;i++){
//                 int min=arr[i];
//                 for(int j=i+1;j<n;j++){
//                     if(arr[j]<min){
//                        int temp=arr[j];
//                        arr[j]=min;
//                        min=temp;
//                     }
//                     arr[i]=min;
//                 }
                
//           }
//     }
//     public static void main(String[] args) {
//          int[] arr={6,3,8,2,9,1,7};
//         int n=arr.length;
//         selection(arr,n);
//         for(int i=0;i<n;i++){
//             System.out.println(arr[i]);
//         }       
//     }
// }




class Selectionsort{
      static void selection(int []arr,int n){
        for (int i = 0; i < n - 1; i++) {
    int minIndex = i;
    for (int j = i + 1; j < n; j++) {
        if (arr[j] < arr[minIndex]) {
            minIndex = j;
        }
    }
    
    int temp = arr[minIndex];
    arr[minIndex] = arr[i];
    arr[i] = temp;
}

      }
 public static void main(String[] args) {
         int[] arr={6,3,8,2,9,1,7};
        int n=arr.length;
        selection(arr,n);
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }       
    }
}