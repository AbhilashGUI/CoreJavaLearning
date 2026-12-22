package AssignmentPrograms;

import java.util.HashSet;
import java.util.Set;

public class UniquecharactersofString {

    public static void main(String[] args) {

        String name = "vicky";

        Set<Character> characters = new HashSet<>();

        boolean isunique = true;

        for (int i = 0; i < name.length(); i++) {
            char ch = name.charAt(i);

                if (!characters.add(ch)) {
                    isunique = false;
                    break;
                }
            }

            if (isunique) {
                System.out.println("Given string is unique");
            } else {
                System.out.println("Given string is non-unique");
            }


        }
    }

