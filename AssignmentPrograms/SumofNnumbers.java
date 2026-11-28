package AssignmentPrograms;

import java.util.Scanner;

public class SumofNnumbers {

    public static void main(String[] args)
    {
        System.out.println("Enter the number");
        Scanner sc=new Scanner(System.in);
        int number=sc.nextInt();
        int sum=0;

        for (int i=1;i<number;i++)
        {
            sum=sum+i;
        }
        System.out.println(sum);
    }
}
