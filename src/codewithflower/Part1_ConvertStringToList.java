package codewithflower;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Part1_ConvertStringToList {

    static void main() {

        String input= "a,b,c" ;

        String[] values= input.split((","));

        List<String> result= Arrays.stream(values)
                .collect(Collectors.toList());

        System.out.println("Input : "+ input);
        System.out.println("Output :" + result);
    }


}
