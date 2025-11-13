import java.util.Scanner;
public class PalinDromeFun1{
    public static boolean  isPalindrome(int no)
    {
        int num=no;
        int rev=0;
        while(no>0)
        {
            int rem=no%10;
            rev=rev*10+rem;
            no=no/10;
        }
        return num==rev;
    }
    public static void main(String [] args)
    {
        Scanner sc =new Scanner (System.in);
        System.out.println("Enter the number for checking Reverse or not :");
        int no=sc.nextInt();
        System.out.println(isPalindrome(no));
        System.out.println("-----------------------------");
        System.out.println("Reverse numbers between 1 to 1000 :");
        for(no=1;no<=1000;no++)
        {
           if(isPalindrome(no)==true)
           {
            System.out.println(no);
           }
        }
    }
}