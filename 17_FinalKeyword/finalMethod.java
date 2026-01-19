class parent{
    final void show(){
        System.out.println("you can not overrride method");
    }
}
class chlid extends parent{
    //void show(){
       // System.out.println("compile time error");
    //}
}

public class finalMethod {
    public static void main(String[] args) {
        parent p = new parent();
        p.show();
    }
}
