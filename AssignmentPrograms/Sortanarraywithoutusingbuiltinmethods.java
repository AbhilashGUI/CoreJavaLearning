package AssignmentPrograms;

import java.util.Arrays;

public class Sortanarraywithoutusingbuiltinmethods {

    public static void main(String[] args)
    {

        int[] numbers={10,40,50,20,30};

        System.out.println("Original array:"+ Arrays.toString(numbers));

        for(int i=0;i<numbers.length-1;i++)
        {
            for(int j=0;j< numbers.length-1;j++)
            {

                if(numbers[j]>numbers[j+1])
                {
                    int temp=numbers[j];
                    numbers[j]=numbers[j+1];
                    numbers[j+1]=temp;
                }
            }
        }
        System.out.println("Sorted array: "+Arrays.toString(numbers));
    }
}
