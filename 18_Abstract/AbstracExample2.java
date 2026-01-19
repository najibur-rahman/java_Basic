abstract class Animal{
    abstract void show();
}

class elepent extends Animal{
    void show(){
        System.out.println("Elepent created");
    }
}
class cow extends Animal{
    void show(){
        System.out.println("Cow are created");
    }
}
public class AbstracExample2 {
    public static void main(String[] args) {
        Animal a = new elepent();
        a.show();
        Animal c = new cow();
        c.show();
    }
}
