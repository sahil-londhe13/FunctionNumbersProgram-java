import java.util.Scanner;
public class StrongFun1{
    public static int factDigitSum(int no)
    {
        int sum=0;
        while(no>0)
        {
            int rem=no%10;
            int fact=1;
            int i=1;
            while(i<=rem)
            {
                fact=fact*i;
                i++;
            }
            sum=sum+fact;
            no=no/10;
        }
        return sum;
    } 
    public static boolean isStrong(int no)
    {
        int num=no;
        int fds=factDigitSum(no);
        if(fds==num)
        {
            return true;
        }
        else 
        {
            return false;
        }

    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number for checking is strong or not :");
        int no =sc.nextInt();
        System.out.println(isStrong(no));
        System.out.println("-----------------------------------------");
        System.out.println("Strong numbers between 1 to 1000 :");
        for (no=0;no<=1000;no++)
        {
            if(isStrong(no)==true)
            {
                System.out.println(no);
            }
        }
    }
}