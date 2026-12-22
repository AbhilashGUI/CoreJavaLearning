package AssignmentPrograms;

import java.util.Scanner;

public class SwapingofTwoStringsUsingTempvariable {

    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String 1:");
        String name1=sc.nextLine();
        System.out.println("Enter the String 2:");
        String name2=sc.nextLine();

        String temp=name1;
        name1=name2;
        name2=temp;

        System.out.println(name1);
        System.out.println(name2);


    }
}
