
class Bike{
    final void run(){
        System.out.println("Bike is Running");
    }
}
class Honda extends Bike{
    void run(){
        System.out.println("Running safely with 100km");
    }
}
public class final_method {
    public static void main(String[]args){
        Honda h = new Honda();
        h.run();
    }
}
