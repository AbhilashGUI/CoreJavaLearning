package AssignmentPrograms;

import java.util.Scanner;

public class SumOfDigits {

    public static void main(String[] args)
    {
        System.out.println("Enter the number");
        Scanner sc=new Scanner(System.in);
        int number=sc.nextInt();

        int rem,sum=0;

        while (number>0)
        {
            rem=number%10;
            sum=sum+rem;
            number=number/10;

        }

       System.out.println("Sum of the digits: "+sum);


    }
}

 //checked
