
import java.util.Scanner;

class PalindromeCheck{

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String n=sc.nextLine();
        int l=0;
        int r=n.length()-1;
        while(l<r){
            if(n.charAt(l)==n.charAt(r)){
                  l++;
                  r--;
            }
            else{
                System.out.println("not a palindrome");
                break;
            }
        }
        if(l==r){
            System.out.println("a palindrome");
        }
    }
}