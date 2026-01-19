class person{
    String name;
    int Id;
    void setName(String name){
        this.name = name;
    }
    void setId(int Id){
        this.Id = Id;
    }
    String getName(){
        return name;
    }
    int getId(){
        return Id;
    }
}

public class encapsulation {
    public static void main(String[] args) {
        person p = new person();
        p.name = "Najibur Rahman";
        p.Id = 135;
        System.out.println("Naame : " + p.name + "\n Id : "+ p.Id);
    }
}
