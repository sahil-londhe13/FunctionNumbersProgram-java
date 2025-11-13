import java.util.Scanner;
public class SpyFun1
{
public static boolean isSpy(int no)
{
    int digitSum=0;
    int digitProd=1;
    while(no>0)
    {
        int rem=no%10;
        digitSum=digitSum+rem;
        digitProd=digitProd*rem;
        no=no/10;
    }
    return digitSum==digitProd;
}
public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number for checking is spy or not :");
        int no =sc.nextInt();
        System.out.println(isSpy(no));
        System.out.println("-----------------------------------------");
        System.out.println("Spy numbers between 1 to 1000 :");
        for (no=0;no<=1000;no++)
        {
            if(isSpy(no)==true)
            {
                System.out.println(no);
            }
        }
    }
}