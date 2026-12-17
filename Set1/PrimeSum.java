import java.util.Scanner;
class PrimeSum{
    public static boolean isNumPrimeSum(int n){
        if(n<=1){
            return false;
        }
        for(int i=2;i*i<=n;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        boolean found =false;
       
        for(int i=0;i<=n/2;i++){
            if(isNumPrimeSum(i) && isNumPrimeSum(n-i)){
                System.out.println("true");
                found=true;
                 sc.close();
                return;
                
            }
        }
        if(!found){
            System.out.println("false");
        }
        
    }
}
//output: 28= 25+3(sum of prime =true or false if not prime sum)