package org.example.interview;

public class Add {

    int sum(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        Add add = new Add();
        int sum = add.sum(10, 20);
        System.out.println(sum);
    }
}
