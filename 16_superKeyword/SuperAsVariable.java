
public class SuperAsVariable {
    public static void main(String[] args) {
        child c = new child();
        c.show();
    }
}

class parent{
    int n = 10;
}
class child extends parent{
    int n = 20;
    void show(){
        System.out.println(super.n);
    }
}
