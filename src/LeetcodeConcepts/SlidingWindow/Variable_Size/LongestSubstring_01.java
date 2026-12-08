package LeetcodeConcepts.SlidingWindow.Variable_Size;

import java.util.HashSet;

public class LongestSubstring_01 {
    public static int longestSubstring(String word){
       int left = 0;
       int maxlength = 0;
       HashSet<Character> result  = new HashSet<>();
       for(int right = 0;right<word.length();right++){
           while(result.contains(word.charAt(right))){
               result.remove(word.charAt(left));
               left++;
           }
           result.add(word.charAt(right));
           maxlength  = Math.max(maxlength,result.size());
       }
       return maxlength;
    }
    public static void main(String[] args) {
        String word = "pwwkew";
        System.out.println(longestSubstring(word));
    }
}
