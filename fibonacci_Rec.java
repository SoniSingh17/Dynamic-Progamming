public class fibonacci_Rec {
    public static int fib(int num){
        if(num<=2){
            return 1;
        }
        return fib(num-1) + fib(num-2);
    }
    public static void main(String[] args) {
        int num = fib(6);
        System.out.println("6 th fibonacci number is : "+fib(6));
        
    }

    
}
