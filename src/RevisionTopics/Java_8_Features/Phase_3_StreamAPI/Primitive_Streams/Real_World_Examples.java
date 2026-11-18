package RevisionTopics.Java_8_Features.Phase_3_StreamAPI.Primitive_Streams;


import java.util.HashSet;
public class Real_World_Examples {

    public static int lengthOfLongestSubstring(String word) {

        HashSet<Character> result = new HashSet<>();

        int left = 0;
        int longSubString = 0;

        for (int right = 0; right < word.length(); right++) {

            // Shrink while duplicate exists
            while (result.contains(word.charAt(right))) {
                result.remove(word.charAt(left));
                left++;
            }

            // Add the current character
            result.add(word.charAt(right));

            // Update maximum length
            longSubString = Math.max(longSubString, result.size());
        }

        return longSubString;
    }

    public static void main(String[] args) {
        String str = "abcdabcdabaesdf";
        System.out.println(lengthOfLongestSubstring(str));
    }
}
