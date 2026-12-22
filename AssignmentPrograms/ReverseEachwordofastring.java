package AssignmentPrograms;

public class ReverseEachwordofastring {

    public static void main(String[] args)
    {

        String name="I am Learning Java";

        String[] words=name.split(" ");

        for(int i=0;i<words.length;i++)
        {
            String reverse=new StringBuilder(words[i]).reverse().toString();

            System.out.println(reverse+ " ");
        }


    }
}
