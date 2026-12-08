package LeetcodeConcepts.SlidingWindow.Variable_Size;

import java.util.HashMap;

public class longestSubstringKDistinct_02 {
    public static int longestSubstringKDistinct(String word, int k) {
        if(k ==0 ||word.isEmpty()){
            return 0;
        }
        int left = 0;
        int maxLength = 0;
        HashMap<Character,Integer> map = new HashMap<>();
        for(int right = 0;right<word.length();right++){
            char ch = word.charAt(right);
            map.put(ch, map.getOrDefault(ch,0)+1);
            while(map.size()>k){
                    char leftChar = word.charAt(left);
                    map.put(leftChar,map.get(leftChar)-1);
                    if(map.get(leftChar)==0){
                        map.remove(leftChar);
                    }
                    left++;
            }
            int currentLength = right - left + 1;
            maxLength = Math.max(maxLength, currentLength);
        }
        return maxLength;
    }
    public static void main(String[] args) {

    }
}
