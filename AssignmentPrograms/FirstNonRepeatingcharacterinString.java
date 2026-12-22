package AssignmentPrograms;

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeatingcharacterinString {

    public static void main(String[] args)
    {

        String str="abhilash";

        Map<Character,Integer> map=new LinkedHashMap<>();

        for(Character c:str.toCharArray())
        {
            if (map.containsKey(c))
            {
                map.put(c, map.get(c)+1);
            }
            else
            {
                map.put(c,1);
            }

            for (Map.Entry<Character,Integer> entry:map.entrySet())
            {
                if (entry.getValue()==1)
                {
                    System.out.println("First unique character: "+ entry.getKey());
                    return;
                }
            }
        }
    }
}
