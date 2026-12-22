package AssignmentPrograms;

public class MinMaxinArray {

    public static void main(String[] args)
    {

        int[] array={12,36,48,54,66,78,95,4,49,63};

        int smallest=array[0];
        int largest=array[0];

        for(int i=1;i<array.length;i++)
        {
            if(array[i]>largest)
            {
                largest=array[i];
            }

            if(array[i]<smallest)
            {
                smallest=array[i];

            }
        }
        System.out.println("Largest in array:"+largest);
        System.out.println("Smallest in array:"+smallest);

    }
}
