public class superAsMethod {
    public static void main(String[] args) {
        child c = new child();
        c.show();
    }
}

class parent{
    void show(){
        System.out.println("parent class crated");
    }
}

class child extends parent{
    void show(){
        super.show();
        System.out.println("child is created");
    }
}
