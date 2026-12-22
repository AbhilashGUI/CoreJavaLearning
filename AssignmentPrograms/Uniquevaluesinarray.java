package AssignmentPrograms;


import java.util.LinkedHashSet;
import java.util.Set;

public class Uniquevaluesinarray {

    public static void main(String[] args)
    {

        int[] numbers={12,24,36,48,36,60,24,72,12};

        Set<Integer> uniquenumbers=new LinkedHashSet<>();
        for (int number:numbers)
        {
            uniquenumbers.add(number);
        }

        System.out.println("Unique array: "+uniquenumbers);

    }
}
