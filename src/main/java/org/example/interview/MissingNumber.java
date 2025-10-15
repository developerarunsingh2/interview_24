package org.example.interview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// americal express round 1
public class MissingNumber {

    public static void main(String[] args) {
//        Get missing number in unsorted consecutive list of integer. Ex: input = [4,1,5,7,3,6,9], output should be [2,8]

//
        int input[] = {4,1,5,7,3,6,9};
//        int length = input.length+1;
//
//        int expectedSum = (length *(length+1))/2;
//
//        int inputSum = 0;
//
//        for(int i=0;i<length;i++)
//        {
//            inputSum = inputSum + input[i];
//        }
//
//        int missingNumbersSum = expectedSum - inputSum;
//
//        int i=1;
//

        Arrays.sort(input);
        List<Integer>list = List.of(4, 1, 5, 7, 3, 6, 9);
        List<Integer>missingElement = new ArrayList<>();
        List<Integer> sorted = list.stream().sorted().collect(Collectors.toList());
        int initialValue=sorted.get(0);        int lastValue = list.get(list.size()-1);

        for(int i=initialValue;i<=lastValue;i++)
        {
         if(!sorted.contains(i))
         {
            missingElement.add(i);
         }
        }
        System.out.println(missingElement);
        System.out.println(sorted);
    }
}
