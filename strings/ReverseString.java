
import java.util.Scanner;

class ReverseString{
     public static void reverse(String n){
        String rev="";
          for(int i=n.length()-1;i>=0;i--){
            rev=rev+n.charAt(i);
          }
          System.out.println(rev);
     } 
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter String:");
        String n=sc.nextLine();   
        reverse(n);
    
    }
}