import java.util.Scanner;
public class AutoMorphicFun1{
    public static int square(int no)
    {
        int square=no*no;
        return square;
    } 
    public static boolean isAM(int no,int square)
    {
        int rem=0;
        int rem1=0;
        while(no>0)
        {
            int nrem=no%10;
            rem=rem*10+nrem;
            int srem=square%10;
            rem1=rem1*10+srem;
            no=no/10;
            square=square/10;

        }
        return rem==rem1;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number for checking is Automorphic or not:");
        int no=sc.nextInt();
        System.out.println(isAM(no,square(no)));
        System.out.println("-----------------------------");
        System.out.println("Automorphic numbers between 1 to 1000 :");
        for(no=1;no<=1000;no++)
        {
           if(isAM(no,square(no))==true)
           {
            System.out.println(no);
           }
        }
}
    }
