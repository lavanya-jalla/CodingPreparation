package Set2;

import java.util.Scanner;
public class DecimalToBinary{
    public static String toBinary(long n){
        if(n==0){
            return "0";
            
        }
        StringBuilder sb=new StringBuilder();
        while(n>0){
            long rem=n%2;
            sb.append(rem);
            n=n/2;
        }
        return sb.reverse().toString();
    }
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long n=sc.nextLong();
        System.out.println(toBinary(n));
        sc.close();
    }
}