package org.example;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // Lambda Expressions
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        names.forEach(name -> System.out.println(name.toUpperCase()));

        // Method References
        names.sort(String::compareToIgnoreCase);

        // Stream API
        names.stream()
                .filter(name -> name.length() > 4)
                .map(String::toUpperCase)
                .forEach(System.out::println);

        // Date and Time API
        LocalDate today = LocalDate.now();
        System.out.println(today);

        LocalTime todayt = LocalTime.now();
//        todayt.get
        System.out.println(todayt);

        LocalDate date1 = LocalDate.of(2021, 10, 1);
        LocalDate date2 = LocalDate.of(2021, 12, 31);

        Duration duration = Duration.between(date1.atStartOfDay(), date2.atStartOfDay());

        long days = duration.toDays();
        long hours = duration.toHours() % 24;
        long minutes = duration.toMinutes() % 60;
        long seconds = duration.getSeconds() % 60;

        System.out.println("Difference: " + days + " days, " + hours + " hours, " + minutes + " minutes, " + seconds + " seconds");


        // Optional
        Optional<String> optionalName = Optional.of("Alice");
        optionalName.ifPresent(name -> System.out.println("Hello, " + name + "!"));

        Optional<String> reducedList = names.stream().reduce(
                (name1, name2) -> name1.length() > name2.length() ? name1 : name2).map(name -> name.toUpperCase());

        System.out.println("reduced list is: " + reducedList.get());

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        int sum = numbers.stream()
                .reduce(10, (a, b) -> a + b);

        System.out.println(sum); // Output: 15


        // Filter even numbers
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println("Even numbers: " + evenNumbers);

        // Map names to uppercase
//        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        List<String> upperCaseNames = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("Uppercase names: " + upperCaseNames);

        // Flatten nested lists
        List<List<Integer>> nestedNumbers = Arrays.asList(
                Arrays.asList(1, 2),
                Arrays.asList(3, 4),
                Arrays.asList(5, 6)
        );

        // Sort names
        List<String> sortedNames = names.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Sorted names: " + sortedNames);

        // Get distinct numbers
        List<Integer> distinctNumbers = numbers.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println("Distinct numbers: " + distinctNumbers);

        // Limit the number of elements
        List<Integer> limitedNumbers = numbers.stream()
                .limit(3)
                .collect(Collectors.toList());
        System.out.println("Limited numbers: " + limitedNumbers);

        // Skip the first 3 elements
        List<Integer> skippedNumbers = numbers.stream()
                .skip(3)
                .collect(Collectors.toList());
        System.out.println("Skipped numbers: " + skippedNumbers);


//            ThreadPoolExecutor threadPoolExecutor =
//                    new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue<>());
//}

        List<Long> longList = new ArrayList<>();
        longList.add(1L);
        longList.add(2L);
        longList.add(3L);
        longList.add(4L);
        longList.add(5L);
        longList.add(6L);
        longList.add(7L);
        longList.add(8L);
        longList.add(9L);
        longList.add(10L);


        List<Integer> integerList = longList.stream().map(i -> i.intValue()).collect(Collectors.toList());

        

    }
}
