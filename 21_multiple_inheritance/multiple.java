class person{
    void message(){
        System.out.println("I am person");
    }
}
class secondPerson{
    void message(){
        System.out.println("I ma the second person");
    }
}
class man extends person,secondPerson{
    public static void main(String[]args){
        person d = new person();
        d.message();
    }
}


