public class grid_rec {
    public static int grid(int m , int n){
        if(m==1 && n==1) return 1;
        if(m==0 || n==0) return 0;
        return grid(m-1,n) + grid(m,n-1);
    }
    public static void main(String[] args) {
        System.out.println("total number of ways of traversal of grid in 3*3 is : "+grid(3,3));
        
    }
    
}
