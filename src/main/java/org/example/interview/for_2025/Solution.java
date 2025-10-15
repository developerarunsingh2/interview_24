package org.example.interview.for_2025;

import java.util.HashSet;

class Solution {
    public static int lengthOfLongestSubstring(String s) {
        
        HashSet<Character> set = new HashSet<>();
      //  int start =0;
        int end = s.length();
        int endIndex = 0;
        int current = 0;
        int max = 0;

        while (current < end) {
            if (!set.contains(s.charAt(current))) {
                set.add(s.charAt(current));
                current++;
                max = Math.max(max, set.size());
            } else {
                set.remove(s.charAt(current));
                endIndex++;
            }
        }
        return max;
    }

    public static void main(String[] args) {

        System.out.println(lengthOfLongestSubstring("ARUNKUMARSINGH"));
    }
}