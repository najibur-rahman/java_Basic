class parent{
     parent(){
        System.out.println("This is parent");
    }
}

class child extends parent{
     child(){
        super();
        System.out.println("This is child class");
    }
}
public class superAsConstructor {
    public static void main(String[] args) {
        child c = new child();
    }
}
