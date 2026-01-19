//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // array is the collection of similar type of data
        // int [] marks = {34,6,7,434,75} declaration + initialization
        int []marks = new int [10]; // Declaration + memory allocation
        marks[4]=45;
        marks[8]=67;
        marks[9]=89;
        System.out.println(marks[9]);
        System.out.println(marks[4]);


        System.out.println("\n");
        int [] mark = {34,64,56,79,89,90,78,67,46,91};
        System.out.println("Total length of Mark: "+mark.length);
        for(int i=0; i<mark.length;i++){  // array traversal
            System.out.print(" "+mark[i]);
        }
       // String [] student = {"Najibur","Amir","Maruf","Rakib"};
       // System.out.println("the sutudent length: "+student.length);


    }
}