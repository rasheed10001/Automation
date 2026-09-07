package tests;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.testng.annotations.Test;

public class JavaCollectionsDemo {

    @Test
    public void collectionsDemo() {
        Set<Integer> numbers = new HashSet<>();
        numbers.add(100);
        numbers.add(70);
        numbers.add(120);
        numbers.add(50);

        List<Integer> sortedNumbers = new ArrayList<>(numbers);
        Collections.sort(sortedNumbers);

        System.out.println(sortedNumbers.get(2));
    }
}
