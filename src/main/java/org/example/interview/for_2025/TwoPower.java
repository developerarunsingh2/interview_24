package org.example.interview.for_2025;

public class TwoPower {
    public static void main(String[] args) {
        int num = 32;
        while(num % 2 == 0 && num > 0){
            num = num/2;
        }

        if(num==1){
            System.out.println("provided number is a power of 2");
        }
        else {
            System.out.println(  "provided number is not a power of 2");
        }

    }
}
