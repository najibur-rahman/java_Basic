abstract class mobileUser {
    abstract void show();
}
 class Najibur extends mobileUser {
    void show() {
        System.out.println("He uses OnePlus");
    }
}
class Habib extends mobileUser {
    void show() { 
        System.out.println("He uses Samsung");
    }
}
public class abstractExample {
    public static void main(String[] args) {
        mobileUser n = new Najibur(); 
        n.show();
        mobileUser h = new Habib(); 
        h.show();
    }
}
