package TreeNode;

import java.util.*;
import java.util.stream.Collectors;

public class Hashing {
    public static void main(String[] args) {

    }

    //Two Sum — given an array and a target, return indices of two numbers that add up to target.
    static int[] twoSum(int[] nums, int target){
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(target-nums[i])){
                return new int[]{map.get(target-nums[i]), i};
            }
            map.put(nums[i],i);
        }
        return new int[]{-1, -1};
    }

    // Group Anagrams.
    //Input: ["eat","tea","tan","ate","nat","bat"]
    //Output: [["eat","tea","ate"], ["tan","nat"], ["bat"]]
    List<List<String>> groupAnagrams(String[] strs){
/*        Map<String,List<String>> map=new HashMap<>();
        for(int i=0;i<strs.length;i++){
            String curr=strs[i];
            char[] charArr=curr.toCharArray();
            Arrays.sort(charArr);

            if(map.containsKey(String.valueOf(charArr))) {
                List<String> list=map.get(String.valueOf(charArr));
                list.add(strs[i]);
                map.put(String.valueOf(charArr),list);
            }else{
                List<String> list=new ArrayList<>();
                list.add(strs[i]);
                map.put(String.valueOf(charArr),list);
            }
        }
        return new ArrayList<>(map.values());
        -----------------------------------------------------------------------------
        */
        Map<String, List<String>> map = new HashMap<>();
        for(String str : strs){
            char[] charArr = str.toCharArray();
            Arrays.sort(charArr);
            map.computeIfAbsent(String.valueOf(charArr), k -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(map.values());
    }

    //Input: nums = [1,1,1,2,2,3], k = 2
    //Output: [1, 2]
    static int[] topKFrequent(int[] nums, int k){
        Map<Integer,Integer> map=new HashMap<>();

        for (int num:nums){
            map.put(num,map.getOrDefault(num, 0) + 1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> map.get(a) - map.get(b));
        for(Map.Entry<Integer, Integer> x: map.entrySet()){
            pq.offer(x.getKey());
            if(pq.size()>k){
                pq.poll();
            }
        }

        int[] arr=new int[k];
        for(int i=0;i<k;i++){
            arr[i]=pq.poll();
        }
        return arr;
    }

    //Input: [100, 4, 200, 1, 3, 2]
    //Output: 4 (sequence: 1, 2, 3, 4)
    int longestConsecutive(int[] nums) {
        int maxCount = 1;
        Set<Integer> set = new HashSet<>();
        for (int num : nums) set.add(num);

        for (int num : nums) {
            if (!set.contains(num-1)) {
                int count = 1;
                int check = num;
                while (set.contains(check+1)) {
                    count++;
                    check++;
                }
                maxCount=Math.max(maxCount,count);
            }
        }
        return maxCount;
    }

    //Input: nums = [1, 1, 1], k = 2
    //Output: 2 (subarrays: [1,1] at index 0-1 and [1,1] at index 1-2)
    int subarraySum(int[] nums, int k){
    Map<Integer,Integer> map=new HashMap<>();
    return 0;
    }

    //Word Pattern
    // Input: pattern="abba", s="dog cat cat dog" → Output: true
    // Input: pattern="abba", s="dog cat cat fish" → Output: false
    boolean wordPattern(String pattern, String s){
        Map<Character,String> charToStr=new HashMap<>();
        Map<String,Character> strToChar=new HashMap<>();
        String[] arr=s.split("");
        for(int i=0;i<arr.length;i++){
            String word=arr[i];
            Character ch=pattern.charAt(i);
            if(charToStr.containsKey(ch) && !charToStr.get(ch).equals(word))return false;
            if(strToChar.containsKey(word) && strToChar.get(word)!=ch) return false;
            strToChar.put(word,ch);
            charToStr.put(ch,word);
        }
        return true;
    }

    //Isomorphic Strings
    // Input: s="egg", t="add" → Output: true
    // Input: s="foo", t="bar" → Output: false
    boolean isIsomorphic(String s, String t){
        Map<Character,Character> map = new HashMap<>();
        Map<Character,Character> reverse = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char a=s.charAt(i), b=t.charAt(i);
            if(map.containsKey(a) && map.get(a)!=b) return false;
            if(reverse.containsKey(b) && reverse.get(b)!=a) return false;
            map.put(a,b);
            reverse.put(b,a);
        }
        return true;
    }

    //4 Sum Count
    // Input: a=[1,2], b=[-2,-1], c=[-1,2], d=[0,2] → Output: 2
    int fourSumCount(int[] a, int[] b, int[] c, int[] d) {
        Map<Integer, Integer> map1 = new HashMap<>();

        for (int a1 : a) {
            for (int b1 : b) {
                map1.put(a1 + b1, map1.getOrDefault(map1.get(a1 + b1), 0) + 1);
            }
        }
        int res = 0;
        for (int a1 : c) {
            for (int b1 : d) {
                if (map1.containsKey(-(a1 + b1))) {
                    res = res + map1.getOrDefault(-(a1 + b1), 0);
                }
            }
        }
        return res;
    }

    //Find Duplicate File
    // Input: ["root/a 1.txt(abcd) 2.txt(efgh)", "root/c 3.txt(abcd)"]
    // Output: [["root/a/1.txt","root/c/3.txt"]]
    List<List<String>> findDuplicate(String[] paths){
return null;
    }

    //. Continuous Subarray Sum
    // Input: nums=[23,2,4,6,7], k=6 → Output: true (subarray [2,4])
    // Subarray must have length >= 2
    boolean checkSubarraySum(int[] nums, int k){
        Map<Integer,Integer> map=new HashMap<>();
        map.put(0,-1);
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum=sum+nums[i];
            int check=sum%k;
            if(map.containsKey(check)){
                if(i-map.get(check)>=2){
                    return true;
                }
            }else{
                map.put(check,i);
            }
        }
        return true;
    }


}
