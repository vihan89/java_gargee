import java.util.*;

public class Main {
    static Map<String, Double> balances = new HashMap<>();

    public static void main(String[] args) {
        balances.put("A100", 5000.0);
        balances.put("A101", 2500.0);
        balances.put("A102", 800.0);
        balances.put("A103", 12000.0);

        deposit("A102", 200.0);
        withdraw("A101", 500.0);
        withdraw("A102", 2000.0);
        System.out.println("A102 balance: " + getBalance("A102"));
    }

    static void deposit(String accNo, double amount) {
        balances.put(accNo, getBalance(accNo) + amount);
    }

    static void withdraw(String accNo, double amount) {
        if (!balances.containsKey(accNo)) {
            return;
        }
        double bal = balances.get(accNo);
        if (bal >= amount) {
            balances.put(accNo, bal - amount);
        }
    }

    static double getBalance(String accNo) {
        return balances.getOrDefault(accNo, 0.0);
    }
}
