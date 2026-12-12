
import java.util.Scanner;
class Amstrong {
    public boolean isAmstrong(int n){
         if(n<0){
            return false;
            
        }
        int original=n;
        int digits=0;
        int temp=n;
        while(temp>0){
            digits++;
            temp=temp/10;
        }
        int sum=0;
        while(n>0){
            int digit=n%10;
            sum=sum+(int)Math.pow(digit,digits);
            n=n/10;
        }
        return sum==original;
        
    }
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
            Amstrong am =new Amstrong();
            System.out.println(am.isAmstrong(n));
            sc.close();
            
            
       
    }

        
       
}