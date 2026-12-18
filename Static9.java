
class User {

    String username;
    String password;
    int attempts = 0;

    static int maxAttempts = 3;

   
    static {
        System.out.println("Security Policy Loaded!");
        System.out.println("Maximum Login Attempts: " + maxAttempts);
        System.out.println();
    }

    
    User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    
    static boolean checkEligibility(User u) {
        return u.attempts < maxAttempts;
    }

    
    void login(String enteredPassword) {

        if (!checkEligibility(this)) {
            System.out.println(username + " account is LOCKED!");
            return;
        }

        if (password.equals(enteredPassword)) {
            System.out.println(username + " Login Successful!");
        } 
        else {
            attempts++;
            System.out.println(username + " Incorrect Password!");
            System.out.println("Attempts: " + attempts);

            if (attempts == maxAttempts) {
                System.out.println(username + " Account Locked!");
            }
        }

        System.out.println();
    }
}

public class Static9 {
    public static void main(String[] args) {

        User u1 = new User("Arun", "1234");
        User u2 = new User("Priya", "5678");
        User u3 = new User("Kavin", "abcd");

        // User 1 - Successful Login
        u1.login("1234");

        // User 2 - Incorrect Password
        u2.login("1111");

        // User 2 - Another Incorrect Password
        u2.login("2222");

        // User 2 - Third Incorrect Password
        u2.login("3333");

        // User 2 - Try after account locking
        u2.login("5678");

        // User 3 - Successful Login
        u3.login("abcd");
    }
}
