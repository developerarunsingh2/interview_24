package org.example.interview;

import java.util.ArrayList;
import java.util.List;

public class CodeTest {


    public static List<String> swap(String str,int initial){

        StringBuilder stringBuilder = new StringBuilder(str);
        char temp = '\u0000';
        char first= temp = stringBuilder.charAt(0);
        List<String> distinctStrCollection = new ArrayList<>();

        List<String>outComes = new ArrayList<>();
        for(int i=1;i<str.length() && initial!=i;i++)
        {
            first = stringBuilder.charAt(i);
            stringBuilder.setCharAt(initial,first);
            stringBuilder.setCharAt(i,temp);
            outComes.add(stringBuilder.toString());
            stringBuilder= new StringBuilder(str);
        }
        return outComes;
    }
    public static void main(String[] args) {
        //print the permutations


        String str = "ABC";

       // str.charAt()
        char [] strCharArray= str.toCharArray();
        char fixedChar = str.charAt(0);
        List<String>finalOutput = new ArrayList<>();
        for(int i=0;i<str.length();i++) {
            int initial = i;
            //   while(i)
            List<String> swappedStringList = swap(str, i);
            finalOutput.add(swappedStringList.toString());
        }
        System.out.println(finalOutput);
    }
}
