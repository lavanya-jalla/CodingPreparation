
import java.util.Scanner;
class PerfectNum{
    public boolean isPerfect(int n){
            if(n<=1){
            return false;
        }
        int sum=0;
        
            for (int i=1;i<n;i++){
                if(n%i==0){
                    sum=sum+i;
                
            }
        }
            return n==sum;
            
        }
       
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        PerfectNum perfect=new PerfectNum();
        System.out.println(perfect.isPerfect(n));
        sc.close();
    }
}