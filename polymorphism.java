class Calculator
{
    // -------- Compile-Time Polymorphism (Method Overloading) --------
    int add(int a, int b)
    {
        return a + b;
    }

    int add(int a, int b, int c)
    {
        return a + b + c;
    }
}

class AdvancedCalculator extends Calculator
{
    // -------- Run-Time Polymorphism (Method Overriding) --------
    @Override
    int add(int a, int b)
    {
        return a + b + 10;
    }
}

public class polymorphism
{
    public static void main(String args[])
    {
        // Compile-time polymorphism
        Calculator c1 = new Calculator();
        System.out.println(c1.add(5, 10));
        System.out.println(c1.add(5, 10, 15));

        // Run-time polymorphism
        Calculator c2 = new AdvancedCalculator();
        System.out.println(c2.add(5, 10));
    }
}

