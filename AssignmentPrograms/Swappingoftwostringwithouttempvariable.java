package AssignmentPrograms;

import java.util.Scanner;

public class Swappingoftwostringwithouttempvariable {

    public static void main(String[] args)
    {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String 1");
        String name1=sc.nextLine();
        System.out.println("Enter the String 2");
        String name2=sc.nextLine();

        //Swapping without temp variable

        name1=name1+name2;

        name2=name1.substring(0,name1.length()-name2.length());

        name1=name1.substring(name2.length());

        System.out.println("String 1 after swapping:"+name1);
        System.out.println("String 2 after swapping:"+name2);

    }
}
