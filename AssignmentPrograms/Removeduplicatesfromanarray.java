package AssignmentPrograms;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class Removeduplicatesfromanarray {

    public static void main(String [] args)
    {

        int[] numbers={15,17,33,47,12,15,33,97,85,33};

        Set<Integer> uniquenumbers=new LinkedHashSet<>();

        for (int number:numbers)
        {
            uniquenumbers.add(number);
        }

        System.out.println("Original array: "+Arrays.toString(numbers));
        System.out.println("Unique array: "+uniquenumbers);
        System.out.println(uniquenumbers.size());
    }
}
