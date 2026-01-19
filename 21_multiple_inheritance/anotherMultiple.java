class wish{
    void message(){
        System.out.println("Hi");
    }
}
class birthday{
    void message(){
        System.out.println("Hello");
    }
}
class date extends wish,birthday{
    public static void main(String [] args){
    date d = new date();
    d.message();
    }
}
