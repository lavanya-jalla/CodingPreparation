import java.util.Scanner;

class Solution {
public boolean isPalindrome(int n) {
    while(n<0){
        return false;
    }
    int original =n;
    int rev=0;
    while(n>0){
    int l=n%10;
    rev=rev*10+l;
    n=n/10;
    }
    
        return original==rev;  

}
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Solution sol=new Solution();
        System.out.println(sol.isPalindrome(n));
        sc.close();
        

        
    }
}