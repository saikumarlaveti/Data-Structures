package LeetcodeConcepts.SlidingWindow.Variable_Size;

import java.util.HashMap;

public class TotalFruit_03 {
    public static int totalFruit(int[] fruits) {
        int left = 0;
        int maxWindow = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int right = 0 ;right<fruits.length;right++){
            int fruit = fruits[right];
            map.put(fruit, map.getOrDefault(fruit,0)+1);
            System.out.println("map Size - "+map.size());
            while(map.size()>2){

                int leftFruit = fruits[left];
                map.put(leftFruit,map.get(leftFruit)-1);
                if(map.get(leftFruit) == 0){
                    map.remove(leftFruit);
                }
                left++;
            }
            maxWindow = Math.max(maxWindow,right-left+1);

        }
        System.out.println(map);
        return maxWindow;
    }
    public static void main(String[] args) {
        int[] fruits = {0,1,2,2};
        System.out.println(totalFruit(fruits));
    }
}

/*
You are given an integer array fruits, where each element represents a type of fruit growing on a tree.

You have exactly two baskets:
- Each basket can hold only one type of fruit.
- Each basket can hold an unlimited number of fruits.
- You must start collecting from any tree and move only to the right.
- You must collect exactly one fruit from every tree you visit.
- You cannot skip any tree.
Return the maximum number of fruits you can collect.

In other words, find the length of the longest contiguous subarray containing at most two distinct values.
 */
