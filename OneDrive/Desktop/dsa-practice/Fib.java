import java.util.Scanner;
public class Fib{
    public static int fib(int n){
        if(n == 0){
            return 0;
        }
        if(n == 1){
            return 1;
        }
        return fib(n-1) + fib(n-2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int result[] = new int[n];

        for(int i=0; i<n; i++){
            result[i] = fib(i);
        }
        for(int i=0; i<n; i++){
            System.out.print(result[i]+" ");
        }
    }
}