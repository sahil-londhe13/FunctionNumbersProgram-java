import java.util.Scanner;
public class NeonFun1
{
    public static int square(int no)
    {
        int square=no*no;
        return square;
    }
    public static boolean isNeon(int no,int square)
    {
        int sum=0;
        while(square>0)
        {
            int rem=square%10;
            sum=sum+rem;
            square=square/10;
        }
        return no==sum;
    }
    public static void main(String []args)
    {
        Scanner sc =new Scanner (System.in);
        System.out.println("Enter the number for checking Neon or not :");
        int no=sc.nextInt();
        System.out.println(isNeon(no,square(no)));
        System.out.println("--------------------------");
        System.out.println("Neon numbers between 1 to 1000 :");
        for(no=0;no<=1000;no++)
        {
           if(isNeon(no,square(no))==true)
           {
            System.out.println(no);
           }
    }
}
}