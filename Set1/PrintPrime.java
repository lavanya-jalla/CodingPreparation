// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import java.util.Scanner;
class PrintPrime{
    public boolean isPrime(int n){
        if(n<=1){
            return false;
        }
        for(int i=2;i<n;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        PrintPrime prime=new PrintPrime();
        boolean first=true;
        System.out.print("[");
        for(int i=2;i<n;i++){
            if(prime.isPrime(i)){
            if(!first){
                System.out.print(",");
            }
        System.out.print(i);
                first=false;
            }
                
            }
        System.out.print("]");
        }
        
    }
