package CentricToAll11.CustomizedExceptions;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class Lab186 {

    public static void main(String[] args) throws FileNotFoundException {

         filenamecheck("Abhilash");
    }

    static void filenamecheck(String filename) throws FileNotFoundException {
        if (filename.length()==0)
        {
            throw new FileNotFoundException("File name is correct");
        }
        File file=new File(filename);
        if (!file.exists())
        {
            throw  new FileNotFoundException("File does not exist");
        }
        FileReader fileReader=new FileReader(file);
        System.out.println("Through a customized exception");
    }
}