abstract class Student{
   abstract void character();
}
class Main extends Student{
     void character(){
        System.out.println("good");
     } 
}
class Abstraction{
    public static void main(String[] args) {
          Main m=new Main();
          m.character(); 
    }
}=