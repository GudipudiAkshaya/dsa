class VowelsConsonents{
       public static void main(String[] args) {
              String s="string";
              int vowels=0,consonents=0;
              for(int i=0;i<s.length();i++){
                  if('a'<=s.charAt(i)&&'z'>=s.charAt(i)){
                       if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u')
                  {
                                 vowels++;
                  }
                        else{
                            consonents++;
                        }}
              }
              System.out.println("vowels:"+vowels+"consonents:"+consonents);
       }
}