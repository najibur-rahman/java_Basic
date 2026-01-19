//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        son s= new son();
        System.out.println(s.totalwelth);
        System.out.println(s.s);
    }
}

class Father{
    int totalwelth=100000;
    String s ="abdc";
}
class son extends Father{

}