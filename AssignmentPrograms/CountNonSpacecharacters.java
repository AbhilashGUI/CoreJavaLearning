package AssignmentPrograms;

public class CountNonSpacecharacters {

    public static void main(String[] args)
    {

        String name="Java RestAssured Selenium Learning";
        int count=0;

        for(int i=0;i<name.length();i++)
        {
            if(name.charAt(i) !=' ')
            {
                count++;
            }
        }
        System.out.println("Original String: "+ name.length());
        System.out.println("Non space characters: "+count);
    }
}
