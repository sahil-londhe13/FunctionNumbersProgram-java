import java.util.Scanner;
public class HarshadFun1{
    public static boolean isHarshad(int no)
    {
        int num=no;
        int sum=0;
        while(no>0)
        {
        int rem=no%10;
        sum=sum+rem;
        no=no/10;
        }
        if(num%sum==0)
        {
            return true;
        }
        else
        {
            return false;
        }
              
    }
     public static void main(String []args)
    {
        Scanner sc =new Scanner (System.in);
        System.out.println("Enter the number for checking Harshad or not :");
        int no=sc.nextInt();
        System.out.println(isHarshad(no));
        System.out.println("-----------------------------");
        System.out.println("Harshad numbers between 1 to 1000 :");
        for(no=1;no<=1000;no++)
        {
           if(isHarshad(no)==true)
           {
            System.out.println(no);
           }
        }
}

}