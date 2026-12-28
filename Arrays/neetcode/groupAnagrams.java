package com.takeyouforward.Arrays.neetcode;

import java.util.*;

public class groupAnagrams {
    public static void main(String[] args) {
        String[] strs = {"act","pots","tops","cat","stop","hat"};

        System.out.println(groupAna2(strs));

    }


    //we will use map as we are grouping the strings
    public static List<List<String>> groupAna(String[] strs){
        Map<String, List<String>> map = new HashMap<>();
        for (String word : strs){
            char[] temp = word.toCharArray();
            Arrays.sort(temp);
            String temp2 = new String(temp);

            if (!map.containsKey(temp2)){
                map.put(temp2, new ArrayList<>());
            }

            map.get(temp2).add(word);
        }

        return new ArrayList<>(map.values());
    }

    //using hash table and counting the letters
    public static List<List<String>> groupAna2(String[] strs){
        Map<String, List<String>> map = new HashMap<>();
        for (String word :  strs){
            int[] count = new int[26];

            for (char c : word.toCharArray()){
                count[c - 'a']++;
            }

            String label = Arrays.toString(count);
            map.putIfAbsent(label, new ArrayList<>());
            map.get(label).add(word);
        }

        return new ArrayList<>(map.values());
//        for (String word : strs) {
//            int[] count = new int[26];
//
//            for (char c : word.toCharArray()) {
//                count[c - 'a']++;
//            }
//
//            StringBuilder sb = new StringBuilder();
//            for (int i = 0; i < 26; i++) {
//                sb.append(count[i]);
//                sb.append('#');
//            }
//            String label = sb.toString();
//
//            if (!map.containsKey(label)) {
//                map.put(label, new ArrayList<>());
//            }
//            map.get(label).add(word);
//        }
//
//        return new ArrayList<>(map.values());
    }

}
