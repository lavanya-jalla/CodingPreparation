import java.util.Scanner;
public class replaceZerowithOne{
    public static void main(String[] args){
        String str;
        Scanner sc=new Scanner(System.in);
        str=sc.nextLine();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
                
          if(ch=='0'){
              sb.append('1');
          } 
        else{
            sb.append(ch);
        }
        
        
    }
    System.out.println(sb.toString());
        sc.close();
    
}
}