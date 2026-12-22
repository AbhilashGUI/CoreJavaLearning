package OnlineAssesment;

import java.util.HashSet;
import java.util.Set;

public class ProjectEstimates {

    public static  int countpairs(int[] projectcosts, int target)
    {
        Set<Integer> costset= new HashSet<>();

        for(int cost: projectcosts)
        {
            costset.add(cost);
        }

        int count=0;

        for(int cost:costset)
        {
            if (costset.contains(cost+target))
            {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args)
    {
        int[] projectcosts={1,5,3,4,2};
        int target=2;

        System.out.println(countpairs(projectcosts,target));


    }
}
