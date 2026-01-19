
// 2i = Even numbers = 0 2 4 6 8
// 2i+1 = Odd number = 1 3 5 7 9
public class Main {
    public static void main(String[] args) {
        System.out.println("Here are the all of natural numebr : ");
       for(int i=0; i<=10; i++){
           System.out.print(" " + i);
       }
        System.out.println("\n Here are all of the ODD number : ");
        System.out.print("\n");
        int n = 5;
        for(int i=0; i<n; i++){
            System.out.println( 2*i+1);
        }
        System.out.println("Here are the all Even Number : ");
        for(int i=0; i<=n; i++){
            System.out.println(2*i);
        }
    }
}

