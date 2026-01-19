
class A{
    void display(){
        System.out.println("Inside A calss");
    }
}
class B extends A{
    void display(){
        System.out.println("Inside B class");
        super.display();
    }
}

public class super_as_method {
    public static void main(String [] args){
        B obj = new B();
        obj.display();
    }
}

