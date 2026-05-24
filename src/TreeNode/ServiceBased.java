package TreeNode;

import java.util.*;

public class ServiceBased {


    public static void javaQuestionsServiceBased(){
        // How do you reverse a string in Java?
        String s="leetcode";
        char[] arr=s.toCharArray();
        for(int i=0;i<s.length()/2;i++){
            char temp=arr[i];
            arr[i]=arr[arr.length-1-i];
            arr[arr.length-i-1]=temp;
        }

        //WAP to change string input = “aabbccc” to output input=a2b2c3
        char firstChar=arr[0];
        int count=1;
        StringBuilder strRes=new StringBuilder();
        for(int i=1;i<s.length();i++){
            if(arr[i]!=firstChar){
                strRes.append(firstChar);
                strRes.append(count);
                count=1;
                firstChar=arr[i];
            }else{
                count++;
            }
        }
        strRes.append(firstChar);
        strRes.append(count);

        //4. WAP to remove duplicate element from Array and return size


    }



    //https://leetcode.com/problems/two-sum/description/
    //greedy style with hashmap
    //own
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }

    //https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
    //own
    public static int maxProfit(int[] prices) {
        //greedy algorithm
        int profit = 0, buy = prices[0], sell = 1;
        for (int i = sell; i < prices.length; i++) {
            if (prices[i] < buy) {
                buy = prices[i];
            } else if (prices[i] - buy > profit) {
                profit = prices[i] - buy;
            }
        }
        return profit;


        //-------------------SOLUTION-2
        //Kandane's algorithm
        /*int maxCurrent = 0;
        int maxGlobal = 0;

        for (int i = 1; i < prices.length; i++) {
            int diff = prices[i] - prices[i - 1];

            maxCurrent = Math.max(0, maxCurrent + diff);
            maxGlobal = Math.max(maxGlobal, maxCurrent);
        }

        return maxGlobal;*/

    }

    //https://leetcode.com/problems/majority-element/
    //own
    public static int majorityElement(int[] nums) {
       /* int majorityTimes= (nums.length/2)+1;
        Map<Integer,Integer> map=new HashMap<>();
        for(int x:nums){
            map.merge(x, 1, Integer::sum);
        }
        for(Map.Entry y:map.entrySet()){
            if((int) y.getValue()>=majorityTimes){
                return (int)y.getKey();
            }
        }
        return -1;*/

        //--------------------------SOLUTION 2 (Boyer–Moore Voting Algorithm)
        /*
         * Initialization: Set count = 0 and candidate = None.
         * First pass (candidate selection):
         * For each element x:
         * If count == 0, set candidate = x.
         * Increment count if x == candidate; otherwise, decrement count.
         * After traversal, candidate holds a potential majority element.
         * Second pass (verification): Count the number of occurrences of candidate.
         * If it exceeds ⌊n/2⌋, it is the majority; otherwise, no majority exists.
         * */
        int candidate = 0, count = 0;
        for (int x : nums) {
            if (count == 0) {
                candidate = x;
            }
            if (x == candidate) {
                count++;
            } else {
                count--;
            }
        }
        return candidate;

    }

    //https://leetcode.com/problems/move-zeroes/description/
    //not own
    public static void moveZeroes(int[] nums) {
        //logic being if fast is not zero keep bringing to front,
        // all non zeros will automatically move to the end
        int slow = 0, fast = 0;
        while (fast < nums.length) {
            if (nums[fast] != 0) {
                int temp = nums[slow];
                nums[slow] = nums[fast];
                nums[fast] = temp;
                slow++;
            }
            fast++;
        }
    }

    //https://leetcode.com/problems/squares-of-a-sorted-array/description/
    //not own
    public static int[] sortedSquares(int[] nums) {

        /*return Arrays.stream(nums).boxed().sorted().map(i->i*i).mapToInt(Integer::intValue).toArray();*/
        //---------------------------------SOLUTION 2 pointer approach ---------------------------------
        /*
        Time: O(n) — each pointer moves at most n steps, so together still O(n)
        Space: O(1) — just two variables, no extra data structure
        * */
       /* int left = 0, right = nums.length - 1, i = nums.length - 1;
        int[] result = new int[nums.length];

        while (i >= 0) {
            if (Math.abs(nums[left]) <= Math.abs(nums[right])) {
                result[i] = nums[right] * nums[right];
                i--;
                right--;
            } else {
                result[i] = nums[left] * nums[left];
                i--;
                left++;
            }
        }
        return result;*/

    }

    // https://leetcode.com/problems/merge-sorted-array/description/
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        //trick was only start from the end, and we figured it out this time
        //own
        int left = m - 1, right = n - 1, i = n + m - 1;
        while (left >= 0 && right >= 0) {
            if (nums1[left] <= nums2[right]) {
                nums1[i] = nums2[right];
                right--;
                i--;
            } else if (nums1[left] > nums2[right]) {
                nums1[i] = nums1[left];
                i--;
                left--;
            }
        }
        while (left >= 0) {
            nums1[i] = nums1[left];
            i--;
            left--;
        }
        while (right >= 0) {
            nums1[i] = nums2[right];
            i--;
            right--;
        }
    }

    //https://leetcode.com/problems/remove-duplicates-from-sorted-array/description/
    //not own
    public static int removeDuplicates(int[] nums) {
        //We knew this was a 2 pointer problem
        // we always get stuck trying to understand what happens if more than 2 duplicates
        // what we need to remember is while shifting we first do the ++ of slow then do the assignment and move forward
        int slow = 0, fast = 1;
        while (fast < nums.length) {
            if (nums[slow] == nums[fast]) {
                fast++;
            } else {
                slow++;
                nums[slow] = nums[fast];
                fast++;
            }
        }
        slow++; // also remember this, for catering to the last element
        return slow;
    }

    //https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/description/
    // didnt do
    public static int removeDuplicatesII(int[] nums) {
        // 0,0,1,1,1,1,2,3,3
        // 0,0,1,1,2,3,3
        int l = 2;
        for (int i = 2; i < nums.length; i++) {
            if (nums[i] == nums[l - 2]) {
                continue;
            } else {
                nums[l] = nums[i];
                l++;
            }
        }
        return l;

    }

    //https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/
    // not own (optimized solution hint : use negativing the numbers to find not occurring indexes )
    public static List<Integer> findDisappearedNumbers(int[] nums) {
        /*Set<Integer> set=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        int i=1;
        List<Integer> list=new ArrayList<>();
        while (i<=nums.length){
            if(!set.contains(i)){
                list.add(i);
            }
            i++;
        }
        return list;*/
        //----------------------------------SOLUTION-2
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            int x = Math.abs(nums[i]) - 1;
            if (nums[Math.abs(nums[i]) - 1] > 0) {
                nums[x] = -nums[Math.abs(nums[i]) - 1];
            }
        }
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) {
                list.add(i + 1);
            }
        }
        return list;
    }

    //https://leetcode.com/problems/intersection-of-two-arrays/
    //own
    public static int[] intersection(int[] nums1, int[] nums2) {
       /* Set<Integer> set=new HashSet<>();
        List<Integer> list1=new ArrayList<>();

        for(int num:nums2){
            list1.add(num);
        }

        for(int num : nums1){
            if(list1.contains(num)){
                set.add(num);
            }
        }
        return set.stream().mapToInt(x->x).toArray();*/
        //-----------------------------------------------------------------------
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums1) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        Set<Integer> set = new HashSet<>();

        for (int num : nums2) {
            if (map.containsKey(num)) {
                set.add(num);
            }
        }
        return set.stream().mapToInt(x -> x).toArray();
    }

    //https://leetcode.com/problems/intersection-of-two-arrays-ii/description/
    //not own
    public static int[] intersect(int[] nums1, int[] nums2) {
     /*   Map<Integer, Integer> map1 = new HashMap<>();
        for (int num : nums1) {
            map1.put(num, map1.getOrDefault(num, 0) + 1);
        }

        Map<Integer, Integer> map2 = new HashMap<>();
        for (int num : nums2) {
            map2.put(num, map2.getOrDefault(num, 0) + 1);
        }
        List<Integer> list = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : map1.entrySet()) {
            if (map2.containsKey(entry.getKey())) {
                if (map1.get(entry.getKey()) > map2.get(entry.getKey())) {
                    for (int i = 0; i < map2.get(entry.getKey()); i++) {
                        list.add(entry.getKey());
                    }
                } else {
                    for (int i = 0; i < map1.get(entry.getKey()); i++) {
                        list.add(entry.getKey());
                    }
                }
            }
        }
        return list.stream().mapToInt(x->x).toArray();*/
        //------------------------------SOLUTION-2---------------------------------
        // hint 1 :pointers to iterate over elements, make decision based on if they are greater than, equal to of less than
        // hint 2 : then think of amending one of the existing arrays to serve you as your response array

    /*    int l1 = nums1.length;
        int l2 = nums2.length;
        int i = 0, j = 0, k = 0;
        Arrays.sort(nums1);
        Arrays.sort(nums2);

        while (i < l1 && j < l2) {
            if (nums1[i] > nums2[j]) {
                j++;
            } else if (nums1[i] < nums2[j]) {
                i++;
            } else {
                nums1[k] = nums1[i];
                k++;
                i++;
                j++;
            }
        }
        return Arrays.copyOfRange(nums1, 0, k);*/
    }

    //https://leetcode.com/problems/maximum-population-year/
    //own
    public static int maximumPopulation(int[][] logs) {
     /*   int maxPop=0;
        int maxPopYear=1950;
        for (int year = 1950; year < 2051; year++){
            int count=0;
            for(int i=0;i<logs.length;i++){
                if(logs[i][0] <= year && logs[i][1]> year){
                    count++;
                }
            }

            if(count> maxPop){
                maxPopYear=year;
                maxPop=count;
            }
        }
        return maxPopYear;*/
        //----------------------------SOLUTION-2---------------------
    /*    int[] years = new int[101];
        for (int i = 0; i < logs.length; i++) {
            for (int j = logs[i][0] - 1950; j < logs[i][1] - 1950; j++) {
                years[j]++;
            }
        }
        int maxPop = 0, maxPopYear = 1950;
        for (int k = 0; k < years.length; k++) {
            if (maxPop < years[k]) {
                maxPopYear = k + 1950;
                maxPop = years[k];
            }
        }
        return maxPopYear;*/
    }

    //https://leetcode.com/problems/find-pivot-index/description/
    //own
    public static int pivotIndex(int[] nums) {

      /*  int[] sumForward=new int[nums.length];
        sumForward[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            sumForward[i]=nums[i]+sumForward[i-1];
        }

        int[] sumBackward=new int[nums.length];
        sumBackward[nums.length-1]=nums[nums.length-1];
        for(int i=nums.length-2;i>=0;i--){
            sumBackward[i]=nums[i]+sumBackward[i+1];
        }

        for(int i=0;i<nums.length;i++){
            int left=0;
            int right=0;
            if(i-1>=0){
                left=sumForward[i-1];
            }
            if(i+1<= nums.length-1){
                right=sumBackward[i+1];
            }
            if(left==right){
                return i;
            }
        }
        return -1;*/

        //---------------SOLUTION-2
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];
        }
        int left = 0;
        int i = 0;
        while (i < nums.length) {
            int right = sum - left - nums[i];
            if (left == right) {
                return i;
            }
            i++;
            left = left + nums[i - 1];
        }
        return -1;
    }

    //https://leetcode.com/problems/running-sum-of-1d-array/description/
    //own
    public static int[] runningSum(int[] nums) {
        int[] sumForward = new int[nums.length];
        sumForward[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            sumForward[i] = nums[i] + sumForward[i - 1];
        }
        return sumForward;
    }

    int findKthLargest(int[] nums, int k){
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(k);

        for(int x : nums){
            minHeap.add(x);
            if(minHeap.size()>k){
                minHeap.poll();
            }
        }
        return minHeap.peek();
    }

    public int lengthOfLongestSubstring(String s){
     int left=0,right=0,maxCount=0;
     Map<Character,Integer> map=new HashMap<>();
     while(right<s.length()){
        if(map.containsKey(s.charAt(right))&& map.get(s.charAt(right)) >= left){
            maxCount=Math.max(maxCount,right-left);
            left=map.get(s.charAt(right))+1;
            map.put(s.charAt(right),right);
            right++;
        }else{
            map.put(s.charAt(right),right);
            right++;
        }
     }
        maxCount=Math.max(maxCount,right-left);
     return maxCount;
    }

    public int maxSumSubarray(int[] arr, int k){
        int sum=0,max=0;
        for(int i=0;i<arr.length;i++){
                if(i<k){
                    sum=sum+arr[i];
                }else{
                    sum=sum + arr[i] - arr[i-k];
                }
                max=Math.max(max,sum);
        }
        return max;
    }

   /* public String minWindow(String s, String t){
        Map<Character,Integer> mapForT=new HashMap<>();
        Map<Character,Integer> mapForS=new HashMap<>();

        for(Character x : t.toCharArray()){
            mapForT.put(x, mapForT.getOrDefault(x,0)+1);
        }

        int formed=0;
        int left=0,right=1;

        while(left<right){
            //case 1
            if(formed<mapForT.size()){
                Character curr=s.charAt(right);
                if(mapForT.containsKey(curr) && mapForT.get(curr).equals(mapForS.get(curr))){
                    formed++;
                }
                while(formed== mapForS.size()){
                    if(right-left+1<){

                    }
                }
                right++;
            }
        }
    }*/


}
