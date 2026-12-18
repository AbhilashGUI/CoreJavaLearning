package AssignmentPrograms;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class UniquecharacterinString {

    public static void main(String[] args)
    {

        String str="abhilash";
        char[] currentchar =str.toCharArray();

        Map<Character,Integer> map=new LinkedHashMap<>();

        for(Character c:currentchar)
        {
            if (map.containsKey(c))
            {
                map.put(c, map.get(c)+1);
            }
            else
            {
                map.put(c,1);
            }
            Set<Character> set=map.keySet();
            for (Character chrr:set)
            {
                if (map.get(chrr)==1)
                {
                    System.out.println("First unique character: "+chrr);
                    return;
                }
            }
        }
    }
}
