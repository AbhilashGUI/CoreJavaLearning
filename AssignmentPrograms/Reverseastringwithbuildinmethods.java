package AssignmentPrograms;

public class Reverseastringwithbuildinmethods {

    public static void main(String[] args)
    {

        String name="Challenges";

        StringBuilder sb=new StringBuilder(name);

        String reversedstring=sb.reverse().toString();

        System.out.println(name);
        System.out.println(reversedstring);
    }
}
