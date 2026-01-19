class FinalVariableDemo {
    final int MAX_VALUE = 100; // Final variable (constant)

    void show() {
        // MAX_VALUE = 200; // This would cause a compilation error
        System.out.println(MAX_VALUE);
    }
}

public class FinalVariable {
    public static void main(String[] args) {
        FinalVariableDemo f= new FinalVariableDemo();
        f.show();
    }
}
