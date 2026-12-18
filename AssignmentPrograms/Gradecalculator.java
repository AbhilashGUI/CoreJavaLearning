package AssignmentPrograms;

import java.util.Scanner;

public class Gradecalculator {

    public static void main(String[] args)
    {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the marks");
        int marks=sc.nextInt();

        if(marks>70 && marks<100)
        {
            System.out.println("Grade A: "+marks);
        }
        else if (marks>60 && marks<70)
        {
            System.out.println("Grade B: "+marks);
        }
        else if (marks>50 && marks<60)
        {
            System.out.println("Grade C: "+marks);
        }
        else if (marks>35 && marks<50)
        {
            System.out.println("Grade D: "+marks);
        }
        else
        {
            System.out.println("Failed");
        }
    }
}
