package AssignmentPrograms;

import java.util.ArrayList;
import java.util.List;

public class Oddnumberslist {

    public static void main(String[] args) {

        int[] numbers = {10, 15, 20, 25, 30, 35, 40};

        List<Integer> oddnumbers = new ArrayList<>();

        for (int number : numbers) {
            if (number % 2 != 0) {
                oddnumbers.add(number);
            }
        }
            System.out.println("Original Array:" + java.util.Arrays.toString(numbers));
            System.out.println("Odd numbers:" + oddnumbers);


        }
    }
