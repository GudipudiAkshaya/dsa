
import java.util.*;

class FrequencyOfChar{
    public static void main(String[] args) {
        String s="coconut";
        Map<Character,Integer> freq=new LinkedHashMap<>();
        for(int i=0;i<s.length();i++){
            freq.put(s.charAt(i),freq.getOrDefault(s.charAt(i),0)+1);
        }
        for(Map.Entry<Character,Integer> e:freq.entrySet()){
                 System.out.println(e.getKey()+":"+e.getValue());
        }
    }
}