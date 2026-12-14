import java.util.Scanner;

public class LargeNumDivisibleby9 {
     public boolean isDivisible(String str){
        if(str==null||str.isEmpty()||str.equals("0")){
            return false;
        }
        int sum=0;
        for(int i=0;i<str.length();i++){
          char ch=str.charAt(i);
            sum+=ch-'0';
        }
        return sum%9==0;
        
        
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
       String str=sc.next();
        LargeNumDivisibleby9 num=new LargeNumDivisibleby9();
        System.out.println(num.isDivisible(str));
        sc.close();
    }
    
}
