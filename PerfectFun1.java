import java.util.Scanner;
public class PerfectFun1
{
    public static int divSum(int no)
    {
        int dsum=0;
        for (int i=1;i<no;i++)
        {
            if(no%i==0)
            {
                dsum=dsum+i;
            }
        }
        return dsum;
    }
    public static boolean isPerfect(int no,int dsum)
    {
        if(no==dsum)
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
        System.out.println("Enter the number for checking is Perfect or not:");
        int no=sc.nextInt();
        System.out.println(isPerfect(no,divSum(no)));
        System.out.println("-----------------------------");
        System.out.println("Automorphic numbers between 1 to 1000 :");
        for(no=1;no<=1000;no++)
        {
           if(isPerfect(no,divSum(no))==true)
           {
            System.out.println(no);
           }
        }
}
}

