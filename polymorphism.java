public class polymorphism{
   public static void main(String [] args){
      Arthur c = new Arthur();
      c.shoot();
      c.yell();
   }
}

 class Cowboy
{
    public void yell(){
    System.out.println("Yeehaw!");
}
}
  class Boothill extends Cowboy{
       public void shoot(){
           System.out.println(" Bang Bang Bang!");
       }
   }
   class Arthur extends Boothill{
       
    }
