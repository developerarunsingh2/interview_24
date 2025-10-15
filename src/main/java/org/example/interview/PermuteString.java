package org.example.interview;

public class PermuteString {
    public static void main(String[] args) {
        String str = "ABCD";
        int len = str.length();
        System.out.println("All the permutations of the String are:");
        generatePermutation(str,0,len);
    }

    private static void generatePermutation(String str, int start, int end) {

        if(start == end-1)
        {
         System.out.println(str);
        }

        else {
                for(int i=0;i<end;i++)
                {
                    //Swapping the  string by finding a character

                    str = swapString(str,start,i);

                    //recursively calling the function generate permutation for rest of the charactger

                    generatePermutation(str,start+1,end);

                    //Backtracking and swapping character again

                    str = swapString(str,start, i);
                }
        }
    }

    private static String swapString(String a, int i, int j)
    {
        char[] b = a.toCharArray();
        char ch;
        ch=b[i];
        b[i]=b[j];
        b[j]=ch;
        return String.valueOf(b);
    }
}
