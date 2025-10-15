package org.example.interview.for_2025;

public class countOf1BitInInteger {

    public static void main(String[] args) {

        int num = 3;
        int count = 0;
        while (num > 0) {
            num = num >> 1;
            count++;
        }
        System.out.println(count);

    }
}
