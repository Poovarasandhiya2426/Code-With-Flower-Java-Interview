package codewithflower;

import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;
public class Part2_NonRepeatedCharacters {

    public static void main(String[] args) {

        String input = "programming";

        input.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1)
                .forEach(entry -> System.out.print(entry.getKey()));
    }
}
