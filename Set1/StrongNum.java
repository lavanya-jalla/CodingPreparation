
import java.util.Scanner;
class StrongNum{
    public boolean isStrong(int n){
        if(n<=0){
            return false;
        }
        int original=n;
        int sum=0;
        while(n>0){
         int l=n%10;
        int fact=1;
        for(int i=1;i<=l;i++){
        fact=fact*i;
        }
        sum=sum+fact;
        n=n/10;
        
        }
        return original==sum;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        StrongNum strong=new StrongNum();
        System.out.println(strong.isStrong(n));
        sc.close();
    }
}