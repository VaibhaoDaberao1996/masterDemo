package java8;

import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StremApi {

    public static void main(String[] args) {

        long start = System.nanoTime();
//1
        String [] names = {"Vaibhav","shubham","vishal","Ankita","Vinay","Mohini","vaishnavi"};

        Arrays.stream(names).filter(name-> name.toLowerCase().startsWith("v")).forEach(System.out::println);

        //2 collect numbers which contains "1"

        List<Integer> numbers = Arrays.asList(50, 20, 91, 12, 54, 31, 18, 90, 64,20,54,31,50);

     //   List<Integer> numVishal = numbers.stream().map(a -> a.toString()).filter(a -> a.contains("1")).map(a -> Integer.parseInt(a)).toList();
     //   System.out.println(list);

        List<Integer> numVaibhao = numbers.stream().filter(number -> String.valueOf(number).contains("1")).map(number->number+10).toList();

   //3 find duplicate integer in given list

        HashSet<Integer> duplicateNum = new HashSet<Integer>();

        numbers.stream().filter(number-> !duplicateNum.add(number)).forEach(System.out::println);

        // first Non Repeating Char in String

        String word1 = "Hello Hi World";



        Character nonRepeatedFirst = word1.toLowerCase().chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(m-> m.getValue()==1)
                .map(Map.Entry::getKey)
                .findFirst().orElse(null);

        System.out.println("First non repeated One :"+ nonRepeatedFirst);

        long end = System.nanoTime();

        long secondsReqiured = TimeUnit.NANOSECONDS.toSeconds(start - end);

        System.out.println(secondsReqiured);


    }
}
