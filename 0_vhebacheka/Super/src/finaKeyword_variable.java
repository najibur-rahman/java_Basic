
class Bike{
    final int speedlimit = 90;
    void run(){
        speedlimit = 400;
    }
}

public class finaKeyword_variable {
    public static void main(String[]args){
        Bike obj = new Bike();
        obj.run();
    }
}
