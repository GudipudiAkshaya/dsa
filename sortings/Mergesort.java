class Mergesort{
    
        static  void mergesort(int[] arr,int start,int mid,int end){
        int n1=mid-start+1,n2=end-mid;
          int [] l=new int[n1];
          int [] r=new int[n2];
          
          for(int i=0;i<l.length;i++){
            l[i]=arr[start+i];
          }
          for(int i=0;i<r.length;i++){
            r[i]=arr[mid+i+1];
          }
          int i=0,j=0,k=start;
          while(i<n1&&j<n2){
            if(l[i]>r[j]){
                arr[k]=r[j];
               j++;
               k++;
            }
            else{
                arr[k]=l[i];
                i++;
                k++;
            }
          }
          while(j<n2){
               arr[k]=r[j];
               j++;
               k++;
          }
          while(i<n1){
            arr[k]=l[i];
            i++;
            k++;
          }
     }
 
    static void merge(int[] arr,int start,int end){
        
        if(start<end){
          int mid=(start+end)/2;
          merge(arr,start,mid);
          merge(arr,mid+1,end);
          mergesort(arr,start,mid,end);
        }
        
    }
    
    public static void main(String[] args) {
            int[] arr={6,3,8,2,9,1,7};
            int n=arr.length;
            merge(arr,0,n-1);
            for(int i=0;i<n;i++){
               System.out.println(arr[i]);
        }   
    }
}