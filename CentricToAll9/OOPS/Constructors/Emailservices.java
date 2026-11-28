package CentricToAll9.OOPS.Constructors;

import java.util.Scanner;

public class Emailservices {

    //Attributes

    String emailaddress1;
    String emailaddress2;



    /**
     * Defining the default constructor
     * Emailservices() {
     * System.out.println("I'm a default constructor");
     * }
     **/


    //Initializing parameter constructor
    Emailservices(String emailaddress1,String emailaddress2) {
        this.emailaddress1 = emailaddress1;
        this.emailaddress2 = emailaddress2;


    }


    void printdetails() {
        System.out.println("Your email address -->" +emailaddress1);
        System.out.println("Your secondary emailaddress-->" +emailaddress2);
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the emailaddress");
        String emailaddress1 = sc.nextLine();
        System.out.println("Enter the emailaddress2");
        String emailaddress2=sc.nextLine();
        Emailservices es = new Emailservices(emailaddress1,emailaddress2);
        es.printdetails();
        sc.close();



    }
}
