package org.example.interview.for_2025;

public class PowerOfTwoBitWise {
    public static void main(String[] args) {

        int num = 32;
        /*
        * bitwise operator is used to check whether the number is power of two or not.
        * here num & (num-1) will give 0 if the number is power of two
        * and will give 1 if the number is not power of two
        * */
        if((num & (num - 1)) == 0){
            System.out.println("provided number is a power of 2");
        }
        else {
            System.out.println(  "provided number is not a power of 2");
        }
    }
}
