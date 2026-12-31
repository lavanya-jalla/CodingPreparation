package Set2;

import java.util.Scanner;
public class CountSetBits{
    public static int setBits(int n){
        if(n<=0){
            return 0;
        }
        int count=0;
        while(n>0){
          n=n&(n-1);
         count++;
        }
        return count;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(setBits(n));
        sc.close();
    }
}
