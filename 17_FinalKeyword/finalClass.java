final class parent{
    void show(){
        System.out.println("You can not extends parent class");
    }
}
public class finalClass {
    public static void main(String[] args) {
        parent p = new parent();
        p.show();
    }
}
