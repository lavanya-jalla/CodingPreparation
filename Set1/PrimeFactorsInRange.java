import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class PrimeFactorsInRange{
    public static boolean  isPrime(int n){
        if(n<=1){
            return  true;
        }
        for(int i=2;i*i<=n;i++){
            while(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static int CountPrimes(int R, int L){
       int count=0;
        for(int i=L;i<=R;i++){
            if(isPrime(i)){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        int[][] arr=new int[r][2];
        for(int i=0;i<r;i++){
            arr[i][0]=sc.nextInt();
            arr[i][1]=sc.nextInt();
        }
        List<Integer> result=new ArrayList<>();
       for(int[] range:arr){
           int L=range[0];
           int R=range[1];
           result.add(CountPrimes( R, L));
       }
        System.out.println(result);
    }
}