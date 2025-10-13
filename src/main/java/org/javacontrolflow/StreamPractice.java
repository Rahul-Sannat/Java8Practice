package org.javacontrolflow;

import com.sun.security.jgss.GSSUtil;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamPractice {
    public static void main(String[] args) {

        List<Employee> employeeList = new ArrayList<Employee>();

        employeeList.add(new Employee(111, "Jiya Brein", 32, "Female", "HR", 2011, 25000.0));
        employeeList.add(new Employee(122, "Paul Niksui", 25, "Male", "Sales And Marketing", 2015, 13500.0));
        employeeList.add(new Employee(133, "Martin Theron", 29, "Male", "Infrastructure", 2012, 18000.0));
        employeeList.add(new Employee(144, "Murali Gowda", 28, "Male", "Product Development", 2014, 32500.0));
        employeeList.add(new Employee(155, "Nima Roy", 27, "Female", "HR", 2013, 22700.0));
        employeeList.add(new Employee(166, "Iqbal Hussain", 43, "Male", "Security And Transport", 2016, 10500.0));
        employeeList.add(new Employee(177, "Manu Sharma", 35, "Male", "Account And Finance", 2010, 27000.0));
        employeeList.add(new Employee(188, "Wang Liu", 31, "Male", "Product Development", 2015, 34500.0));
        employeeList.add(new Employee(199, "Amelia Zoe", 24, "Female", "Sales And Marketing", 2016, 11500.0));
        employeeList.add(new Employee(200, "Jaden Dough", 38, "Male", "Security And Transport", 2015, 11000.5));
        employeeList.add(new Employee(211, "Jasna Kaur", 27, "Female", "Infrastructure", 2014, 15700.0));
        employeeList.add(new Employee(222, "Nitin Joshi", 25, "Male", "Product Development", 2016, 28200.0));
        employeeList.add(new Employee(233, "Jyothi Reddy", 27, "Female", "Account And Finance", 2013, 21300.0));
        employeeList.add(new Employee(244, "Nicolus Den", 24, "Male", "Sales And Marketing", 2017, 10700.5));
        employeeList.add(new Employee(255, "Ali Baig", 23, "Male", "Infrastructure", 2018, 12700.0));
        employeeList.add(new Employee(266, "Sanvi Pandey", 26, "Female", "Product Development", 2015, 28900.0));
        employeeList.add(new Employee(277, "Anuj Chettiar", 31, "Male", "Product Development", 2012, 35700.0));

        //Print all even numbers
//        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9);
//        List<Integer> filteredList = list.stream().filter(x -> x % 2 == 0).collect(Collectors.toList());
//        System.out.println(filteredList);

        //Find all strings that start with 'A' (case insensitive)
//        List<String> names = Arrays.asList("Alice", "Bob", "adam", "Amanda", "brian");
//        List<String> filteredName = names.stream().filter(x -> x.charAt(0) == 'A' || x.charAt(0) == 'a').collect(Collectors.toList());
//        System.out.println(filteredName);

        //Count the number of elements in the list greater than 10
//        List<Integer> numbers = Arrays.asList(5, 12, 18, 7, 3, 25);
//        long filteredNumbers = numbers.stream().filter(x -> x > 10).count();
//        System.out.println(filteredNumbers);

        //Find the maximum number in the list
//        List<Integer> nums = Arrays.asList(14, 28, 5, 19, 7);
//        Integer maxNumber = nums.stream().max((a, b) -> (a - b)).get();
//        System.out.println(maxNumber);

        //Remove duplicates from a list using Streams
//        List<Integer> nums = Arrays.asList(2, 3, 2, 4, 5, 3, 6);
//        List<Integer> duplicateNums = nums.stream().distinct().collect(Collectors.toList());
//        System.out.println(duplicateNums);

        //Square each number and collect into a new list
//        List<Integer> nums = Arrays.asList(1, 2, 3, 4);
//        List<Integer> squareNums = (List<Integer>) nums.stream().map(x -> x * x).collect(Collectors.toList());
//        System.out.println(squareNums);

        //Sort a list of strings alphabetically
//        List<String> fruits = Arrays.asList("Banana", "Apple", "Mango", "Grapes");
//        List<String> fruitList = fruits.stream().sorted().collect(Collectors.toList());
//        System.out.println(fruitList);

        //Find the first element in a list that starts with S
//        List<String> names = Arrays.asList("Tom", "Jerry", "Sam", "Sally", "Steve");
//        String startsWithS = names.stream().filter(x -> x.startsWith("S")).findFirst().get();
//        System.out.println(startsWithS);

        //Multiply all elements in the list and return the product
//        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9);
//        int product = list.stream().reduce(1,(a, b) -> (a * b));
//        System.out.println(product);

        //Find the second highest number in the list
//        List<Integer> nums = Arrays.asList(14, 28, 5, 19, 7);
//        List<Integer> secondHighest = nums.stream().sorted((a, b) -> (b - a)).distinct().collect(Collectors.toList());
//        if(secondHighest.size() >= 2) {
//            System.out.println(secondHighest.get(1));
//        }
//        else {
//            System.out.println("No second highest");
//        }

        //OR (alternate approach by using Optional

//        Optional<Integer> secondHighest = nums.stream().sorted((a, b) -> (b - a)).skip(1).findFirst();
//        System.out.println(secondHighest);

        //Check if all numbers are positive
//        List<Integer> nums = Arrays.asList(14, 28, 5, 19, 7, -2);
//        boolean positive = nums.stream().allMatch(x -> x > 0);
//        System.out.println(positive);

        //Count how many numbers are divisible by 3
//        List<Integer> nums = Arrays.asList(14, 28, 5, 19, 7, -2, 9);
//        Long divisibleByThree = nums.stream().filter(x -> x % 3 == 0).count();
//        System.out.println(divisibleByThree);

        //Sort names by length (shortest to longest)
//        List<String> names = Arrays.asList("Tom", "Jerry", "Sami", "Sallyyy", "Steve");
//        List<String> sortedNames = names.stream().sorted((a, b) -> (a.length() - b.length())).collect(Collectors.toList());
//        System.out.println(sortedNames);

        //Find the longest string in the list
//        List<String> names = Arrays.asList("Tom", "Jerry", "Sami", "Sallyyy", "Steve");
//        String longestName = String.valueOf(names.stream().sorted((a, b) -> (b.length() - a.length())).findFirst());
//        System.out.println(longestName);

        //Join strings with a hyphen (a-b-c)
//        List<String> words = Arrays.asList("apple", "banana", "cherry", "date");
//        String hyphen = words.stream().collect(Collectors.joining("-"));
//        System.out.println(hyphen);

        //Remove empty or blank strings from the list
//        List<String> words = Arrays.asList("apple", "", "banana", "  ", "cherry", null, "date");
//        List<String> emptyStrings = words.stream().filter(Objects::nonNull).filter(x -> !x.trim().isEmpty()).collect(Collectors.toList());
//        System.out.println(emptyStrings);

        //Count how many strings contain the letter e
//        List<String> words = Arrays.asList("apple", "banana", "cherry", "date");
//        Long countOfE = words.stream().filter(x -> x.contains("e")).count();
//        System.out.println(countOfE);

        //Check if any name starts with Z
//        List<String> words = Arrays.asList("apple", "banana", "cherry", "date", "Zoya");
//        boolean startsWithZ = words.stream().anyMatch(x -> x.startsWith("Z"));
//        System.out.println(startsWithZ);

        //Print the duplicate strings from the list
//        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "Alice", "Bob", "David", "Eve", "Frank", "Eve");
//        Set<String> setOfNames = new HashSet<>();
//        Set<String> duplicates = names.stream().filter(x -> !setOfNames.add(x)).collect(Collectors.toSet());
//        System.out.println(duplicates);

        //Create a map of strings and their length using streams
//        List<String> words = Arrays.asList("Java", "Python", "C++", "Go");
//        Map<String, Integer> mapOfStrings = words.stream().collect(Collectors.toMap(word -> word, word -> word.length()));
//        System.out.println(mapOfStrings);

        //Return the sum of squares of all odd numbers
//        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5);
//        Integer sumOfSquares = nums.stream().filter(x -> x % 2 != 0).map(x -> x * x).reduce(0, (a, b) -> a + b);
//        System.out.println(sumOfSquares);

        //Convert an array of strings representing numbers to integers and return the maximum number.
//        String[] values = {"3", "6", "2", "9"};
//        List<Integer> intList = Arrays.stream(values).map(Integer::parseInt).collect(Collectors.toList());
//        Integer maxNum = intList.stream().max((a, b) -> (a -b)).get();
//        System.out.println(maxNum);

        //Return a list containing strings with length greater than 3
//        List<String> words = Arrays.asList("Java", "Python", "C++", "Go");
//        List<String> lenWords = words.stream().filter(x -> x.length() >= 3).collect(Collectors.toList());
//        System.out.println(lenWords);

        //Find the frequency of each character in a string using Map and Stream
//        String word = "aabbccdde";
//        Map<Character, Long> frequency = word.chars().mapToObj(x -> (char)x).collect(Collectors.groupingBy(x -> x, Collectors.counting()));
//        System.out.println(frequency);


        //To check for anagram
//        String str1 = "silent";
//        String str2 = "listen";
//        String wordStr1 = str1.chars().sorted().mapToObj(x -> String.valueOf((char) x)).collect(Collectors.joining());
//        String wordStr2 = str2.chars().sorted().mapToObj(x -> String.valueOf((char) x)).collect(Collectors.joining());
//        if (wordStr1.equals(wordStr2)) {
//            System.out.println("Anagram");
//        } else {
//            System.out.println("Not Anagram");
//        }

        //Input: "aabbccdde"
        //Output: 2a2b2c2d1e
//        String word = "aabbccdde";
//        StringBuilder result = new StringBuilder();
//        int count = 1;
//        for(int i=1; i<word.length(); i++) {
//            if(word.charAt(i) == word.charAt(i - 1)) {
//                count++;
//            }
//            else {
//                result.append(count).append(word.charAt(i - 1));
//                count = 1;
//            }
//
//        }
//        result.append(count).append(word.charAt(word.length() - 1));
//        System.out.println(result.toString());

        //Palindrome string
//        String str = "Racecar";
//        String cleanedStr = str.replaceAll("//s", "").toLowerCase();
//        String str1 = "";
//        for(int i = cleanedStr.length()-1; i >= 0; i--) {
//            char s= cleanedStr.charAt(i);
//            str1 = s + str1;
//        }
//        if(cleanedStr.equals(str1)) {
//            System.out.println("true");
//        }else {
//            System.out.println("false");
//        }

        //Print the most frequent character in the string
//        Input: "abbbccccdde"
//        Output: "c"
//        String str = "abbbccccdde";
//        int max = 1;
//        int count = 1;
//        char maxChar = str.charAt(0);
//        for(int i = 1; i<str.length(); i++) {
//            if(str.charAt(i) == str.charAt(i - 1)) {
//                count++;
//            }
//            else {
//                if(count > max) {
//                    max = count;
//                    maxChar = str.charAt(i - 1);
//                }
//                count = 1;
//            }
//        }
//        if(count > max) {
//            max = count;
//            maxChar = str.charAt(str.length() - 1);
//        }
//        System.out.println(maxChar);

        //Find all the numbers in a string and return their sum.
        //Input: "a1b2c3d4"
        //Output: 10
//        String str = "a1b2c3d4";
//        int sum = 0;
//        for(int i=1; i<str.length(); i++) {
//            char ch = str.charAt(i);
//            if(Character.isDigit(ch)) {
//                sum += Character.getNumericValue(ch);
//            }
//        }
//        System.out.println(sum);


//        Implement a method to capitalize the first letter of each word in a string.
//        Input: "hello world"
//        Output: "Hello World"
//        String str = "hello world";
//        String[] input = str.split(" ");
//        String result = "";
//        for(String word : input) {
//            String firstLetter = word.substring(0, 1).toUpperCase();
//            String rest = word.substring(1);
//            result += firstLetter + rest + " ";
//        }
//        result.trim();
//        System.out.println(result);
//        String[] str1 = str.split(" ");
//        String str2 = Arrays.stream(str1).map(ch -> str.charAt(0)).collect(Collectors.joining());
//        System.out.println(str1);


        //To reverse a sentence
        //Input: "I am Rahul"
        //Output: "Rahul am I"
//        String str = "I am Rahul";
//        String[] word = str.split(" ");
//        String words = "";
//        for(int i= word.length - 1; i>=0; i--) {
//            words += word[i] + " ";
//        }
//        System.out.println(words);


        //Convert a list of strings to upper case
//        List<String> names = Arrays.asList("Tom", "Jerry", "Sami", "Sallyyy", "Steve");
//        List<String> capitals = names.stream().map(x -> x.toUpperCase()).collect(Collectors.toList());
//        System.out.println(capitals);

        //Count of words starting with a
//        List<String> words = Arrays.asList("apple", "banana", "apricot", "cherry");
//        Long wordsWithA = words.stream().filter(x -> x.startsWith("a")).count();
//        System.out.println(wordsWithA);


//        Join all strings in a list with a space or delimiter
//        Input: ["Java", "is", "awesome"]
//        Output: "Java-is-awesome"
//        List<String> words = Arrays.asList("Java", "is", "awesome");
//        String newWord = words.stream().collect(Collectors.joining("-"));
//        System.out.println(newWord);


//        Find the longest string in a list
//        Input: ["Java", "is", "awesome"]
//        Output: "awesome"
//        List<String> words = Arrays.asList("Java", "is", "awesome");
//        List<String> longestWord = words.stream().sorted((a, b) -> (b.length() - a.length())).collect(Collectors.toList());
//        String longest = longestWord.get(0);
//        System.out.println(longest);


//        Group strings by their first character
//        Input: ["apple", "banana", "apricot", "blueberry"]
//        Output: {a=[apple, apricot], b=[banana, blueberry]}
//        List<String> words = Arrays.asList("apple", "banana", "apricot", "blueberry");
//        Map<Character, List<String>> newList = words.stream().collect(Collectors.groupingBy(x -> x.charAt(0)));
//        System.out.println(newList);


//        Count frequency of each string in a list (use Collectors.groupingBy)
//        Input: ["apple", "banana", "apple"]
//        Output: {apple=2, banana=1}
//        List<String> words = Arrays.asList("apple", "banana", "apple");
//        Map<String, Long> frequency = words.stream().collect(Collectors.groupingBy(x -> x, Collectors.counting()));
//        System.out.println(frequency);


        //Remove duplicates from a list of strings and sort the strings alphabetically
//        List<String> names = Arrays.asList("John", "Alice", "Bob", "Alice", "John", "Eve");
//        List<String> sorting = names.stream().distinct().sorted().collect(Collectors.toList());
//        System.out.println(sorting);


        //Palindrom string check
//        String str = "Race car";
//        String cleaned = str.replaceAll("\\s","").toLowerCase();
//        String str1= "";
//        for(int i=cleaned.length()-1; i>=0; i--) {
//            char ch = cleaned.charAt(i);
//            str1 = str1 +ch;
//        }
//        if(cleaned.equals(str1)) {
//            System.out.println("true");
//        }
//        else {
//            System.out.println("false");
//        }


        //Reverse a string word by word
//        String str = "I am an employee";
//        String str1 = "";
//        String[] newWord = str.split(" ");
//        for(int i=newWord.length-1; i>=0; i--) {
//            String s = newWord[i];
//            str1 += s + " ";
//        }
//        System.out.println(str1);

        //Capitalize the first letter of each word
//        String word = "hello world";
//        String str1 = "";
//        String[] newWord = word.split(" ");
//        for(int i=0; i<newWord.length; i++) {
//            String s = newWord[i];
//            String firstLetter = s.substring(0,1).toUpperCase();
//            String rest = s.substring(1);
//            str1= str1 + firstLetter + rest + " ";
//        }
//        System.out.println(str1);


//        Compress consecutive repeating characters
//        Input: "aaabbbcc"
//        Output: "3a3b2c"
//        String str = "aaabbbcc";
//        StringBuilder str1 = new StringBuilder();
//        int count = 1;
//        for(int i=1; i<str.length(); i++) {
//            char ch = str.charAt(i);
//            if(str.charAt(i) == str.charAt(i-1)) {
//                count++;
//            }
//            else {
//                str1.append(count).append(str.charAt(i-1));
//                count = 1;
//            }
//        }
//        str1.append(count).append(str.charAt(str.length()-1));
//        System.out.println(str1.toString());


        //Find the most frequent character in the string
//        String str = "aaabbbcc";
//        String str1 = "";
//        int count = 1;
//        int max = 1;
//        char ch = str.charAt(0);
//        for(int i=1; i<str.length(); i++) {
//            if(str.charAt(i) == str.charAt(i-1)) {
//                count++;
//            }
//            else {
//                if(count > max) {
//                    max = count;
//                    ch = str.charAt(i-1);
//        } count = 1;
//        }
//        }
//        if(count > max) {
//            max = count;
//            ch = str.charAt(str.length()-1);
//        }
//        System.out.println(ch);


        //Count vowels and consonants in a string
//        String str = "abcdef";
//        int count = 0;
//        int count1 = 0;
//        for (int i=0; i<str.length(); i++) {
//            if(str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o' || str.charAt(i) == 'u') {
//                count++;
//            }
//            else {
//                count1++;
//            }
//        }
//        System.out.println("Vowels" + count);
//        System.out.println("Consonants" + count1);


//        Remove all digits from a string
//        Input: "a1b2c3"
//        Output: "abc"
//        String str = "a1b2c3";
//        String str1 = "";
//        for(int i=0; i<str.length()-1; i++) {
//            char ch = str.charAt(i);
//            if(Character.isDigit(ch)) {
//                continue;
//            }
//            str1 = str1 + ch;
//        }
//        System.out.println(str1);


        //To check if two strings are anagram
//        String str1 = "listen";
//        String str2 = "silent";
//        if(str1.length() != str2.length()) {
//            System.out.println("Not Anagram");
//        }
//
//        char[] ch1 = str1.toCharArray();
//        char[] ch2 = str2.toCharArray();
//
//        Arrays.sort(ch1);
//        Arrays.sort(ch2);
//
//        if(Arrays.equals(ch1, ch2)) {
//            System.out.println("Anagram");
//        }
//        else {
//            System.out.println("Not Anagram");
//        }


        //Return the first character that does not repeat anywhere in the string.
//        String str = "swiss";
//        for(int i=0; i<str.length(); i++) {
//            int count = 0;
//            char ch1 = str.charAt(i);   //s
//            for(int j=0; j<str.length(); j++) {
//                char ch2 = str.charAt(j);
//                if(ch1 == ch2) {
//                    count++;
//                }
//            }
//            if(count == 1) {
//                System.out.println(ch1);
//                break;
//            }
//
//        }

//        Find and return all characters that appear more than once.
//        String str = "programming";
//        Set<Character> characters = new HashSet<>();
//        for(int i=0; i<str.length(); i++) {
//            int count = 0;
//            char ch = str.charAt(i);
//            if(characters.contains(ch)) {
//                continue;
//            }
//            for(int j=0; j<str.length(); j++) {
//                if(ch == str.charAt(j)) {
//                    count++;
//                }
//            }
//            if(count > 1) {
//                System.out.println(ch);
//                characters.add(ch);
//
//            }
//        }

//        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6);
//        List<Integer> evenNumbers = nums.stream().filter(x -> x%2==0).collect(Collectors.toList());
//        System.out.println(evenNumbers);

//        List<Integer> nums = Arrays.asList(22, 3, 17, 99, 45);
//        Optional<Integer> maxNum = nums.stream().max((a, b) -> a-b);
//        Optional<Integer> minNum = nums.stream().min((a, b) -> a-b);
//        System.out.println("Max num " + maxNum);
//        System.out.println("Min num " + minNum);

//        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5);
//        Integer oddNum = nums.stream().filter(x -> x % 2 != 0).map(x -> x * x).reduce(0, (a, b) -> a + b);
//        System.out.println(oddNum);

//        List<Integer> nums = Arrays.asList(5, 1, 4, 2, 3);
//        List<Integer> desc = nums.stream().sorted((a, b) -> b - a).collect(Collectors.toList());
//        System.out.println(desc);

//        List<String> words = Arrays.asList("apple", "banana", "apple", "orange", "banana", "apple");
//        Map<String, Long> frequency = words.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(frequency);

        //Remove duplicates
//        int[] nums = {1, 2, 2, 3, 4, 4, 5};
//        int[] duplicates = Arrays.stream(nums).distinct().toArray();
//        System.out.println(Arrays.toString(duplicates));

        //Sort reverse order
//        int[] nums = {9, 5, 1, 4, 2};
//        int[] reverse = Arrays.stream(nums).boxed().sorted((a, b) -> b - a).mapToInt(Integer::intValue).toArray();
//        System.out.println(Arrays.toString(reverse));

        //Sum of even numbers
//        int[] nums = {10, 13, 15, 20, 8};
//        int even = Arrays.stream(nums).filter(x -> x % 2 == 0).reduce(0, (a, b) -> a + b);
//        System.out.println(even);

        //Count vowels
//        String str = "Stream API in Java";
//        Long vowels = str.toLowerCase().chars().filter(ch -> "aeiou".indexOf(ch) != -1).count();
//        System.out.println(vowels);

//        //First non repeating character
//        String str = "swiss";
//        String non = str.toLowerCase().chars()

        //Sort characters
//        String str = "banana";
//        String sorted = str.toLowerCase().chars().mapToObj(ch -> String.valueOf((char) ch)).sorted().collect(Collectors.joining());
//        System.out.println(sorted);

        //Reverse String
//        String str = "developer";
////        String reverse = new StringBuilder(str.chars().mapToObj(ch -> String.valueOf((char) ch)).collect(Collectors.joining())).reverse().toString();
////        System.out.println(reverse);
//        //OR
//        String reverse = new StringBuilder(str).reverse().toString();
//        System.out.println(reverse);

        //Character frequency
//        String str = "success";
//        Map<String, Long> frequency = str.chars().mapToObj(ch -> String.valueOf((char) ch)).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(frequency);

        //Sum of digits
//        int num = 5231;
//        int sum = String.valueOf(num).chars().map(Character::getNumericValue).sum();
//        System.out.println(sum);

        //Check if palindrome
//        int num = 1221;
//        String reverse = new StringBuilder(num).reverse().toString();
//        String palindrome = String.valueOf(num).chars().map().filter(reverse.equals(num)).toString();

//        String[] votes = {"john", "johnny", "jackie", "johnny", "john", "jackie", "jamie", "jamie",
//                "john", "johnny", "jamie", "johnny", "john"};
//        Map<String, Long> numberOfVotes = Arrays.stream(votes).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
//        System.out.println(numberOfVotes);
//        long maxVotes = numberOfVotes.values().stream().max(Long::compare).get();
//        System.out.println(maxVotes);
//        String nominee = numberOfVotes.entrySet().stream().filter(entry -> entry.getValue() == maxVotes).map(Map.Entry::getKey).sorted().findFirst().orElse("No winner");
//        System.out.println(nominee);

        //Most frequent character
//        String str = "programming";
//        Map<String, Long> frequent = str.chars().mapToObj(ch -> String.valueOf((char) ch)).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new , Collectors.counting()));
//        System.out.println(frequent);
//        long maxValue = frequent.values().stream().max(Long::compare).get();
//        System.out.println(maxValue);
//        String frequentCharacter = frequent.entrySet().stream().filter(entry -> entry.getValue() == maxValue).map(Map.Entry::getKey).sorted().findFirst().orElse("Invalid entry");
//        System.out.println(frequentCharacter);


//        Input:  "programming"
//        Output: "1p2r1o2g1a2m1i1n"
//        String str = "programming";
//        Map<String, Long> newWord = str.chars().mapToObj(ch -> String.valueOf((char) ch)).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
//        System.out.println(newWord);
//        StringBuilder result = new StringBuilder();
//        for(Map.Entry<String, Long> entry : newWord.entrySet()) {
//            result.append(entry.getValue()).append(entry.getKey());
//        }
//        System.out.println(result.toString());


        //Sort and remove duplicates
//        int[] nums = {4, 3, 6, 3, 7, 4, 9};
//        int[] newList = Arrays.stream(nums).distinct().sorted().toArray();
//        System.out.println(Arrays.toString(newList));

        //Find first repeating character
//        String str = "interview";
//        Map<String, Long> newString = str.chars().mapToObj(ch -> String.valueOf((char) ch)).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
//        System.out.println(newString);
////        Long maxValue = newString.values().stream().max(Long::compare).get();
//        Optional<String> firstRepeating = newString.entrySet().stream().filter(entry -> entry.getValue() > 1).map(Map.Entry::getKey).findFirst();
//        System.out.println(firstRepeating);
//        if(firstRepeating.isPresent()) {
//            System.out.println(firstRepeating.get());
//        }
//        else {
//            System.out.println("No repeating characters");
//        }


        //Group words by first letter
//        List<String> words = Arrays.asList("apple", "banana", "apricot", "blueberry", "cherry");
//        Map<Character, List<String>> newList = words.stream().collect(Collectors.groupingBy(x -> x.charAt(0)));
//        System.out.println(newList);

        //Count how many numbers are even and how many are odd
//        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
//        Long even = numbers.stream().filter(x -> x % 2 == 0).count();
//        Long odd = numbers.stream().filter(x -> x % 2 != 0).count();
//        System.out.println("Count of even " + even + " Count of Odd " + odd) ;

        //Find numbers with unique digits
//        List<Integer> numbers = Arrays.asList(123, 121, 456, 787);
//        List<Integer> unique = numbers.stream().filter(Main::h)
//        System.out.println(unique);

        //Find palindrome strings
//        List<String> words = Arrays.asList("level", "apple", "radar", "banana");
//        List<String> palindrome = words.stream().filter(x -> x.equals(new StringBuilder(x).reverse().toString())).collect(Collectors.toList());
//        System.out.println(palindrome);

        //Find the frequency of each word
//        String sentence = "apple banana apple orange banana apple";
//        Map<String, Long> frequency = Arrays.asList(sentence.split(" ")).stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(frequency);

        //Average of squares of even numbers
//        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
//        OptionalDouble averageNumber = numbers.stream().filter(x -> x % 2 == 0).mapToInt(x -> x * x).average();
//        if(averageNumber.isPresent()) {
//            System.out.println(averageNumber);
//        }
//        else {
//            System.out.println("Invalid");
//        }

        //Find all anagrams in the list
//        List<String> words = Arrays.asList("listen", "silent", "enlist", "rat", "tar", "art", "elbow", "below");
//        List<String> anagrams = words.stream().map(ch -> String.valueOf((char) ch)).collect(Collectors.toList());

        //Separate even and odd numbers from a list
//        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
//        List<Integer> listOfEvens = numbers.stream().filter(x -> x%2 == 0).collect(Collectors.toList());
//        List<Integer> listOfOdds = numbers.stream().filter(x -> x%2 != 0).collect(Collectors.toList());
//        System.out.println("Even " + listOfEvens);
//        System.out.println("Odd " + listOfOdds);

//        String str = "aaaaaeeeffffffffffnnfffffffnnnnnnnneeeeeekkkkkkkkkkkk";
//        Map<String, Long> newStr = str.chars().mapToObj(ch -> String.valueOf((char) ch)).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
//        StringBuilder result = new StringBuilder();
//        for(Map.Entry<String, Long> entry : newStr.entrySet()) {
//            result.append(entry.getValue()).append(entry.getKey());
//        }
//        System.out.println(result);

//        List<Employee> employeeList = Arrays.asList(new Employee(1, "Rahul", "IT"),
//                new Employee(2, "Ramesh", "HR"), new Employee(3, "Rosesh", "Development"));
//
//        Map<Long, Employee> employee = employeeList.stream().collect(Collectors.toMap(Employee::getId, Function.identity()));
////        System.out.println(employee);
//        Map<Long, Employee> employeeSorted = employeeList.stream().distinct().sorted(Comparator.comparing(Employee::getId).thenComparing(Employee::getName)).collect(Collectors.toMap(Employee::getId, Function.identity(), (e1, e2) -> e1, LinkedHashMap::new));
//        System.out.println(employeeSorted);

//        String[] votes = {"john", "johnny", "jackie", "johnny", "john", "jackie", "jamie", "jamie",
//                "john", "johnny", "jamie", "johnny", "john"};
//        Map<String, Long> countOfVotes = Arrays.asList(votes).stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(countOfVotes);
//        Long maxVotes = countOfVotes.values().stream().max(Long::compare).get();
//        System.out.println(maxVotes);
//        String winner = countOfVotes.entrySet().stream().filter(x -> x.getValue() == maxVotes).map(Map.Entry::getKey).sorted().findFirst().orElse("No winner");
//        System.out.println(winner);

//        List<Employee> employeeList = Arrays.asList(new Employee(1, "Rahul", "IT", 90000), new Employee(2, "Ranjan", "IT", 80000), new Employee(3, "Palash", "HR", 100000), new Employee(4, "Krishna", "Development", 30000),
//                new Employee(5, "Ramesh", "HR", 85000), new Employee(6, "Rosesh", "Development", 70000));
//        Map<String, Optional<Employee>> listOfEmployees = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.maxBy(Comparator.comparing(Employee::getSalary))));
//        System.out.println(listOfEmployees);


//        find the highest length of string in given list and should write this code only using -> function
//        List<String> names = Arrays.asList("Rahul", "Anjali", "Krishna", "Rohit", "Sneha");
//        String longestName = names.stream().sorted((a, b) -> b.length() - a.length()).findFirst().orElse("Empty list");
//        System.out.println(longestName);

        //Sum of squares of even numbers
//        String[] values = {"1", "2", "3", "4", "7", "10"};
//        Integer sumOfSquares = Arrays.stream(values).map(Integer::parseInt).filter(x -> x % 2 == 0).map(x -> x * x).reduce(0, (a, b) -> a + b);
//        System.out.println(sumOfSquares);


        //Find the word with the most frequency, print the smallest in case of a tie
//        List<String> words = Arrays.asList("apple", "banana", "apple", "cherry", "banana", "apple");
//        Map<String, Long> wordList = words.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(wordList);
//        Long maxNumber = wordList.values().stream().max(Long::compare).get();
//        String frequency = wordList.entrySet().stream().filter(x -> x.getValue() == maxNumber).map(Map.Entry::getKey).sorted().findFirst().orElse("Empty list");
//        System.out.println(frequency);

        //First non repeating character
//        String input = "aabbcddeffg";
//        Map<Character, Long> mapNum = input.chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
//        System.out.println(mapNum);
//        String letter = String.valueOf(mapNum.entrySet().stream().filter(x -> x.getValue() == 1).map(Map.Entry::getKey).sorted().findFirst());
//        System.out.println(letter);

        //Find duplicate elements in the list
//        List<String> names = Arrays.asList("Alice", "Bob", "Alice", "Charlie", "Bob");
//        Map<String, Long> duplicates = names.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(duplicates);
//        List<String> duplicateNames = duplicates.entrySet().stream().filter(x -> x.getValue() > 1).map(Map.Entry::getKey).sorted().collect(Collectors.toList());
//        System.out.println(duplicateNames);

        //Highest salary employee by Department
//        List<Employee> employeeList = Arrays.asList(
//                new Employee(1,"Rahul", "IT", 90000),
//                new Employee(2,"Anjali", "IT", 85000),
//                new Employee(3,"Sneha", "HR", 75000),
//                new Employee(4,"Rohit", "HR", 80000)
//        );
//        Map<String, Optional<Employee>> department = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.maxBy(Comparator.comparing(Employee::getSalary))));
//        System.out.println(department);

        //Group words by their length
//        List<String> words = Arrays.asList("hi", "hello", "cat", "world", "a", "sun");
//        Map<Integer, List<String>> length = words.stream().sorted().collect(Collectors.groupingBy(x -> x.length()));
//        System.out.println(length);

        //Sort employees by salary descending, then name
//        List<Employee> employees = Arrays.asList(
//                new Employee(1, "John","IT", 90000),
//                new Employee(2, "Alice","IT", 100000),
//                new Employee(3, "Bob","HR", 90000)
//        );
//        List<Employee> employeeList = employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed().thenComparing(Employee::getName)).collect(Collectors.toList());
//        System.out.println(employeeList);

        //Count of vowels in a list of strings
//        List<String> words = Arrays.asList("hello", "world", "java");
//        Map<String, Long> vowels = words.stream()
//                .collect(Collectors.toMap(
//                        word -> word,
//                        word -> word.toLowerCase().chars()
//                                .mapToObj(c -> (char) c)
//                                .filter(ch -> "aeiou".indexOf(ch) != -1)
//                                .count(),
//                        (v1, v2) -> v1,
//                        LinkedHashMap::new
//                ));
//        System.out.println(vowels);

        //Word frequency from a sentence
//        String sentence = "apple banana apple cherry banana apple";
//        Map<String, Long> frequency = Arrays.asList(sentence.split(" ")).stream().collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
//        System.out.println(frequency);

//        String str = "success";
//        Map<Character, Long> str1 = str.chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
//        System.out.println(str1);


        //Most repeated character in each word
//        List<String> words = Arrays.asList("success", "banana", "hello");


        //Q1
        //Retain only common elements in both lists
//        List<Integer> firstList = Arrays.asList(1, 4, 6, 8, 10);
//        List<Integer> secondList = Arrays.asList(2, 4, 5, 7, 10);
//        List<Integer> thirdList = new ArrayList<>(firstList);
//        thirdList.addAll(secondList);
//        System.out.println(thirdList);
//        Map<Integer, Long> commonNumbers = thirdList.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(commonNumbers);
//        List<Integer> finalList = commonNumbers.entrySet().stream().filter(x -> x.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toList());
//        System.out.println(finalList);
//
//        //Q2
//        //Sum of squares of odd numbers
//        String[] values = {"1", "2", "3", "4", "7", "10"};
//        Integer sum = Arrays.stream(values).map(Integer::parseInt).filter(x -> x % 2 != 0).map(x -> x * x).reduce(0, (a, b) -> (a + b));
//        System.out.println(sum);
//
//        //Q3
//        List<Integer> firstList = Arrays.asList(1, 4, 6, 8, 10);
//        List<Integer> secondList = Arrays.asList(2, 4, 5, 7, 10);
//        List<Integer> thirdList = Arrays.asList(12, 4, 5, 17, 100);
//        List<Integer> fourthList = Arrays.asList(120, 400, 50, 17, 1000);
//
//        List<List<Integer>> commonList = new ArrayList<>();
//        commonList.add(firstList);
//        commonList.add(secondList);
//        commonList.add(thirdList);
//        commonList.add(fourthList);
//        List<Integer> newList = commonList.stream().flatMap(List::stream).collect(Collectors.toList());
//        System.out.println(newList);
//        //Greatest value among the list
//        Integer greatestNumber = newList.stream().sorted((a, b) -> b - a).findFirst().get();
//        System.out.println(greatestNumber);
//        //Least value among the list
//        Integer leastNumber = newList.stream().sorted().findFirst().get();
//        System.out.println(leastNumber);

//        int[] a = {7, 9};
//        int k = 3;
//        int n = a.length;
//        List<Integer> newList = Arrays.stream(a).boxed().collect(Collectors.toList());
//////        Q1
//        List<Integer> clockwiseList = Stream.concat(newList.subList(k - n, n).stream(), newList.subList(0, k - n).stream()).collect(Collectors.toList());
//        clockwiseList.forEach(x -> System.out.print(x + " "));
////        Q2
//        List<Integer> antiClockwiseList = Stream.concat(newList.subList(k, n).stream(), newList.subList(0, k).stream()).collect(Collectors.toList());
//        antiClockwiseList.forEach(y -> System.out.print(y + " "));

        //anticlockwise using conventional looping
//        int[] rotated = new int[n];
//        for(int i=k; i<n-k; i++) {
//            rotated[i] = a[n - k + i];
//        }
//        for(int i=0; i<k; i++){
//            rotated[i] = a[i];
//        }
//        for (int num : rotated) {
//            System.out.println(num);
//        }

        //List of numbers whose sum is 11
//        List<Integer> list = Arrays.asList(1, 2, 4, 7, 9);
//        List<Integer> newList = new ArrayList<>();
//        for(int i=0; i< list.size(); i++) {
//            for(int j=i+1; j< list.size(); j++) {
//                if(list.get(i) + list.get(j) == 11) {
//                    newList.add(list.get(i));
//                    newList.add(list.get(j));
//                }
//            }
//        }
//        System.out.println(newList);

        //Merge unsorted arrays
//        int[] arr1 = {1, 3, 5};
//        int[] arr2 = {2, 4, 6};
//        List<Integer> list1 = Arrays.stream(arr1).boxed().collect(Collectors.toList());
//        List<Integer> list2 = Arrays.stream(arr2).boxed().collect(Collectors.toList());
//        List<Integer> newList = Stream.concat(list1.stream(), list2.stream()).sorted().collect(Collectors.toList());
//        System.out.println(newList);

        //Find element occuring odd number of times
//        int[] arr = {1, 2, 3, 2, 3, 1, 3};
//        Map<Integer, Long> arrList = Arrays.stream(arr).boxed().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(arrList);
//        List<Integer> oddTimes = arrList.entrySet().stream().filter(x -> x.getValue() % 2 != 0).map(Map.Entry::getKey).collect(Collectors.toList());
//        System.out.println(oddTimes);

        //Find second maximum element in an array
//        int[] arr = {5, 3, 9, 7, 9, 2};
//        Integer arrList = Arrays.stream(arr).boxed().distinct().sorted((a, b) -> b - a).skip(1).findAny().get();
//        System.out.println(arrList);

        //Move all zeroes to end while maintaining order
//        Input: {1, 0, 2, 0, 3, 4}
//        Output: {1, 2, 3, 4, 0, 0}
//        int[] arr = {1, 0, 2, 0, 3, 4};
//        List<Integer> arr1 = Arrays.stream(arr).boxed().sorted().collect(Collectors.toList());
//        System.out.println(arr1);
//        List<Integer> firstList = arr1.stream().skip(2).collect(Collectors.toList());
//        System.out.println(firstList);
//        List<Integer> secondList = arr1.stream().limit(2).collect(Collectors.toList());
//        System.out.println(secondList);
//        List<Integer> newList = Stream.concat(firstList.stream(), secondList.stream()).collect(Collectors.toList());
//        System.out.println(newList);

//        String str = "javastream";
//        Map<Character, Long> firstNonRepeating = str.chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
//        Character firstNonRepeatingCharacter = firstNonRepeating.entrySet().stream().filter(x -> x.getValue() == 1).map(Map.Entry::getKey).findFirst().get();
//        System.out.println(firstNonRepeatingCharacter);

//        String[] arr = {"1","3","2","4","5"};
//        Integer[] arr1 = Arrays.stream(arr).boxed().toArray(Integer[]::new);
//        Collections.reverse(Arrays.asList(arr1));
//        System.out.println(Arrays.toString(arr1));

//        String[] reverseArray = IntStream.range(0, arr.length).mapToObj(i -> arr[arr.length - 1 - i]).toArray(String[]::new);
//        System.out.println(Arrays.toString(reverseArray)); //Same approach for array of integer as well, just replace String[] with Integer[]

        //Frequency of each character in a string
//        String inputString = "Java Concept Of The Day";
//        Map<Character, Long> frequency = inputString.chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
//        System.out.println(frequency);

        //Frequency of each element
//        List<String> stationeryList = Arrays.asList("Pen", "Eraser", "Note Book", "Pen", "Pencil", "Stapler", "Note Book", "Pencil");
//        Map<String, Long> frequency = stationeryList.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(frequency);

        //Sort the list in reverse order
//        List<Double> decimalList = Arrays.asList(12.45, 23.58, 17.13, 42.89, 33.78, 71.85, 56.98, 21.12);
//        List<Double> reverseDecimal = decimalList.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
//        System.out.println(reverseDecimal);

        //Given a list of strings, join the strings with ‘[‘ as prefix, ‘]’ as suffix and ‘,’ as delimiter?
//        List<String> listOfStrings = Arrays.asList("Facebook", "Twitter", "YouTube", "WhatsApp", "LinkedIn");
//        String joining = listOfStrings.stream().collect(Collectors.joining(",","[","]"));
//        System.out.println(joining);

        //Print the numbers that are multiples of 5
//        List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
//        List<Integer> multiplesOf5 = listOfIntegers.stream().filter(x -> x % 5 == 0).collect(Collectors.toList());
//        System.out.println(multiplesOf5);

        //Find the max and min number
//        List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
//        Integer minNum = listOfIntegers.stream().sorted().findFirst().get();
//        Integer maxNum = listOfIntegers.stream().sorted((a, b) -> b - a).findFirst().get();
//        System.out.println("Max " + maxNum + " Min " + minNum);

        //Merge two unsorted arrays into single sorted array
//        int[] a = new int[] {4, 2, 7, 1};
//        int[] b = new int[] {8, 3, 9, 5};
//        int[] combined = IntStream.concat(Arrays.stream(a), Arrays.stream(b)).sorted().toArray();
//        System.out.println(Arrays.toString(combined));

        //Three maximum and three minimum numbers
//        List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
//        List<Integer> minNum = listOfIntegers.stream().sorted().limit(3).collect(Collectors.toList());
//        List<Integer> maxNum = listOfIntegers.stream().sorted((a, b) -> b - a).limit(3).collect(Collectors.toList());
//        System.out.println("Min " + minNum + " Max " + maxNum);

        //Check if two strings are anagram
//        String s1 = "RaceCar";
//        String s2 = "CarRace";
//        String str1 = s1.chars().mapToObj(ch -> String.valueOf(ch)).sorted().collect(Collectors.joining());
//        String str2 = s2.chars().mapToObj(ch1 -> String.valueOf(ch1)).sorted().collect(Collectors.joining());
//        if(str1.equals(str2)){
//            System.out.println("Anagram");
//        } else {
//            System.out.println("Not Anagram");
//        }

        //Sum of all digits of a number
//        int n = 15623;
//        int sum = 0;
//        for(int i=n; i>0; i/=10) {
//            int mod = i%10;
//            sum = sum + mod;
//        }
//        System.out.println(sum);

//        Integer sum = Stream.of(String.valueOf(n).split("")).collect(Collectors.summingInt(Integer::parseInt));
//        System.out.println(sum);

        //Sort according to increasing order of length
//        List<String> listOfStrings = Arrays.asList("Java", "Python", "C#", "HTML", "Kotlin", "C++", "COBOL", "C");
//        List<String> list = listOfStrings.stream().sorted(Comparator.comparing(String::length)).collect(Collectors.toList());
//        System.out.println(list);

        //Find sum and avg of all elements
//        int[] a = new int[] {45, 12, 56, 15, 24, 75, 31, 89};
////        Integer sum = Arrays.stream(a).sum();
////        System.out.println(sum);
//        Double avg = Arrays.stream(a).average().getAsDouble();
//        System.out.println(avg);

        //Common elements between two arrays
//        List<Integer> list1 = Arrays.asList(71, 21, 34, 89, 56, 28);
//        List<Integer> list2 = Arrays.asList(12, 56, 17, 21, 94, 34);
//        List<Integer> combined = Stream.concat(list1.stream().distinct(), list2.stream().distinct()).collect(Collectors.toList());
//        Map<Integer, Long> grouping = combined.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(grouping);
//        List<Integer> common = grouping.entrySet().stream().filter(x -> x.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toList());
//        System.out.println(common);

        //Reverse each word of a string
//        String str = "Java Concept Of The Day";
////        StringBuilder strNew = new StringBuilder(str).reverse();
////        System.out.println(strNew);
//        String str1 = Arrays.stream(str.split(" ")).map(x -> new StringBuilder(x).reverse().toString()).collect(Collectors.joining(" "));
//        System.out.println(str1);

        //Find sum of first 10 natural numbers
//        Integer sum = IntStream.range(1, 11).sum();
//        System.out.println(sum);

        //Reverse an integer array
//        int[] array = new int[] {5, 1, 7, 3, 9, 6};
//        Integer[] reverseArray = IntStream.range(0, array.length).mapToObj(i -> array[array.length - 1 - i]).toArray(Integer[]::new);
//        System.out.println(Arrays.toString(reverseArray));

        //Print first 10 even numbers
//        IntStream.range(0, 10).filter(x -> x % 2 == 0).forEach(System.out::println);

        //Find the most repeated elements in the array
//        List<String> listOfStrings = Arrays.asList("Pen", "Eraser", "Pencil", "Note Book", "Pen", "Pencil", "Pen", "Note Book", "Pencil");
//        Map<String, Long> grouping = listOfStrings.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(grouping);
//        Long maxValue = grouping.values().stream().max(Long::compare).get();
//        String frequent = grouping.entrySet().stream().filter(x -> x.getValue() == maxValue).map(Map.Entry::getKey).collect(Collectors.joining(", "));
//        System.out.println(frequent);

        //Check for Palindrome
//        String str = "ROTATOR";
//        String palindrome = new StringBuilder(str).reverse().toString();
//        System.out.println(palindrome);
//        if(str.equals(palindrome)){
//            System.out.println("Palindrome");
//        } else {
//            System.out.println("Not Palindrome");
//        }

        //Find the strings which start with a number
//        List<String> listOfStrings = Arrays.asList("One", "2wo", "3hree", "Four", "5ive", "Six");
//        List<String> number = listOfStrings.stream().filter(x -> Character.isDigit(x.charAt(0))).collect(Collectors.toList());
//        System.out.println(number);

        //Duplicate characters in a string
//        String inputString = "Java Concept Of The Day";
//        Map<Character, Long> grouping = inputString.toLowerCase().chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(grouping);
//        grouping.entrySet().stream().filter(x -> x.getValue() > 1).map(Map.Entry::getKey).forEach(System.out::println);

        //First repeated character in a string
//        String inputString = "Java Concept Of The Day";
//        Map<Character, Long> grouping = inputString.toLowerCase().chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
//        System.out.println(grouping);
//        Character repeated = grouping.entrySet().stream().filter(x -> x.getValue() > 1).map(Map.Entry::getKey).findFirst().get();
//        System.out.println(repeated);

        //Print last element of an array
//        List<String> listOfStrings = Arrays.asList("One", "Two", "Three", "Four", "Five", "Six");
//        String lastElement = listOfStrings.stream().skip(listOfStrings.size()-1).findFirst().get();
//        System.out.println(lastElement);

        //Display the distinct numbers without using Java8 and Map, removing the repeated numbers
//        int[] array = new int[] {5, 1, 5, 7, 3, 9, 1, 6, 7};
//        int n = array.length;
//        for(int i=0; i<n; i++) {
//            int count=0;
//            for(int j=0; j<n; j++) {
//                if(array[i] == array[j]) {
//                    count++;
//                }
//            }
//            if(count == 1) {
//                System.out.println(array[i]);
//            }
//        }

          //Display the distinct numbers without using Java8 and Map, including the repeated numbers
//        int[] array = new int[] {5, 1, 5, 7, 3, 9, 1, 6, 7};
//        int n = array.length;
//        for(int i=0; i<n; i++) {
//            boolean duplicateNumber = false;
//            for(int j=0; j<i; j++) {
//                if(array[i] == array[j]) {
//                    duplicateNumber = true;
//                    break;
//                }
//            }
//            if(!duplicateNumber) {
//                System.out.println(array[i]);
//            }
//        }



        //--------------------------------SCENARIO BASED QUESTIONS--------------------------------------


        //Male and female employees
//        Map<String, Long> maleFemaleGrouping = employeeList.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
//        System.out.println(maleFemaleGrouping);

        //Names of all departments
//        List<String> allDepartments = employeeList.stream().map(Employee::getDepartment).distinct().collect(Collectors.toList());
//        System.out.println(allDepartments);

        //Average age of male and female employees
//        Map<String, Double> averageAge = employeeList.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingDouble(Employee::getAge)));
//        System.out.println(averageAge);

        //Details of highest paid employee
//        Optional<Employee> highestPaidEmployee = employeeList.stream().collect(Collectors.maxBy(Comparator.comparing(Employee::getSalary)));
//        System.out.println(highestPaidEmployee);
//        Employee highestPaidEmployeeName = highestPaidEmployee.get();
//        System.out.println(highestPaidEmployeeName.getName());

        //Names of all employees who have joined after 2015
//        List<String> employees = employeeList.stream().filter(x -> x.yearOfJoining > 2015).map(Employee::getName).collect(Collectors.toList());
//        System.out.println(employees);

        //Number of employees in each department
//        Map<String, Long> employeesInDepartment = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
//        System.out.println(employeesInDepartment);

        //Average salary of each department
//        Map<String, Double> averageSalary = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
//        System.out.println(averageSalary);

        //Get the details of youngest male employee in Product Development department
//        Optional<Employee> youngestMale = employeeList.stream().filter(x -> x.getGender() == "Male" && x.getDepartment() == "Product Development").min(Comparator.comparing(Employee::getAge));
//        System.out.println(youngestMale);

        //Most working experience employee
//        Optional<Employee> mostExperienced = employeeList.stream().min(Comparator.comparing(Employee::getYearOfJoining));
//        System.out.println(mostExperienced);

        //Males and Females in Sales and Marketing team
//        Map<String, Long> dividedGenders = employeeList.stream().filter(x -> x.getDepartment() == "Sales And Marketing").collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
//        System.out.println(dividedGenders);

        //Average salary of male and female employees
//        Map<String, Double> averageSalary = employeeList.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingDouble(Employee::getSalary)));
//        System.out.println(averageSalary);

        //Names of all employees in each department
//        Map<String, List<Employee>> employeesByDeparment = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment));
//        System.out.println(employeesByDeparment);
//        Map<String, List<String>> names = employeesByDeparment.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, entry -> entry.getValue().stream().map(Employee::getName).collect(Collectors.toList())));
//        System.out.println(names);

        //Total salary and average salary in the whole organization
//        Double totalSalary = employeeList.stream().collect(Collectors.summingDouble(Employee::getSalary));
//        System.out.println(totalSalary);
//        Double averageSalary = employeeList.stream().collect(Collectors.averagingDouble(Employee::getSalary));
//        System.out.println(averageSalary);

        //Separate employees younger or equal to 25 years of age and employees older than 25 years of age
//        Map<String, List<Employee>> employees = employeeList.stream().collect(Collectors.groupingBy(entry -> entry.getAge() <=25 ? "Younger than 25" : "Older than 25"));
//        System.out.println(employees);
//        Map<String, List<String>> employeesByAge = employees.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, entry -> entry.getValue().stream().map(Employee::getName).collect(Collectors.toList())));
//        System.out.println(employeesByAge);

        //Longest string in a list of strings
//        List<String> strings = Arrays.asList("apple", "banana", "cherry", "date", "grapefruit");
//        List<String> longestString = strings.stream().sorted((a, b) -> b.length() - a.length()).limit(1).collect(Collectors.toList());
//        System.out.println(longestString);

        //Find the frequency of each word
//        List<String> words = Arrays.asList("apple", "banana", "apple", "cherry", "banana", "apple");
//        Map<String, Long> frequency = words.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(frequency);

        //convert to uppercase
//       List<String> list = Arrays.asList("apple", "banana", "cherry");
//       List<String> uppercaseList = list.stream().map(x -> x.toUpperCase()).collect(Collectors.toList());
//        System.out.println(uppercaseList);

        //Get a list of all characters from the list
//        List<String> list = Arrays.asList("java", "stream");
//        Map<Character, Long> lettersCount = String.valueOf(list).chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
//        System.out.println(lettersCount);
//        List<Character> characters = lettersCount.entrySet().stream().filter(x -> x.getKey() != '[' && x.getKey() != ']' && x.getKey() != ' ' && x.getKey() != ',').map(Map.Entry::getKey).collect(Collectors.toList());
//        System.out.println(characters);

        //Find max value in a list
//        List<Integer> list = Arrays.asList(10, 20, 5, 100, 1);
//        Integer maxValue = list.stream().sorted((a, b) -> b-a).findFirst().get();
//        System.out.println(maxValue);

        //Count the number of strings with length greater than 3
//        List<String> list = Arrays.asList("hi", "java", "code", "a");
//        Long listOfStrings = list.stream().filter(x -> x.length() > 3).count();
//        System.out.println(listOfStrings);

        //Reverse the list
//        List<String> list = Arrays.asList("hi", "java", "code", "a");
//        List<String> reverseList = IntStream.range(0, list.size()).mapToObj(i -> list.get(list.size() - 1 - i)).collect(Collectors.toList());
//        System.out.println(reverseList);
//        //OR
//        Collections.reverse(list);
//        System.out.println(list);

        //Sort the list of strings in reverse order
//        List<String> list = Arrays.asList("hi", "java", "code", "a");
//        List<String> reverseOrder = list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
//        System.out.println(reverseOrder);

        //Group Employees by department
//        Map<String, List<Employee>> department = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment));
//        System.out.println(department);

        //Sort list of employees by salary in descending order
//        List<Employee> salaryDescending = employeeList.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).collect(Collectors.toList());
//        System.out.println(salaryDescending);

        //Find duplicate elements in a list
//        List<Integer> list = Arrays.asList(1, 2, 3, 2, 3, 4);
//        Map<Integer, Long> counts = list.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(counts);
//        List<Integer> duplicates = counts.entrySet().stream().filter(x -> x.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toList());
//        System.out.println(duplicates);

        //Divide the even and odd numbers
//        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
//        Map<Boolean, List<Integer>> division = numbers.stream().collect(Collectors.partitioningBy(x -> x % 2 == 0));
//        System.out.println(division);

        //Sort a list of employees by salary descending
//        List<Employee> descendingSalary = employeeList.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).collect(Collectors.toList());
//        System.out.println(descendingSalary);

        //Find the employee with the highest salary in each department
//        Map<String, Optional<Employee>> department = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.maxBy(Comparator.comparing(Employee::getSalary))));
//        System.out.println(department);

        //Join strings with delimiter
//        List<String> strings = Arrays.asList("apple", "banana", "orange");
//        String delimiter = strings.stream().collect(Collectors.joining(","));
//        System.out.println(delimiter);

        //Get summary statistics (count, sum, min, max, average) from a list
//        List<Integer> listOfNumbers = Arrays.asList(1, 2, 3, 4, 5);
//        Long countOfNums = listOfNumbers.stream().count();
//        Integer sum = listOfNumbers.stream().reduce(0, (a, b) -> a+b);
//        Integer minimum = listOfNumbers.stream().sorted().findFirst().get();
//        Integer maximum = listOfNumbers.stream().sorted((a, b) -> b - a).findFirst().get();
//        Double averageNum = listOfNumbers.stream().mapToInt(x -> x).average().getAsDouble();
//        System.out.println("count = " + countOfNums + " sum = " + sum + " min = " + minimum + " average = " + averageNum + " max = " + maximum);

        //Remove duplicate characters from a string while preserving order
//        String str = "programming";
//        Map<Character, Long> counts = str.chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
//        System.out.println(counts);
//        String newStr = counts.entrySet().stream().filter(x -> x.getValue() == 1).map(entry -> String.valueOf(entry.getKey())).collect(Collectors.joining());
//        System.out.println(newStr);

        //Find the first non-repeating character in a string
//        String str = "swiss";
//        Map<Character, Long> counting = str.chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
//        System.out.println(counting);
//        Character nonRepeating = counting.entrySet().stream().filter(x -> x.getValue() == 1).map(Map.Entry::getKey).findFirst().get();
//        System.out.println(nonRepeating);

        //Group words by their starting character
//        List<String> list = Arrays.asList("apple", "banana", "avocado", "blueberry", "apricot");
//        Map<Character, List<String>> startingChar = list.stream().collect(Collectors.groupingBy(x -> x.charAt(0)));
//        System.out.println(startingChar);

        //Filter strings with length > 3 and convert to uppercase
//        List<String> str = Arrays.asList("hi", "hello", "bye", "good");
//        List<String> newStr = str.stream().filter(x -> x.length() > 3).map(x -> x.toUpperCase()).collect(Collectors.toList());
//        System.out.println(newStr);

        //Find the longest string from a list
//        List<String> str = Arrays.asList("apple", "banana", "fig", "blueberry");
//        String longest = str.stream().max(Comparator.comparing(x -> x.length())).get();
//        System.out.println(longest);

        //Find the second highest salary from a list of employees
//        Optional<Employee> salary = employeeList.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).skip(1).findFirst();
//        System.out.println(salary);

        //Partition a list of numbers into prime and non-prime
//        List<Integer> list = Arrays.asList(2, 3, 4, 5, 6, 7, 8, 9);
//

        //Count number of vowels
//        String s = "karthik";
//        Long vowels = s.chars().mapToObj(ch -> (char)ch).filter(ch -> ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u').count();
//        System.out.println(vowels);


        //Split each email id and collect only the names before @ into a list
//        String[] s = {"karthik.k@endava.com", "krisha@endava.com", "kiran.kumar@endava.com"};
//        List<String> names = Arrays.stream(s).map(x -> x.split("@")[0]).collect(Collectors.toList());
//        System.out.println(names);


        //Find greatest and minimum numbers among the above Lists
//        List<Integer> a = Arrays.asList(20, 30 ,22, 44, null, 0);
//        List<Integer> b = Arrays.asList(27, 45, 36, null, 100);
//        List<Integer> c = Arrays.asList(43, 78, 54, null);
//        List<Integer> d = Arrays.asList(100, 0);
//        List<Integer> newList1 = Stream.concat(a.stream(), b.stream()).collect(Collectors.toList());
//        List<Integer> newList2 = Stream.concat(c.stream(), d.stream()).collect(Collectors.toList());
//        List<Integer> combinedList = Stream.concat(newList1.stream().distinct(), newList2.stream().distinct()).filter(x -> x != null).collect(Collectors.toList());
//        Integer minimum = combinedList.stream().sorted().findFirst().get();
//        Integer maximum = combinedList.stream().sorted((x, y) -> y - x).findFirst().get();
//        System.out.println("Max num = " + maximum);
//        System.out.println("Min num = " + minimum);

        //Group employees by department and find highest paid in each
//        Map<String, String> highestPaid = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparing(Employee::getSalary)), entry -> entry.map(Employee::getName).orElse("NA"))));
//        System.out.println(highestPaid);

//        String str = "abcdefgh";
//        StringBuilder result = new StringBuilder();
//        int count = 1;
//        for(int i=1; i<str.length(); i++) {
//            if(str.charAt(i) == str.charAt(i-1)) {
//                count++;
//            } else {
//                result.append(count).append(str.charAt(i-1));
//                count = 1;
//            }
//        }
//        result.append(count).append(str.charAt(str.length()-1));
//        System.out.println(result);

        //Partition a list of numbers into prime and non-prime
//        List<Integer> list = Arrays.asList(2, 3, 4, 5, 6, 7, 8, 9);
//        Map<Boolean, List<Integer>> partitioning = list.stream().collect(Collectors.partitioningBy(StreamPractice::isPrime));
//        System.out.println(partitioning);

        //Flatten a nested list of strings and sort them
//        List<List<String>> list = Arrays.asList(
//                Arrays.asList("b", "a"),
//                Arrays.asList("d", "c")
//        );
//        List<String> newList = list.stream().flatMap(List::stream).sorted().collect(Collectors.toList());
//        System.out.println(newList);

//        //Custom sorting: Sort list of strings by last character
//        List<String> list = Arrays.asList("apple", "banana", "grape");
//        List<String> newList = list.stream().sorted((a, b) -> a.charAt(a.length()-1) - b.charAt(b.length()-1)).collect(Collectors.toList());
//        System.out.println(newList);

        //Find frequency of each word in a sentence
//        String str = "this is a test this is only a test";
//        Map<String, Long> frequency = Arrays.stream(str.split(" ")).map(ch -> String.valueOf(ch)).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
//        System.out.println(frequency);

        //Calculate frequency of each digit in a number
//        Integer num = 11223341;
//        Map<Character, Long> frequency = String.valueOf(num).chars().mapToObj(x -> (char) x).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
//        System.out.println(frequency);
//        Map<Character, Long> sorted = frequency.entrySet().stream().sorted(Map.Entry.comparingByValue()).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));
//        System.out.println(sorted);


        //Find the common character
//        char[] a = {'a', 'b', 'c'};
//        char[] b = {'b', 'c', 'd'};
//        char[] c = {'c', 'd', 'e'};
//        List<Character> newA = new String(a).chars().mapToObj(ch -> (char) ch).collect(Collectors.toList());
//        List<Character> newB = new String(b).chars().mapToObj(ch -> (char) ch).collect(Collectors.toList());
//        List<Character> newC = new String(c).chars().mapToObj(ch -> (char) ch).collect(Collectors.toList());
//        //To get the unique characters
//        List<Character> combined = Stream.concat(newA.stream(), newB.stream()).collect(Collectors.toList());
//        List<Character> finalCombined = Stream.concat(combined.stream(), newC.stream()).collect(Collectors.toList());
//        System.out.println(finalCombined);
//        Map<Character, Long> frequency = finalCombined.stream().collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
//        List<Character> uniqueLetters = frequency.entrySet().stream().filter(x -> x.getValue() == 1).map(Map.Entry::getKey).collect(Collectors.toList());
//        System.out.println(uniqueLetters);
        //To get the common characters
//        newA.retainAll(newB);
//        newA.retainAll(newC);
//        System.out.println(newA);



        //Filter even numbers in a list
//        int[] nums = {1, 2, 3, 4, 5, 6};
//        List<Integer> evenNums = Arrays.stream(nums).boxed().filter(x -> x%2==0).collect(Collectors.toList());
//        System.out.println(evenNums);


        //Convert List<String> to String[] and concatenate
//        List<String> list = Arrays.asList("apple", "banana", "grape");
//        String str1 = list.stream().collect(Collectors.joining(","));
//        System.out.println(str1);


        //Sum of digits
//        int num = 12345;
//        int sum = 0;
//        for(int i=num; i>0; i/=10) {
//            int rem = i%10;
//            sum+=rem;
//        }
//        System.out.println(sum);


//        String s = "abcbcdcde";
//        Map<Character, Long> s1 = s.chars().mapToObj(ch -> (char)ch).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
////        System.out.println(s1);
//        List<Character> unique = s1.entrySet().stream().filter(x -> x.getValue() == 1).map(Map.Entry::getKey).collect(Collectors.toList());
//        System.out.println(unique);

//        Map<String, Integer> map = Map.of("a", 1, "b", 2, "c", 1);
//        List<String> charactes = map.entrySet().stream().filter(x -> x.getValue() == 1).map(Map.Entry::getKey).collect(Collectors.toList());
//        System.out.println(charactes);

//        String str = "SILENT";
//        String str1 = "listen";
//        String newStr1 = str.toLowerCase().chars().mapToObj(ch -> String.valueOf(ch)).sorted().collect(Collectors.joining());
//        String newStr2 = str1.chars().mapToObj(ch -> String.valueOf(ch)).sorted().collect(Collectors.joining());
//        if(newStr1.equals(newStr2)) {
//            System.out.println("Anagram");
//        } else {
//            System.out.println("Not Anagram");
//        }


        //Count words starting with a vowel
//        String[] arr = {"Apple", "orange", "Banana", "umbrella", "grape"};
//        Long numbers = Arrays.stream(arr).filter(x -> x.toLowerCase().startsWith("a") || x.toLowerCase().startsWith("e") || x.toLowerCase().startsWith("i") || x.toLowerCase().startsWith("o") || x.toLowerCase().startsWith("u")).count();
//        System.out.println(numbers);


        //Sort in descending order
//        List<String> list = Arrays.asList("10", "5", "20");
//        List<Integer> descOrder = list.stream().map(Integer::parseInt).sorted((a, b) -> b - a).collect(Collectors.toList());
//        System.out.println(descOrder);



        //Convert to Set<Integer> and remove duplicates
//        int[] nums = {1, 2, 2, 3, 4, 4};
//        Set<Integer> uniqueNums = Arrays.stream(nums).boxed().collect(Collectors.toSet());
//        System.out.println(uniqueNums);


        //Convert char[] to List<Character> and reverse it
//        char[] chars = {'a', 'b', 'c', 'd'};
//        List<Character> reverse = new String(chars).chars().mapToObj(ch -> (char)ch).sorted(Comparator.reverseOrder()).collect(Collectors.toList());
//        System.out.println(reverse);


        //Find the sum of common elements in two integer arrays
//        int[] a = {1, 2, 3, 4};
//        int[] b = {3, 4, 5, 6};
//        List<Integer> listA = Arrays.stream(a).boxed().collect(Collectors.toList());
//        List<Integer> listB = Arrays.stream(b).boxed().collect(Collectors.toList());
//        List<Integer> newList = Stream.concat(listA.stream(), listB.stream()).collect(Collectors.toList());
//        Map<Integer, Long> frequency = newList.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(frequency);
//        List<Integer> commonElements = frequency.entrySet().stream().filter(x -> x.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toList());
//        System.out.println(commonElements);
//        Integer sum = commonElements.stream().reduce(0, (x, y) -> x + y);
//        System.out.println(sum);

//        String str = "rahul";
////        String str1 = str.chars().mapToObj(ch -> String.valueOf((char)ch)).filter(x -> x.indexOf(x%2 == 0))
//        StringBuilder str1 = new StringBuilder();
//        for(int i=0; i<str.length(); i++) {
//            if(i%2!=0) {
//                str1.append(str.charAt(i));
//            }
//        }
//        System.out.println(str1);

//        Map<String, String> groupingByDepartment = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparing(Employee::getName)))));
//        System.out.println(groupingByDepartment);
//        Map<String, List<Employee>> leastExperience = groupingByDepartment.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, entry -> entry.getValue().stream().map(Employee::getYearOfJoining).collect(Collectors.toList())));
//        System.out.println(leastExperience);

        //List down the names of all employees in each department
//        Map<String, List<Employee>> groupingDepartment = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment));
//        Map<String, List<String>> employeesPerDepartment = groupingDepartment.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, entry -> entry.getValue().stream().map(Employee::getName).collect(Collectors.toList())));
//        System.out.println(employeesPerDepartment);

        //Group employees by department and find the employee with least experience from each department
//        Map<String, List<Employee>> groupingDepartment = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment));
//        Map<String, String> leastExperience = groupingDepartment.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, entry -> entry.getValue().stream().sorted(Comparator.comparing(Employee::getYearOfJoining).reversed()).findFirst().map(emp -> emp.getName() + "," + emp.getYearOfJoining()).orElse(null)));
//        System.out.println(leastExperience);

        //Get the last element of the array
//        List<String> listOfStrings = Arrays.asList("One", "Two", "Three", "Four", "Five", "Six");
//        String lastElement = listOfStrings.stream().skip(listOfStrings.size() -1).findFirst().get();
//        System.out.println(lastElement);

        //First 10 odd numbers
//        int count=0;
//        for(int i=1; count<=10; i++) {
//            if(i%2!=0) {
//                System.out.println(i);
//                count++;
//            }
//        }
        //Using streams
//        Stream.iterate(1, x -> x+2).limit(10).forEach(System.out::println);


        //Find first non-repeated character in a string
//        String inputString = "Java Concept Of The Day";
//        String newString = inputString.replaceAll("\\s+", "").toLowerCase();
//        System.out.println(newString);
//        Map<String, Long> characterGrouping = Arrays.stream(inputString.toLowerCase().split("")).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
//        System.out.println(characterGrouping);
//        List<String> nonrepeated = characterGrouping.entrySet().stream().filter(x -> x.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toList());
//        System.out.println(nonrepeated);

        //Print duplicate elements from an array
//        List<Integer> listOfIntegers = Arrays.asList(111, 222, 333, 111, 555, 333, 777, 222);
//        Map<Integer, Long> grouping = listOfIntegers.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(grouping);
//        List<Integer> duplicateElements = grouping.entrySet().stream().filter(x -> x.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toList());
//        System.out.println(duplicateElements);

        //Find out those strings which start with a number
//        List<String> listOfStrings = Arrays.asList("One", "2wo", "3hree", "Four", "5ive", "Six");
//        List<String> startsWithNum = listOfStrings.stream().filter(x -> Character.isDigit(x.charAt(0))).collect(Collectors.toList());
//        System.out.println(startsWithNum);

        //Check Palindrome
//        String str = "ROTATOR";
//        String str1 = new StringBuilder(str).reverse().toString();
//        System.out.println(str1);
//        if(str.equals(str1)) {
//            System.out.println("Palindrome");
//        } else {
//            System.out.println("Not Palindrome");
//        }

        //Find the most repeated element
//        List<String> listOfStrings = Arrays.asList("Pen", "Eraser", "Note Book", "Pen", "Pencil", "Pen", "Note Book", "Pencil");
//        Map<String, Long> grouping = listOfStrings.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(grouping);
//        Long maxValue = grouping.values().stream().max(Long::compare).get();
//        List<String> mostRepeated = grouping.entrySet().stream().filter(x -> x.getValue() == maxValue).map(Map.Entry::getKey).collect(Collectors.toList());
//        System.out.println(mostRepeated);

        //First 10 even numbers
//        Stream.iterate(0, x -> x+2).limit(10).forEach(System.out::println);

        //Reverse an integer array
//        int[] array = new int[] {5, 1, 7, 3, 9, 6};
//        for(int i = array.length - 1; i>=0; i--) {
//            System.out.print(array[i] + " ");
//        }
//        Integer[] array1 = IntStream.range(0, array.length).mapToObj(i -> array[array.length - 1 - i]).toArray(Integer[]::new);
//        System.out.println(Arrays.toString(array1));

        //Sum of first 10 natural numbers
//        int sum = IntStream.range(1,11).sum();
//        System.out.println(sum);

        //Reverse each word of a string
//        String str = "Java Concept Of The Day";
//        String str1 = Arrays.stream(str.split(" ")).map(x -> new StringBuilder(x).reverse()).collect(Collectors.joining(" "));
//        System.out.println(str1);

        //Common elements between two arrays
//        List<Integer> list1 = Arrays.asList(71, 21, 34, 89, 56, 28);
//        List<Integer> list2 = Arrays.asList(12, 56, 17, 21, 94, 34);
//        List<Integer> list3 = Stream.concat(list1.stream(), list2.stream()).collect(Collectors.toList());
//        Map<Integer, Long> grouping = list3.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        List<Integer> common = grouping.entrySet().stream().filter(x -> x.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toList());
//        System.out.println(common);

        //Sort by ascending order of their length
//        List<String> listOfStrings = Arrays.asList("Java", "Python", "C#", "HTML", "Kotlin", "C++", "COBOL", "C");
//        List<String> asc = listOfStrings.stream().sorted(Comparator.comparing(String::length)).collect(Collectors.toList());
//        System.out.println(asc);

        //Find second largest number
//        List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
//        Integer secondLargest = listOfIntegers.stream().sorted((a, b) -> b - a).skip(1).findFirst().get();
//        System.out.println(secondLargest);


        //Find sum and average
//        List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
//        Integer sum = listOfIntegers.stream().reduce(0, (a, b) -> a + b);
//        System.out.println(sum);
//        Double avg = listOfIntegers.stream().mapToInt(Integer::intValue).average().getAsDouble();
//        System.out.println(avg);

        //Find the sum of all digits of a number
//        int n = 15623;
//        int sum = 0;
//        for(int i=n; i>0; i/=10) {
//            int rem = i%10;
//            sum+=rem;
//        }
//        System.out.println(sum);


        //Anagrams
//        String s1 = "RaceCar";
//        String s2 = "CarRace";
//        String str3 = s1.toLowerCase().chars().mapToObj(x -> String.valueOf((char) x)).sorted().collect(Collectors.joining());
//        String str4 = s2.toLowerCase().chars().mapToObj(y -> String.valueOf((char) y)).sorted().collect(Collectors.joining());
//        if(str3.equals(str4)) {
//            System.out.println("Anagram");
//        } else {
//            System.out.println("Not Anagram");
//        }

        //first 3 minimum and first 3 maximum numbers
//        List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
//        List<Integer> min = listOfIntegers.stream().sorted().limit(3).collect(Collectors.toList());
//        System.out.println(min);
//        List<Integer> max = listOfIntegers.stream().sorted((a, b) -> b - a).limit(3).collect(Collectors.toList());
//        System.out.println(max);

        //Join 2 unsorted list of arrays and sort them
//        int[] a = new int[] {4, 2, 5, 1};
//        int[] b = new int[] {8, 1, 9, 5};
//        int[] c = IntStream.concat(Arrays.stream(a), Arrays.stream(b)).sorted().distinct().toArray();
//        System.out.println(Arrays.toString(c));

        //Separate even and odd numbers
//        List<Integer> listOfIntegers = Arrays.asList(71, 18, 42, 21, 67, 32, 95, 14, 56, 87);
//        Map<Boolean, List<Integer>> separation = listOfIntegers.stream().collect(Collectors.partitioningBy(x -> x%2==0));
//        System.out.println(separation);

        //Frequency of each character in a string
//        String inputString = "Java Concept Of The Day";
//        Map<Character, Long> frequency = inputString.chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(frequency);


        //Frequency of each element
//        List<String> stationeryList = Arrays.asList("Pen", "Eraser", "Note Book", "Pen", "Pencil", "Stapler", "Note Book", "Pencil");
//        Map<String, Long> frequency = stationeryList.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(frequency);


        //Sort the given list of decimals in reverse order
//        List<Double> decimalList = Arrays.asList(12.45, 23.58, 17.13, 42.89, 33.78, 71.85, 56.98, 21.12);
//        List<Double> reverse = decimalList.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
//        System.out.println(reverse);

        //Find max and min of those numbers
//        List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
//        Integer max = listOfIntegers.stream().sorted((a, b) -> b - a).findFirst().get();
//        System.out.println(max);
//        Integer min = listOfIntegers.stream().sorted().findFirst().get();
//        System.out.println(min);

        //Merge two unsorted arrays into single sorted array
//        int[] a = new int[] {4, 2, 7, 1};
//        int[] b = new int[] {8, 3, 9, 5};
//        int[] c= IntStream.concat(Arrays.stream(a), Arrays.stream(b)).sorted().toArray();
//        System.out.println(Arrays.toString(c));

        //Anagrams
//        String s1 = "RaceCar";
//        String s2 = "CarRace";
//        String s3 = s1.toLowerCase().chars().mapToObj(ch -> String.valueOf(ch)).sorted().collect(Collectors.joining());
//        String s4 = s2.toLowerCase().chars().mapToObj(ch -> String.valueOf(ch)).sorted().collect(Collectors.joining());
//        if(s3.equals(s4)) {
//            System.out.println("Anagram");
//        } else {
//            System.out.println("Not Anagram");
//        }

        //Sum of all digits of a number
//        int n = 15623;
//        int sum = 0;
//        for(int i = n; i>0; i/=10) {
//            int rem = i%10;
//            sum+= rem;
//        }
//        System.out.println(sum);

        //Find common elements between two arrays
//        List<Integer> list1 = Arrays.asList(71, 21, 34, 89, 56, 28);
//        List<Integer> list2 = Arrays.asList(12, 56, 17, 21, 94, 34);
//        List<Integer> combined = Stream.concat(list1.stream(), list2.stream()).collect(Collectors.toList());
//        Map<Integer, Long> frequency = combined.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        List<Integer> common = frequency.entrySet().stream().filter(x -> x.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toList());
//        System.out.println(common);

        //Reverse each word of a string
//        String str = "Java Concept Of The Day";
//        String str1 = Arrays.stream(str.split(" ")).map(x -> new StringBuilder(x).reverse()).collect(Collectors.joining(" "));
//        System.out.println(str1);

        //Sum of first 10 natural numbers
//        Integer sum = IntStream.range(1, 11).sum();
//        System.out.println(sum);

        //Reverse an integer array
//        int[] array = new int[] {5, 1, 7, 3, 9, 6};
//        for(int i = array.length-1; i>=0; i--) {
//            System.out.print(" " + array[i]);
//        }

        //Remove white spaces from the string
//        String str = "Java Concept Of The Day";
//        char[] str1 = str.toCharArray();
//        for(int i=0; i<= str1.length-1; i++) {
//            if(str1[i]!=' '){
//                System.out.print(str1[i]);
//            }
//        }
        //OR
//        String removeSpace = str.replaceAll("\\s+", "");
//        System.out.println(removeSpace);

        //Find duplicate characters in a string
//        String str = "Better Butter";
//        Map<Character, Long> frequency = str.chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        Map<Character, Long> repeated = frequency.entrySet().stream().filter(x -> x.getValue() > 1).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
//        System.out.println(repeated);

        //Check two arrays are equal or not without using in-built methods
//        int[] arrayOne = {2, 5, 1, 7, 4};
//        int[] arrayTwo = {2, 5, 1, 7, 4};
//        boolean flag = true;
//        if(arrayTwo.length == arrayOne.length) {
//            for(int i=0; i<=arrayOne.length-1; i++) {
//                if(arrayOne[i]!=arrayTwo[i]) {
//                    flag=false;
//                }
//            }
//        } else {
//            flag=false;
//        }
//        if(flag) {
//            System.out.println("Arrays are equal");
//        } else {
//            System.out.println("Arrays are not equal");
//        }

        //Check two arrays are equal or not using in-built methods
//        int[] arrayOne = {2, 5, 1, 7, 4};
//        int[] arrayTwo = {2, 5, 1, 7, 4};
//        Arrays.sort(arrayOne);
//        Arrays.sort(arrayTwo);
//        if(Arrays.equals(arrayOne,arrayTwo)) {
//            System.out.println("Arrays are equal");
//        } else {
//            System.out.println("Arrays are not equal");
//        }

        //Anagrams
//        String str = "Mother in law";
//        String str1 = "Hitler Woman";
//        String str2 = str.replaceAll("\\s+","");
//        String str3 = str1.replaceAll("\\s+","");
//        String str4 = str2.toLowerCase().chars().mapToObj(ch -> String.valueOf((char)ch)).sorted().collect(Collectors.joining());
//        System.out.println(str4);
//        String str5 = str3.toLowerCase().chars().mapToObj(ch -> String.valueOf((char)ch)).sorted().collect(Collectors.joining());
//        System.out.println(str5);
//        if(str4.equals(str5)) {
//            System.out.println("Anagrams");
//        } else {
//            System.out.println("Not Anagrams");
//        }

        //Armstrong number
//        int num = 371;
//        int count=0;
//        int sum=0;
//        for(int i=num; i>0; i/=10) {
//            count++;
//        }
//        for(int j=num; j>0; j/=10) {
//            int rem = j%10;
//            sum+=Math.pow(rem,count);
//        }
//        if(num==sum) {
//            System.out.println("Armstrong");
//        } else {
//            System.out.println("Not Armstrong");
//    }

        //How to find duplicates in array
//        int[] numbers = {4, 7, 2, 4, 9, 7, 1, 3, 2, 5, 7};
//        Map<Integer, Long> frequency = Arrays.stream(numbers).boxed().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(frequency);
//        List<Integer> duplicates = frequency.entrySet().stream().filter(x -> x.getValue()>1).map(Map.Entry::getKey).collect(Collectors.toList());
//        System.out.println(duplicates);

        //Remove duplicates from an array
//        int[] numbers = {4, 7, 2, 4, 9, 7, 1, 3, 2, 5, 7};
//        int[] removeDuplicates = Arrays.stream(numbers).distinct().toArray();
//        System.out.println(Arrays.toString(removeDuplicates));

        //Find second largest number
//        int[] numbers = {4, 7, 2, 4, 9, 7, 1, 3, 2, 5, 7};
//        OptionalInt secondLargest = Arrays.stream(numbers).sorted().skip(1).findFirst();
//        System.out.println(secondLargest);

        //Separate even and odd numbers
//        List<Integer> listOfIntegers = Arrays.asList(71, 18, 42, 21, 67, 32, 95, 14, 56, 87);
//        List<Integer> evens = listOfIntegers.stream().filter(x -> x%2==0).collect(Collectors.toList());
//        List<Integer> odds = listOfIntegers.stream().filter(x -> x%2!=0).collect(Collectors.toList());
//        System.out.println("Evens: " + evens + " Odds: " + odds);

        //Frequency of each character in a string
//        String inputString = "Java Concept Of The Day";
//        Map<Character, Long> frequency = inputString.chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(frequency);

        //Find frequency of each element in an array or a list
//        List<String> stationeryList = Arrays.asList("Pen", "Eraser", "Note Book", "Pen", "Pencil", "Stapler", "Note Book", "Pencil");
//        Map<String, Long> frequency = stationeryList.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(frequency);

        //Sort the given list of decimals in reverse order
//        List<Double> decimalList = Arrays.asList(12.45, 23.58, 17.13, 42.89, 33.78, 71.85, 56.98, 21.12);
//        List<Double> reverse = decimalList.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
//        System.out.println(reverse);

        //Find max and min
//        List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
//        Integer max = listOfIntegers.stream().sorted(Comparator.reverseOrder()).findFirst().get();
//        Integer min = listOfIntegers.stream().sorted().findFirst().get();
//        System.out.println("Max: " + max + " Min: " + min);

        //Merge two unsorted arrays into single sorted array
//        int[] a = new int[] {4, 2, 5, 1};
//        int[] b = new int[] {8, 1, 9, 5};
//        int[] c = IntStream.concat(Arrays.stream(a), Arrays.stream(b)).distinct().toArray();
//        System.out.println(Arrays.toString(c));

        //Three max and three min numbers
//        List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
//        List<Integer> threeMax = listOfIntegers.stream().sorted(Comparator.reverseOrder()).limit(3).collect(Collectors.toList());
//        List<Integer> threeMin = listOfIntegers.stream().sorted().limit(3).collect(Collectors.toList());
//        System.out.println("Three max: " + threeMax + " Three min: " + threeMin);

        //Anagrams
//        String s1 = "RaceCar";
//        String s2 = "CarRace";
//        String s3 = s1.toLowerCase().chars().mapToObj(ch -> String.valueOf((char)ch)).sorted().collect(Collectors.joining());
//        System.out.println(s3);
//        String s4 = s2.toLowerCase().chars().mapToObj(ch -> String.valueOf((char)ch)).sorted().collect(Collectors.joining());
//        if(s3.equals(s4)) {
//            System.out.println("Anagram");
//        } else {
//            System.out.println("Not Anagram");
//        }

        //Sum of all digits of a number
//        int n = 15623;
//        int sum = 0;
//        for(int i=n; i>0; i/=10) {
//            int rem = i%10;
//            sum+=rem;
//        }
//        System.out.println(sum);

        //Sort them according to increasing order of their length
//        List<String> listOfStrings = Arrays.asList("Java", "Python", "C#", "HTML", "Kotlin", "C++", "COBOL", "C");
//        List<String> increasingLength = listOfStrings.stream().sorted(Comparator.comparing(String::length)).collect(Collectors.toList());
//        System.out.println(increasingLength);

        //Find sum and avg of all elements
//        int[] a = new int[] {45, 12, 56, 15, 24, 75, 31, 89};
//        Integer sum = Arrays.stream(a).sum();
//        Double avg = Arrays.stream(a).average().getAsDouble();
//        System.out.println("Sum: " + sum + " Avg: " + avg);

        //Find common elements between two arrays
//        List<Integer> list1 = Arrays.asList(71, 21, 34, 89, 56, 28);
//        List<Integer> list2 = Arrays.asList(12, 56, 17, 21, 94, 34);
////        List<Integer> combinedList = Stream.concat(list1.stream(), list2.stream()).collect(Collectors.toList());
////        Map<Integer, Long> frequency = combinedList.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
////        List<Integer> entry = frequency.entrySet().stream().filter(x -> x.getValue()>1).map(Map.Entry::getKey).collect(Collectors.toList());
////        System.out.println(entry);
//        List<Integer> list3 = list1.stream().filter(list2::contains).collect(Collectors.toList());
//        System.out.println(list3);

        //Reverse each word of a string
//        String str = "Java Concept Of The Day";
//        String str1 = Arrays.stream(str.split(" ")).map(ch -> new StringBuilder(ch).reverse()).collect(Collectors.joining(" "));
//        System.out.println(str1);

        //Sum of first 10 natural numbers
//        Integer sum = IntStream.range(1, 10).sum();
//        System.out.println(sum);


        //Reverse an integer array
//        int[] array = new int[] {5, 1, 7, 3, 9, 6};
////        for(int i= array.length-1; i>=0; i--) {
////            System.out.print(array[i] + " ");
////        }
//        int[] reverse = IntStream.rangeClosed(1, array.length).map(i -> array[array.length-i]).toArray();
//        System.out.println(Arrays.toString(reverse));


        //First 10 even numbers
//        IntStream.rangeClosed(1, 10).map(x -> x*2).forEach(System.out::println);

        //Most repeated element
//        List<String> listOfStrings = Arrays.asList("Pen", "Eraser", "Note Book", "Pen", "Pencil", "Pen", "Note Book", "Pencil");
//        Map<String, Long> frequency = listOfStrings.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        Long maxValue = frequency.values().stream().max(Long::compare).get();
//        String mostRepeated = frequency.entrySet().stream().filter(x -> x.getValue()==maxValue).map(Map.Entry::getKey).collect(Collectors.joining());
//        System.out.println(mostRepeated);

        //Palindrome
//        String str = "ROTATOR";
//        String str1 = new StringBuilder(str).reverse().toString();
//        if(str.equals(str1)) {
//            System.out.println("Palindrome");
//        } else {
//            System.out.println("Not Palindrome");
//        }

        //Strings starting with a number
//        List<String> listOfStrings = Arrays.asList("One", "2wo", "3hree", "Four", "5ive", "Six");
//        List<String> withNumber = listOfStrings.stream().filter(x -> Character.isDigit(x.charAt(0))).collect(Collectors.toList());
//        System.out.println(withNumber);

        //Extract duplicate elements from an array
//        List<Integer> listOfIntegers = Arrays.asList(111, 222, 333, 111, 555, 333, 777, 222);
//        Map<Integer, Long> frequency = listOfIntegers.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        List<Integer> duplicates = frequency.entrySet().stream().filter(x -> x.getValue()>1).map(Map.Entry::getKey).collect(Collectors.toList());
//        System.out.println(duplicates);

        //Print duplicate characters in a string
//        String inputString = "Java Concept Of The Day";
//        String str = inputString.replaceAll("\\s+","").toLowerCase();
//        System.out.println(str);
//        Map<Character, Long> frequency = str.chars().mapToObj(ch -> (char)ch).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        List<Character> duplicates = frequency.entrySet().stream().filter(x -> x.getValue()>1).map(Map.Entry::getKey).collect(Collectors.toList());
//        System.out.println(duplicates);

        //First repeated character
//        String inputString = "Java Concept Of The Day";
//        String str = inputString.replaceAll("\\s+", "").toLowerCase();
//        Map<Character, Long> frequency = str.chars().mapToObj(ch -> (char)ch).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new, Collectors.counting()));
//        System.out.println(frequency);
//        Character firstRepeated = frequency.entrySet().stream().filter(x -> x.getValue()>1).map(Map.Entry::getKey).findFirst().get();
//        System.out.println(firstRepeated);

        //Print first 10 odd numbers
//        IntStream.iterate(1, n->n+2).limit(10).forEach(System.out::println);

        //Print first 10 even numbers
//        IntStream.iterate(0, n->n+2).limit(10).forEach(System.out::println);

        //Number of male and female employees
//        Map<String, Long> genders = employeeList.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
//        System.out.println(genders);

        //Name of all departments
//        List<String> departments = employeeList.stream().map(Employee::getDepartment).collect(Collectors.toList());
//        System.out.println(departments);

        //Avg age of male and female employees
//        Map<String, Double> avgAge = employeeList.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingDouble(Employee::getAge)));
//        System.out.println(avgAge);

        //Details of highest paid employee
//        Employee highestPaid = employeeList.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).findFirst().get();
//        System.out.println(highestPaid);

        //Names of all employees joined after 2015
//        List<String> employees = employeeList.stream().filter(x -> x.yearOfJoining > 2015).map(Employee::getName).collect(Collectors.toList());
//        System.out.println(employees);

        //Number of employees in each department
//        Map<String, Long> departments = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
//        System.out.println(departments);

        //Avg salary of each department
//        Map<String, Double> avgSalary = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
//        System.out.println(avgSalary);

        //Details of youngest male employee in Product Development department
//        Employee youngestEmployee = employeeList.stream().filter(x -> x.gender=="Male" && x.department=="Product Development").sorted(Comparator.comparing(Employee::getAge)).findFirst().get();
//        System.out.println(youngestEmployee);

        //Most working experience
//        Employee mostExperience = employeeList.stream().sorted(Comparator.comparing(Employee::getYearOfJoining)).findFirst().get();
//        System.out.println(mostExperience);

        //Male and female employees are there in the sales and marketing team
//        Map<String, Long> maleAndFemale = employeeList.stream().filter(x -> x.department=="Sales And Marketing").collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
//        System.out.println(maleAndFemale);

        //Average salary of male and female employees
//        Map<String, Double> avgSalary = employeeList.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingDouble(Employee::getSalary)));
//        System.out.println(avgSalary);

        //List down the names of all employees in each department
//        Map<String, List<Employee>> departments = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment));
//        Map<String, List<String>> employeeNames = departments.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, entry -> entry.getValue().stream().map(Employee::getName).collect(Collectors.toList())));
//        System.out.println(employeeNames);

        //What is the average salary and total salary of the whole organization?
//        Double avgSalary = employeeList.stream().collect(Collectors.averagingDouble(Employee::getSalary));
//        Double totalSalary = employeeList.stream().collect(Collectors.summingDouble(Employee::getSalary));
//        System.out.println("Average Salary: " + avgSalary + " Total Salary: " + totalSalary);

        //Who is the oldest employee in the organization? What is his age and which department he belongs to?
//        Employee oldestEmployee = employeeList.stream().sorted(Comparator.comparing(Employee::getAge).reversed()).findFirst().get();
//        System.out.println(oldestEmployee.getAge());
//        System.out.println(oldestEmployee.getDepartment());

//        String inputString = "Java Concept Of The Day";
//        String[] str = inputString.split(" ");
//        String str1 = Arrays.stream(str).sorted(Comparator.comparing(String::length).reversed()).findFirst().get();
//        System.out.println(str1);
    }
















//public static boolean isPrime(int num) {
//        int count = 0;
//        for(int i=1; i<=num; i++) {
//            if(num%i==0) {
//                count++;
//            }
//        }
//        if(count == 2) {
//            return true;
//        } else {
//            return false;
//        }
















//}
}

