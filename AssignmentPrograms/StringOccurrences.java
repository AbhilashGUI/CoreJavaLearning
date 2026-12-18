package AssignmentPrograms;

import java.util.HashMap;
import java.util.Map;

public class StringOccurrences {

    public static void main(String[] args)
    {
        String name="programming";

        //converting the string to array

        Map<Character,Integer> frequencymap=new HashMap<>();

        for (char character:name.toCharArray())
        {
            frequencymap.put(character, frequencymap.getOrDefault(character,0)+1);
        }

        System.out.println("character occurrences");

        for (Map.Entry<Character,Integer> entry : frequencymap.entrySet())
        {
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }
    }
}
//checked