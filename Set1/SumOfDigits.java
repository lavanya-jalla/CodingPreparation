// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import java.util.Scanner;
class SumofDigits {
    public static void main(String[] args) {
        int n;
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        n=Math.abs(n);
        int sum=0;
        while(n>0){
        int l=n%10;
        sum=sum+l;
        n=n/10;
        }
        System.out.println(sum);
        sc.close();
    }
}
    