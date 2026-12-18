package AssignmentPrograms;

public class FindPossiblesubstring {

    public static void main(String[] args)
    {

        String language="Java";

        for(int i=0;i<language.length();i++)
        {
            for(int j=1+i;j<=language.length();j++)
            {
                System.out.println(language.substring(i,j));
            }
        }
    }
}
