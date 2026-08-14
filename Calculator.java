
class Calculator1 {
    
    public static int add(int num1, int num2) {
        return num1 + num2;
    }

  
    public static int multiply(int num1, int num2) {
        return num1 * num2;
    }
}


public class Calculator{
    public static void main(String[] args) {
        
       
        int sum = Calculator1.add(5, 10);
        int product = Calculator1.multiply(4, 3);

   
        System.out.println("Sum: " + sum);
        System.out.println("Product: " + product);
    }
}
