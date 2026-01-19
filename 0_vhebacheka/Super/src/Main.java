//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        check obj = new check();
        obj.display();
    }
}
class variable{
    int num = 59;
}

class check extends variable{
    int num = 60;
    void display(){
        System.out.println(num);
        System.out.println(super.num);
    }
}