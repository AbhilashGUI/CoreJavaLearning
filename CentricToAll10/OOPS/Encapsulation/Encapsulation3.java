package CentricToAll10.OOPS.Encapsulation;

public class Encapsulation3 {
    public static void main(String[] args) {

        //Enabling the Getter and Setter condition for username and password

        flipkart flipkart=new flipkart("Abhilash@gmail.com","test@456");

        boolean check= flipkart.isloggedin("abhilash@gmail.com","test@456");
        System.out.println(check);

        boolean check2=flipkart.isloggedin("test@456","abhilash@gmail.com");
        System.out.println(check2);

        flipkart.setUsername("Pranay");
        String username= flipkart.getUsername();
        System.out.println(username);

        flipkart.setPassword("Test333");
        String password= flipkart.getPassword();
        System.out.println(password);

        boolean check3= flipkart.isloggedin("Pranay","Test333");
        System.out.println(check3);


    }

}

class flipkart {

    public flipkart(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    private String username;
    private String password;


    boolean isloggedin(String username, String password) {
        if (username.toLowerCase().equalsIgnoreCase(username) && password.toLowerCase().equalsIgnoreCase(password)) {
            System.out.println("User loggedin successfully");
            return true;
        } else {
            System.out.println("Invalid credentials");
            return false;
        }
    }
}

