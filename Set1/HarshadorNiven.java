// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import java.util.Scanner;
class HarshadorNiven{
    public boolean isHarshad(int n){
         if(n==0){
             return false;
         }
        int sum=0;
        int original=n;
        while(n>0){
        int l=n%10;
        sum=sum+l;
        n=n/10;
        }
        return original%sum==0;
           
        
        
    }
    public static void main(String[] args) {
        int n;
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        n=Math.abs(n);
        HarshadorNiven num=new HarshadorNiven();   
        System.out.println(num.isHarshad(n));
        sc.close();
    }
}
    