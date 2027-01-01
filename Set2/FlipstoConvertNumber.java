package Set2;

import java.util.Scanner;

public class FlipstoConvertNumber {
    public static int countFlips(int start,int goal){
        int flips=0;
        int xor=start^goal;
        while(xor!=0){
          xor=xor&(xor-1);  
            flips++;
        }
        return flips;     
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int start=sc.nextInt();
        int goal=sc.nextInt();
        System.out.println(countFlips(start,goal));
        sc.close();

    }
    
}
