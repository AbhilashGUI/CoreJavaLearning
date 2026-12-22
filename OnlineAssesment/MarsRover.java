package OnlineAssesment;

public class MarsRover {

    public static int rovermove(int n, String[] cmds)
    {

        int row=0;
        int col=0;

        for(String cmd: cmds)
        {
            switch (cmd)
            {
                case "UP":
                    if(row>0)
                    {
                        row--;
                    }
                    break;

                case "DOWN":
                    if(row<n-1)
                    {
                        row++;
                    }
                    break;

                case "LEFT":
                    if (col >0)
                    {
                        col--;
                    }
                    break;

                case "RIGHT":
                    if(col<n-1)
                    {
                        col++;
                    }
                    break;
            }
        }

        return (row*n)+col;

    }
    public static void main(String[] args)
    {
        int n=4;
        String[] cmds={"RIGHT","UP","DOWN","LEFT","DOWN","DOWN"};
        System.out.println(rovermove(n,cmds));
    }
}
