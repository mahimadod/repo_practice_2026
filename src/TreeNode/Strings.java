package TreeNode;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Strings {

    public static void main(String[] args) {
        countAndSay(4);
    }
    String reverseString(String s){
        char[] arr=s.toCharArray();
        for(int i=0;i<arr.length/2;i++){
            char temp=arr[i];
            arr[i]=arr[arr.length-i-1];
            arr[arr.length-i-1]=temp;
        }
        return String.valueOf(arr);
    }

    boolean isPalindrome(String s){
        char[] arr=s.toCharArray();
        for(int i=0;i<arr.length/2;i++){
            if(arr[i]!=arr[arr.length-i-1]){
                return false;
            }
        }
        return true;
    }

    boolean isAnagram(String s, String t){
        if(s.length()!=t.length())return false;

        char[] arr1=s.toCharArray();
        char[] arr2=t.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        for (int i=0;i<s.length();i++){
            if(arr1[i]!=arr2[i]){
                return false;
            }
        }
        return true;
    }

    //First Non-Repeating Character.
    char firstNonRepeating(String s){
        return s.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting())).entrySet().stream().filter(i->i.getValue()==1).map(Map.Entry::getKey).findFirst().orElse(null);
    }

    // Longest Substring Without Repeating Characters.
    int lengthOfLongestSubstring(String s){
        int max=0;
        int left=0;

        Map<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            if(map.containsKey(s.charAt(i))){
                left=Math.max(left,map.get(s.charAt(i))+1);
            }
            map.put(s.charAt(i),i);
            max=Math.max(max,i-left+1);
        }
        return max;
    }

    //Input: "aabcccccaaa" → "a2b1c5a3"
    //Input: "abc" → "a1b1c1"
     String compress(String s){
        int count=1;
        char letter=s.charAt(0);
        StringBuilder str=new StringBuilder();
        for(int i=1;i<s.length();i++){
            if(letter==s.charAt(i)){
                count++;
            }else{
                str.append(letter).append(count);
                count=1;
                letter=s.charAt(i);
            }
        }
         str.append(letter).append(count);
        return String.valueOf(str);
    }

    //valid parenthesis
    //Input: "()[]{}" → true
    //Input: "(]" → false
    //Input: "([)]" → false
    boolean isValid(String s){
        Stack<Character> stack=new Stack<>();
        for(char x: s.toCharArray()){
            if('{'==x || '['==x || '('==x){
                stack.push(x);
            }else{
                if(stack.isEmpty())return false;
                char st=stack.pop();
                if('}'==x && st!='{'){
                    return false;
                }else if(')'==x && st!='('){
                    return false;
                }else if(']'==x && st!='['){
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    //Question: The count-and-say sequence is a sequence of digit strings defined by a recursive
    //Input: n = 4 → Output: "1211"
    //Input: n = 1 → Output: "1"
    static String countAndSay(int n){
        String result = "1";

        for(int i = 1; i < n; i++){
            StringBuilder sb = new StringBuilder();
            char letter = result.charAt(0);
            int count = 1;

            for(int j = 1; j < result.length(); j++){
                if(result.charAt(j) == letter){
                    count++;
                } else {
                    sb.append(count).append(letter); // note: count first, then letter
                    letter = result.charAt(j);
                    count = 1;
                }
            }
            sb.append(count).append(letter);
            result = sb.toString();
        }
        return result;
    }

    //Longest Palindromic Substring
    //Input: "babad" → "bab"
    //Input: "cbbd" → "bb"
    String longestPalindrome(String s){
        String res="";

        for(int i=0;i<s.length();i++){
            int start=i;
            int end=i;
            while(start>=0 && end<s.length() && s.charAt(start)==s.charAt(end)){
                start--;
                end++;
            }
            String temp=s.substring(start+1,end);
            if(temp.length()>res.length()){
                res=temp;
            }
             start=i;
             end=i+1;
            while(start>=0 && end<s.length() && s.charAt(start)==s.charAt(end)){
                start--;
                end++;
            }
            temp=s.substring(start+1,end);
            if(temp.length()>res.length()){
                res=temp;
            }
        }
        return res;
    }

    int romanToInt(String s){
        return 0;
    }

}
