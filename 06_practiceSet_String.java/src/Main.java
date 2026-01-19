//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // problem number 1
        String name = "Najibur Rahman";
        System.out.println(name.toLowerCase());

        //problem number 2
        System.out.println(name.replace(" ","_"));

        // problem number 3
        String latter = "Dear <|name|> Thanks a lot";
        System.out.println(latter.replace("<|name|>","Rakib"));


        // problem number 4
        String myString = "This string contains  double and triple space ";
        System.out.println(myString.indexOf("  "));
        System.out.println(myString.indexOf("   "));


        // problem number 5
        String names = "Dear harry, This java course in nice.Thanks";
        System.out.println(names);
    }

}