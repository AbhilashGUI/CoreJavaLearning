package AssignmentPrograms;

import java.util.HashSet;
import java.util.Set;

public class Removeduplicateelmentsinanarrayandreturnsize {

    public static void main(String[] args) {

        int[] array = {10, 20, 30, 50, 10, 20, 80, 60};

        Set<Integer> set = new HashSet<Integer>();
        for (int i = 0; i < array.length; i++) {
            set.add(array[i]);
        }
        System.out.println(set);

        System.out.println("Size of Set : " + set.size());
    }
    }

