class Parent {
    Parent() {
        System.out.println("Parent Constructor");
    }
}

class Child extends Parent {
    Child() {
        super();     // first call
        super();     // ❌ second call — NOT allowed
    }
}

public class chaining {
    public static void main(String[] args) {
        Child c = new Child();
    }
}
