package Set2;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class SingleFrequency {
     public static int oneOccurance(int[] arr){
        Map<Integer,Integer> freq=new HashMap<>();
        for(int num:arr){
            freq.put(num, freq.getOrDefault(num,0)+1);
        }
        for(int num:arr){
            if(freq.get(num)==1){
                return num;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(oneOccurance(arr));
        sc.close();
    }
    
}
