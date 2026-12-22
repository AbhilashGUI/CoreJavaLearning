package AssignmentPrograms;

import java.util.LinkedHashSet;
import java.util.Set;

public class Distinctcharacters {

    public static void main(String[] args)
    {

        String name="Abhilash";

        Set<Character> distinctcharacters=new LinkedHashSet<>();

        for(int i=0;i<name.length();i++)
        {
            char ch=name.charAt(i);
            distinctcharacters.add(ch);

        }
        System.out.println("Original name:"+name);
        System.out.println("Unique characters:"+distinctcharacters);


    }


}
