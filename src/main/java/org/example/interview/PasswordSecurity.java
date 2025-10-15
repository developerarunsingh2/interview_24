package org.example.interview;

public class PasswordSecurity {
    public static int minFlipsToSecure(String pwd) {
        int n = pwd.length();
        if (n % 2 != 0) {
            throw new IllegalArgumentException("Password length must be even.");
        }

        int minFlips = 0;
        for (int i = 0; i < n; i += 2) {
            char first = pwd.charAt(i);
            char second = pwd.charAt(i + 1);

            // Calculate the cost to make this segment "00" or "11"
            int toZeros = (first != '0' ? 1 : 0) + (second != '0' ? 1 : 0);
            int toOnes = (first != '1' ? 1 : 0) + (second != '1' ? 1 : 0);

            // Add the minimum of these two costs
            minFlips += Math.min(toZeros, toOnes);
        }

        return minFlips;
    }

    public static void main(String[] args) {
        String pwd = "11001011";
        int result = minFlipsToSecure(pwd);
        System.out.println("Minimum flips required: " + result);
    }
}

