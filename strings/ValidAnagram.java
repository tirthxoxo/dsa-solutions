import java.util.*;
// LeetCode 242. Valid Anagram — frequency count, O(n)
public class ValidAnagram{public boolean isAnagram(String s,String t){if(s.length()!=t.length())return false;int[]c=new int[26];for(char ch:s.toCharArray())c[ch-'a']++;for(char ch:t.toCharArray())if(--c[ch-'a']<0)return false;return true;}}
