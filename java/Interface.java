interface Mother{
      void cares();  
}
interface Father{
      void protects();
}
class Child implements Mother,Father{
     public  void cares(){
       System.out.println("cares");
      }
     public  void protects(){
        System.out.println("protects");

      }
}
class Interface {
     public static void main(String[] args) {
         Child h=new Child();
         h.cares();
         h.protects();
     }
}
