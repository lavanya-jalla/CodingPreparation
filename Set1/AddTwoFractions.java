import java.util.Scanner;
public class AddTwoFractions{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first number numerator and denominator");
        // int n1=sc.nextInt();
        // int d1=sc.nextInt();
        String str1=sc.next();
        String[] parts1=str1.split("/");
        int n1=Integer.parseInt(parts1[0]);
        int d1=Integer.parseInt(parts1[1]);
        
         System.out.println("Enter second number numerator and denominator");
        // int n2=sc.nextInt();
        // int d2=sc.nextInt();
        String str2=sc.next();
        String[] parts2=str2.split("/");
        int n2=Integer.parseInt(parts2[0]);
        int d2=Integer.parseInt(parts2[1]);
        sc.close();
        if(d1==0||d2==0){
            System.out.println("Denominators cannot be Zero");
            return;
        }
        int numRes=(n1*d2)+(n2*d1);
        int denRes=d1*d2;
        int a=Math.abs(numRes);
        int b=Math.abs(denRes);
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        int hcf=a;
        while(denRes<0){
        numRes=-numRes;
        denRes=-denRes;
        }
        numRes=numRes/hcf;
        denRes=denRes/hcf;
        System.out.print(numRes + "/" + denRes);
        
        
    }
}