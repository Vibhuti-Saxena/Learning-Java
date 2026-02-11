abstract class sample {
    int a = 10;

    void func() {
        System.out.println(a);
    }
    abstract void function();   
}
class child extends sample{
    child(){
        super();
    }
    void function(){
        System.out.println("Implementation of abstract function is done in child class");
    }
    
}

public class abstraction {
    public static void main(String[] args) {
        child s= new child();
        s.function();
        s.func();
    }
}
