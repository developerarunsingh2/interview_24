package org.example.interview;

import java.util.Arrays;

public class RemoveElement {
    public static void main(String[] args) {
        int arr[]={3,5,1,7,8};
        //remove 1
        removeElement(arr,1);
        Arrays.stream(arr).forEach(System.out::println);
    }

    private static void removeElement(int[] arr, int val) {
        int k=0;
        for(int i=0;i<arr.length;i++) {
            if(arr[i]!=val)
            {
                arr[k]=arr[i];
                k++;
            }

        }}
}
