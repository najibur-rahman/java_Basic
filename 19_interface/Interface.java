 interface bootable{
    public void boot();
}
interface shutdownable{
    public void shutdown();
}

class windows implements bootable,shutdownable{
    public void boot(){
        System.out.println("Windows booting....");
    }
    public void shutdown(){
        System.out.println("Windows shutdown.");
    }
}

public class Interface{
    public static void main(String[] args) {
        windows w = new windows();
        w.boot();
        w.shutdown();
    }
}