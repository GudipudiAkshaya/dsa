// import java.util.*;
// class Patterns{
//       public static void main(String[] args){                  //*
//           Scanner sc=new Scanner(System.in);                   //** 
//           int n=sc.nextInt() ;                                 //***
//           for(int i=0;i<n;i++) {                               //****
//                for(int j=0;j<=i;j++) 
//                   System.out.print("*"+" ");
//             System.out.println();
//                }}
               
//           }
    

// import java.util.*;
// class Patterns{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);         //1
//         int n=sc.nextInt();                        //12
//           for(int i=1;i<=n;i++){                   //123
//                for(int j=1;j<=i;j++){              //1234
//                   System.out.print(j+" ");
//                }
//                System.out.println();
//           }   
//     }
// }

// import java.util.*;
// class Patterns{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);         //1
//         int n=sc.nextInt();                        //22
//           for(int i=1;i<=n;i++){                   //333
//                for(int j=1;j<=i;j++){              //4444
//                   System.out.print(i+" ");
//                }
//                System.out.println();
//           }   
//     }
// }

// import java.util.*;
// class Patterns{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);         //1
//         int n=sc.nextInt();                        //12
//           for(int i=1;i<=n;i++){                   //123
//                for(int j=1;j<=i;j++){              //1234
//                   System.out.print(j+" ");
//                }
//                System.out.println();
//           }   
//     }
// }


// import java.util.*;
// class Patterns{
//      public static void main(String[] args) {
//           Scanner sc=new Scanner(System.in);             //****
//           int n=sc.nextInt();                            //*** 
//           for(int i=n;i>0;i--){                          //** 
//             for(int j=i;j>0;j--){                        //*
//                   System.out.print("*"+" ");
//             }
//             System.out.println();
//           }   
//      }
// }


// import java.util.*;
// class Patterns{
//      public static void main(String[] args) {
//           Scanner sc=new Scanner(System.in);             //1234
//           int n=sc.nextInt();                            //123
//          for(int i=n;i>0;i--){                           //12
//           for(int j=1;j<=i;j++){                         //1
//                System.out.print(j+" ");
//           }
//           System.out.println();
//          }
//      }
// }


// import java.util.*;
// class Patterns{
//      public static void main(String[] args) {
//          Scanner sc=new Scanner(System.in);
//          int n=sc.nextInt();                             //  *
//          for(int i=0;i<n;i++){                           // ***
//             for(int j=n-1-i;j>0;j--){                    //***** 
//                System.out.print(" ");        
//             }
//             for(int k=0;k<2*i+1;k++){
//                System.out.print("*"+" ");
//             }
//              System.out.println();
//          }
//      }
// }



// import java.util.*;
// class Patterns{
//       public static void main(String[] args){
//             Scanner sc=new Scanner(System.in);
//             int n=sc.nextInt();
//             for(int i=n;i>=0;i--){                        
//                 for(int j=0;j<=n-i;j++){
//                     System.out.print(" ");            // *******
//                 }                                     //  *****
//                 for(int k=0;k<2*i+1;k++){             //   ***
//                   System.out.print("*");              //    *
//                 }
//                 System.out.println();
//             }
//       }
// }

// import java.util.*;

// class Patterns {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();

//         for (int i = 0; i < 2 * n; i++) {

//             if (i < n) {                                       //*
//                 // Increasing stars                            //** 
//                 for (int j = 0; j <= i; j++) {                 //*** 
//                     System.out.print("*");                     //****
//                 }                                              //***
//             } else {                                           //** 
//                 // Decreasing stars                            //*
//                 for (int j = 0; j < 2 * n - i - 1; j++) {
//                     System.out.print("*");
//                 }
//             }

//             System.out.println(); // VERY IMPORTANT
//         }
//     }
//}

// import java.util.*;
// class Patterns{
//      public static void main(String[] args) {
//            Scanner sc=new Scanner(System.in);
//            int n=sc.nextInt();
//            int start=1;
//            for(int i=0;i<n;i++){                            //1
//                if(i%2==0){                                  //01
//                     start=1;                                //101
//                  for(int j=0;j<=i;j++){                     //0101
//                     System.out.print(start);
//                     start=1-start;
//                  }
//                }
//                else{
//                    start=0;
//                     for(int j=0;j<=i;j++){
//                     System.out.print(start);
//                     start=1-start;
//                }
//            }   
//            System.out.println();
//      }
// }}


// import java.util.*;
// class Patterns{
//       public static void main(String[] args) {
//           Scanner sc=new Scanner(System.in);
//           int n=sc.nextInt();
//           int space=2*(n-1);
//          for(int i=1;i<=n;i++) {
//             for(int j=1;j<=i;j++){
//                System.out.print(j);
//             }
//             for(int k=0;k<space;k++){
//                System.out.print(" ");
//             }
//             for(int j=i;j>=1;j--){
//                System.out.print(j);
//             }
//             System.out.println();
//             space=space-2;
//          }          
//       }
//       }

// import java.util.*;
// class Patterns{
//      public static void main(String[] args){
//           Scanner sc=new Scanner(System.in);
//           int n=sc.nextInt();
//           int num=1;
//           for(int i=0;i<n;i++){
//                for(int j=0;j<=i;j++){
//                   System.out.print(num);
//                   num=num+1;
//                }
//                System.out.println();
//           }

//      }
// }
import java.util.*;
class Patterns{
     public static void main(String[] args) {
                  Scanner sc=new Scanner(System.in);
                   int n=sc.nextInt();  
                   for(char i='A';i<'A'+5;i++){
                       for(char j='A';j<=i;j++){
                            System.out.print(j);
                       }
                       System.out.println();
                   }
     }
}