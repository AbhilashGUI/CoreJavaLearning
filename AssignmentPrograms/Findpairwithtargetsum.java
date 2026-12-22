package AssignmentPrograms;

import java.util.HashSet;
import java.util.Set;

public class Findpairwithtargetsum {

    public static void main(String[]args)
    {

        int[] numbers={10,20,30,40,50};
        int target=70;

        Set<Integer> set=new HashSet<>();

        for(int number:numbers)
        {
            int complement=target-number;

            if (set.contains(complement))
            {
                System.out.println("PairFound:"+ complement + "+" +number + "="+ target);
            }
            set.add(number);
        }
    }
}
