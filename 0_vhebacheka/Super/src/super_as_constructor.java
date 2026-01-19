
class Animal{
    Animal(){
        System.out.println("animal is created");
    }
}

class Dog extends Animal{
    Dog(){
        super();
        System.out.println("Dog is created");
    }
}
public class super_as_constructor {
    public static void main(String[]args){
        Dog d=new Dog();
    }
}
