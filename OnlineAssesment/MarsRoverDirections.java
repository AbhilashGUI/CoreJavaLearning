package OnlineAssesment;

public class MarsRoverDirections {

    public static void main(String[] args){

        int maxX=5;
        int maxY=5;

        int x=1;
        int y=2;

        char direction='N';
        String commands="LMLMLMLMM";

        for( char command:commands.toCharArray())

        {
            if (command=='L')
            {
             switch (direction)
             {
                 case 'N':direction='W';break;
                 case 'W':direction='S';break;
                 case 'S':direction='E';break;
                 case 'E':direction='N';break;
                 }
             }
            else if (command=='R')
            {
                switch (direction)
                {
                    case 'N':direction='E';break;
                    case 'E':direction='S';break;
                    case 'S':direction='W';break;
                    case 'W':direction='N';break;

            }
        }
            else if (command=='M') {

                int nextX=x;
                int nextY=y;

                switch (direction)
                {
                    case 'N':nextY++;break;
                    case 'S':nextY--;break;
                    case 'E':nextX++;break;
                    case 'W':nextX--;break;
                }

                if(nextX >=0 && nextX<=maxX && nextY >=0 && nextY<=maxY)
                {
                    x=nextX;
                    y=nextY;
                }

            }
        }

        System.out.println(x+" "+y+" "+direction);
    }
}
