package AssignmentPrograms;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class StringInput_Integercombooutput {

    public static void main(String[] args)
    {

        String str="aabbccc";

        char[] currentchar=str.toCharArray();

        Map<Character,Integer> map=new HashMap<>();

        for (char c:currentchar)
        {
            if (map.containsKey(c))
            {
                map.put(c, map.get(c)+1);
            }
            else
            {
                map.put(c,1);
            }
        }

        Set<Character> set=map.keySet();
        for (Character chrr:set)
        {
            System.out.println(chrr+""+map.get(chrr));
        }

    }
}
