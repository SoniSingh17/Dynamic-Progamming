public class fibonacci_memotization {
    static int memo[];
    public static int fib(int n){
        if(n<=1) return n;
        if(memo[n]!=0) return memo[n];
        memo[n] = fib(n-1) + fib(n-2);
        return memo[n];


    }
    public static void main(String[] args) {
        int n = 6;
        memo = new int[n+1];
        System.out.println("Fibonnaci of 6th number is : " + fib(6));
    }
    
}
