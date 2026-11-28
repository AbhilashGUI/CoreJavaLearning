package CentricToAll10.OOPS.Encapsulation;

public class Encapsulation2 {

    public static void main(String[] args) {


        Vwologin2 vwologin2 = new Vwologin2("Abhilash", "test@123");

        boolean check = vwologin2.isloggedin("abhilash", "test@123");
        System.out.println(check);

        boolean check2 = vwologin2.isloggedin("ABHILASH", "TEST@123");
        System.out.println(check2);

        vwologin2.setUsername("manish");
        String username= vwologin2.getUsername();
        System.out.println(username);

        boolean check3= vwologin2.isloggedin("manish","test@258");
        System.out.println(check3);
    }


    }


    class Vwologin2 {

        public String getUsername() {
            return username;
        }

        public String getPassword() {
            return password;
        }

        public Vwologin2(String username, String password) {
            this.username = username;
            this.password = password;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        private String username;
        private String password;

        boolean isloggedin(String username, String password) {
            if (username.toLowerCase().equals(username) && password.toLowerCase().equals(password))
            {
                System.out.println("User is loggedin successfully");
                return true;
            } else
            {
                System.out.println("Invalid credentials");
                return false;
            }

    }

    }

