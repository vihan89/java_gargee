class InvalidCredentialsException extends Exception {
    InvalidCredentialsException(String msg) { super(msg); }
}

public class Main {
    static void login(String user, String pass) throws InvalidCredentialsException {
        if (user == null || pass == null) throw new NullPointerException("Null user/pass");
        if (!"admin".equals(user) || !"1234".equals(pass)) {
            throw new InvalidCredentialsException("Invalid credentials");
        }
        System.out.println("Login success");
    }

    public static void main(String[] args) {
        String[][] tests = { {"admin", "1234"}, {"admin", "wrong"}, {null, "1234"} };

        for (String[] t : tests) {
            try {
                login(t[0], t[1]);
            } catch (InvalidCredentialsException e) {
                System.out.println("Custom: " + e.getMessage());
            } catch (NullPointerException e) {
                System.out.println("Null: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Other: " + e.getMessage());
            }
        }
    }
}
