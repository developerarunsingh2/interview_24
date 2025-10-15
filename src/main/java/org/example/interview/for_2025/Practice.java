package org.example.interview.for_2025;

import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;

public class Practice {
    public static void main(String[] args) {
        System.out.println("Ram");
        Optional<String> name = Optional.of("Ram");
        Optional.of(name).ifPresent(System.out::println);
        Optional.ofNullable(name).ifPresent(System.out::println);
        Optional.empty();
        ExecutorService executorService = null;
        executorService = new ThreadPoolExecutor(1, 1, 0, null, null);
        executorService.submit(() -> {
            System.out.println("hello executable");
        });
    }
}
