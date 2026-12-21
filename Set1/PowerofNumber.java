import java.util.Scanner;
public class PowerofNumber{
    public static int powerExponential(int x, int n){
        if(n<=0){
            return 1;
        }
        return x* powerExponential(x,(n-1));
    }
    public  static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int n=sc.nextInt();
        System.out.println(powerExponential(x,n));
        sc.close();
    }
}