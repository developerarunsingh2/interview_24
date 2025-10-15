package org.example.interview;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
public class IntArrayToList {

        public static void main(String[] args) {
            int[] intArray = {1, 2, 3, 4, 5};

         List<Integer> list =   Arrays.stream(intArray).boxed().collect(Collectors.toList());
            // Convert int[] to List<Integer> using streams
            List<Integer> integerList = IntStream.of(intArray).boxed().collect(Collectors.toList());

            System.out.println(list);
        }
    }


