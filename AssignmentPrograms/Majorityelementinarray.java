package AssignmentPrograms;

import java.util.HashMap;
import java.util.Map;

public class Majorityelementinarray {

    public static void main(String[] args)
    {

        int[] numbers={1,2,2,2,2,1};

        Map<Integer,Integer> map=new HashMap<>();

        for(int number: numbers)
        {
            map.put(number, map.getOrDefault(number,0)+1);

            if(map.get(number)>numbers.length/2)
            {
                System.out.println("Majority element: "+number);
                return;
            }
        }
        System.out.println("No majority element found");
    }
}
