package org.example.interview.for_2025;

import java.util.Arrays;

public class BinarySearching {
    static String str;

    public void BinarySearching() {
        System.out.println("do nothing");
    }

    public static int binarySearch(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return -1;
    }
    public static void main(String[] arg) {


        int arr[] = {5, 6, 7, 8, 9, 10, 1, 2, 3};
        Arrays.sort(arr);
        int key = 3;
        int result = binarySearch(arr, key);
        System.out.println("Element found at index: " + result);
    }
}
