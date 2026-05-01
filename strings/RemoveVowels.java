class RemoveVowels{
    public static void main(String[] args) {
           String s="string";
           String result="";
           for(int i=0;i<s.length();i++){
               if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u'){
                   continue;
               }
               else{
                result+=s.charAt(i);
               }
           }
           System.out.println(result);
    }
}