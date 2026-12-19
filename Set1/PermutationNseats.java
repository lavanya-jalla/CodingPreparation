import java.util.Scanner;
 public class PermutationNseats{
    static final long MOD=1000000007L;
    public static long nPr(int n,int r){
        if(r>n){
            return 0;
        }
        long result=1;
        for(int i=0;i<r;i++){
            result=(result*(n-i))%MOD;
        }
        return result;
    }
    
   
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int r=sc.nextInt();
    System.out.println(nPr(n,r));
    sc.close();
} 
}