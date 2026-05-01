class Parents{
    void height(){
        System.out.println("medium height");
    }
}
class Children extends Parents{
     void height(){
         System.out.println("so height");
     }
}
class Inheritance{

    public static void main(String[] args) {
         Children c=new Children();
         c.height();
    }
}