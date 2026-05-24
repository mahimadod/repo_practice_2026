package TreeNode;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Java8 {
    public static void java8Questions(){
        // Find the first non-repeating character in a string using Java Streams.
        String s="leetcode";
        s.chars().mapToObj(i->(char)i)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream().filter(i->i.getValue()>1).findFirst().orElseGet(null);

        //convert from string array to stream
        String[] str={};
        Arrays.stream(str).collect(Collectors.toSet());

        //char array to stream
        char[] arr={'a','b','c'};
        new String(arr).chars().mapToObj(i->(char)i).collect(Collectors.toList());

        //[listen', 'eat' , 'bat' , 'ate', 'silent', 'tab', 'tea']
        //listen, silent
        //ate, eat, tea
        //bat, tab

        //Group anagrams together from a list of strings using Streams and Collectors.groupingBy()
        List<String> lsit=new ArrayList<>();
        Map<String, List<String>> x=lsit.stream().collect(Collectors.groupingBy(i->{
            char[] a=i.toCharArray();
            Arrays.sort(a);
            return new String(a);
        }));


        //Find the most frequent character in a string using Streams.
        s.chars()
                .mapToObj(i->(char)i)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);


        //Reverse each word in a sentence using Streams.
        String s1="Hi I am mahima";
        String x1= Arrays.stream(s1.split(" ")).reduce((a1, a2)->a2+ " "+a1).get();
        System.out.println("");

        x1=Arrays.stream(s1.split(" ")).map(i->new StringBuilder(i).reverse().toString()).collect(Collectors.joining(" "));
        System.out.println("");

        //Count the occurrence of each word in a string using Collectors.groupingBy().
        //Find all duplicate characters in a string using Java 8 Streams

        //Check if a string is a palindrome using Streams.
        IntStream.range(0,s1.length()/2).allMatch((i)->s1.charAt(i)==s1.charAt(s1.length()-1-i));

        //sort employee based on
        List<Employee> emp=new ArrayList<>();
        /*emp.sort(Comparator.comparing(Employee::getSal).reversed());*/
        List<Employee> xw=emp.stream().sorted(Comparator.comparing(Employee::getSal).reversed()).collect(Collectors.toList());

        // Given a list of strings, sort them according to length in ascending order.
        lsit.stream().sorted(Comparator.comparing(String::length)).collect(Collectors.toList());

        //How do you merge two unsorted arrays into single sorted array without duplicates?
        int[] l1={};
        int[] l2={};
        IntStream.concat(Arrays.stream(l1),Arrays.stream(l2)).distinct().sorted().toArray();

        //Find second largest number in an array
        Arrays.stream(l1).boxed().sorted(Comparator.reverseOrder()).skip(1);

        //Given an array, find sum and average of all elements?
        IntSummaryStatistics x2=Arrays.stream(l1).summaryStatistics();
        x2.getAverage();
        x2.getSum();

        //How to Flatten a List of Lists
        List<List<Integer>> list= Arrays.asList(Arrays.asList(1,2,3), Arrays.asList(4,5,6), Arrays.asList(7,8,9));
        List<Integer> x3=list.stream().flatMap(Collection::stream).toList();

        //write a method that take a list of strings and group them by their first letter.
        //The result should be a map where key is first letter and value is list of words starting with that letter.
        //Use java 8 streams only
      List<String> list1=new ArrayList<>();
        list1.stream().collect(Collectors.groupingBy(q->q.charAt(0)));

        //Filter Even Numbers, Return list of even numbers.
        List<Integer> list12=new ArrayList<>();
        list12.stream()
                .collect(Collectors.partitioningBy(i -> i % 2 == 0))
                .get(true);
    }
}
