package AssignmentPrograms;

public class Removecharacterfromastring {

    public static void main(String[] args)
    {

        String name="Abhilash";
        char removechar='a';

        StringBuilder result=new StringBuilder();
        for(int i=0;i<name.length();i++)
        {
          char ch=name.charAt(i);
            if(ch !=removechar)
            {
                result.append(ch);
            }
        }
        System.out.println(name);
        System.out.println(result);
    }
}
