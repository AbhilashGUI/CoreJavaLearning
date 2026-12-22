package AssignmentPrograms;

public class Thirdlargestdistinctnumber {

    public static void main(String[] args)
    {

        int[] numbers={10,25,5,40,30,25,40};

        int largest=Integer.MIN_VALUE;
        int secondlargest=Integer.MIN_VALUE;
        int thirdlargest=Integer.MIN_VALUE;

        boolean foundthird=false;

        for(int i=0;i<numbers.length;i++) {
            if (numbers[i] > largest) {
                thirdlargest = secondlargest;
                secondlargest = largest;
                largest = numbers[i];
            } else if (numbers[i] > secondlargest && numbers[i] != largest) {
                thirdlargest = secondlargest;
                secondlargest = numbers[i];
            } else if (numbers[i] > thirdlargest && numbers[i] != secondlargest && numbers[i] != largest) {
                thirdlargest = numbers[i];
            }
        }


        for(int number:numbers)
        {
            if(number==thirdlargest && thirdlargest !=Integer.MIN_VALUE)
            {
                foundthird=true;
                break;
            }
        }
        if(foundthird)
        {
            System.out.println("Largest number: "+largest);
            System.out.println("Second number:"+secondlargest);
            System.out.println("Third number:"+thirdlargest);

        }
        else
        {
            System.out.println("Third largest distinct number not found");
        }
    }
}
