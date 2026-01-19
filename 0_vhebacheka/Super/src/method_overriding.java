
class person{
    String name;
    int age;
    void display(){
        System.out.println(name);
        System.out.println(age);
    }
}

class techer extends person{
    // here is overriding
    String qualification;

    void display(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(qualification);
    }
}

public class method_overriding {
    public static void main(String[]args){
        techer t = new techer();
        t.name = "jala";
        t.age = 25;
        t.qualification = "BSC in Houns";
        t.display();
    }
}
