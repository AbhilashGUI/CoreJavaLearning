package AssignmentPrograms;

public class Countupperandlowercase {

    public static void main(String[] args)
    {

        String name="Java RestAssured Selenium";

        int uppercasecount=0;
        int lowercasecount=0;

        for(int i=0;i<name.length();i++)
        {
            char ch=name.charAt(i);

            if(Character.isWhitespace(ch))
            {
                continue;
            }
            if(Character.isUpperCase(ch))
            {
                uppercasecount++;
            }
            else if(Character.isLowerCase(ch))
            {
                  lowercasecount++;
            }
        }
        System.out.println("Original String:"+ name);
        System.out.println("Uppercase characters:"+uppercasecount);
        System.out.println("Lowercase characters:"+lowercasecount);
        System.out.println("Total characters excluding the spaces:"+(uppercasecount+lowercasecount));

    }
}
