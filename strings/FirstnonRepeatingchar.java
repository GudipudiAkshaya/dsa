

// class FirstnonRepeatingchar{
//     public static void main(String[] args) {
//         String s="akshaya";
//         for(int i=0;i<s.length();i++){
//           boolean unique = true;

//             for( int j=0;j<s.length();j++){
//                   if(i!=j&&s.charAt(i)==s.charAt(j)){
//                     unique=false;
//                     break;
//                   }
//             }
//             if(unique){
//                    System.out.println(s.charAt(i));
//             }

//         }
//     }
// }

import java.util.*;
class FirstnonRepeatingchar{
    public static void main(String[] args) {
         String s="akshaya";
         Map<Character,Integer> freq=new LinkedHashMap();
         for(int i=0;i<s.length();i++){
             char ch=s.charAt(i);
             freq.put(ch,freq.getOrDefault(ch,0)+1);
         }
         for(Map.Entry<Character,Integer> e:freq.entrySet()){
               if(e.getValue()==1){
                   System.out.println(e.getKey());
               }
         }

    }
}