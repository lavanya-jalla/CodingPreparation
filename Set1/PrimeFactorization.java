import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class PrimeFactorization{
    public static List<Integer> PrimeFactors(int n){
        List<Integer> factors=new ArrayList<>();
        if(n<=1){
            return factors;
        }
    
    while(n%2==0){
                factors.add(2);
                n=n/2;
            }
            for(int i=3;i*i<=n;i+=2){
              while(n%i==0){
                  factors.add(i);
                  n=n/i;
              }  
            }
            if(n>2){
                 factors.add(n);
            }
        
        return factors;
        
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
     List<List<Integer>> result = new ArrayList<>();

        for(int nums:arr){
            result.add(PrimeFactors(nums));
        }
            System.out.print(result);
    sc.close();
    }
    
}