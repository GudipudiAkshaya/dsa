class Bank{
    private int  money;
    public void setMoney(int x){
        money=x;
    }
    public int getMoney(){
        return money;
    }

}
class Encapsulation{
    public static void main(String[] args){
       Bank b=new Bank();
       b.setMoney(90);
       int x=b.getMoney();
       System.out.println(x);
    }
}