
import java.util.HashSet;

class CheckTwoStringsAnagram{
      public static void main(String[] args){
           String s1="listen";
           String s2="silent";
           HashSet<Character> s=new HashSet<>();
           if(s1.length()!=s2.length()){
                 System.err.println("Not an anagram");
           }
           for(int i=0;i<s1.length();i++){
                 s.add(s1.charAt(i));
           }
           for(int i=0;i<s2.length();i++){
                  if(!s.contains(s2.charAt(i))){
                      System.err.println("Not an anagram");
                      break;
                  }
           }
           System.out.println("It is an anagram");
      }
}