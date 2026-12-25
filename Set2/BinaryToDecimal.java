package Set2;

import java.util.Scanner;
public class BinaryToDecimal{
    public static long toDecimal(String str){
        if(str.equals("0")|| str.isEmpty()){
            return 0;
        }
        long decimal=0;
        for(int i=0;i<str.length();i++){
            int digit=str.charAt(i)-'0';
            decimal=decimal*2+digit;
        }
        return decimal;
    
}  
 
    
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        String str=sc.next();
        System.out.println(toDecimal(str));
        sc.close();
    }
}
