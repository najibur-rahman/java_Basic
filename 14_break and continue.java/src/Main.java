//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        for(int i=0; i<50; i++){
            System.out.println(i);
            System.out.println("Java is great");
            if(i==5){
                System.out.println("Ending the loop.");
                break;
            }
        }
        System.out.println("Here are the continue rsult.");
        for(int i=0; i<5; i++){
            if(i==3) {
                System.out.println("End the code.");
                continue;
            }
            System.out.println(i);
            System.out.println("java is great.");
        }

    }
}