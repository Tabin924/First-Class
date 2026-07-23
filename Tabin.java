public class Tabin {
    public static void main(String[] args) {
        int a = 50; 
        int b = 10;
        addition(a, b);
        substraction(a, b);
        multiplication(a, b);
        division(a, b);
    }
    
    public static void addition(int x, int y){
        int p = x + y;
        System.out.println(p);
    }
    
    public static void substraction(int x, int y){
        int p = x - y;
        System.out.println(p);
    }
    
    public static void multiplication(int x, int y){
        int p = x * y;
        System.out.println(p);
    }
    
    public static void division(int x, int y){
        int p = x / y;
        System.out.println(p);
    }
}
