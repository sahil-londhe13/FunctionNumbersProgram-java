import java.util.Scanner;
public class ArmStrongFun1
{
    public static int cube(int no)
    {
        int sum=0;
        while(no>0)
        {
            int rem=no%10;
            sum=sum+(rem*rem*rem);
            no=no/10;
        }
        return sum;
    }
    public static boolean isArmStrong(int no,int sum)
    {
        if(no==sum)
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
        System.out.println("Enter the number for checking is Armstrong or not:");
        int no=sc.nextInt();
        System.out.println(isArmStrong(no,cube(no)));
        System.out.println("-----------------------------");
        System.out.println("ArmStrong numbers between 1 to 1000 :");
        for(no=1;no<=1000;no++)
        {
           if(isArmStrong(no,cube(no))==true)
           {
            System.out.println(no);
           }
        }
}
}
