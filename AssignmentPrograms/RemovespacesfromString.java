package AssignmentPrograms;

public class RemovespacesfromString {


    public static void main(String[] args) {

        String sentence = "Java is easy if you understand";

        StringBuilder result=new StringBuilder();

        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);

            if(ch !=' ')
            {
                result.append(ch);
            }

        }
        System.out.println("Original String: "+sentence);
        System.out.println("After removing spaces: "+result);
        System.out.println("String length: "+sentence.length());
        System.out.println("Final String: "+result.length());
    }
}
