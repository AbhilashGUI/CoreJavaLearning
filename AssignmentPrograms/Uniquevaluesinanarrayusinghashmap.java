package AssignmentPrograms;

import java.util.HashMap;
import java.util.Map;

public class Uniquevaluesinanarrayusinghashmap {

    public static void main(String[] args)
    {

     int[] numbers={10,20,30,40,10,30};

        Map<Integer,Integer> frequencycount=new HashMap<>();

        for(int number:numbers)
        {
            frequencycount.put(number,frequencycount.getOrDefault(number,0)+1);
        }

        System.out.println("Unique values in an array");

        for(Map.Entry<Integer,Integer> entry: frequencycount.entrySet())
        {
            if(entry.getValue()==1)
            {
                System.out.println(entry.getKey());
            }
        }

    }
}
