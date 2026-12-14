package ru.stqa.collections;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.*;

public class CollectionTests {

    @Test
    void arrayTests() {
        String[] array = {"a", "b", "c"};
        Assertions.assertEquals("a", array[0]);

        array[0] = "z";
        Assertions.assertEquals("z", array[0]);
        Assertions.assertEquals(3, array.length);
    }

    @Test
    void listTests() {
        ArrayList<String> list = new ArrayList<>(List.of("a", "b", "c"));
        Assertions.assertEquals(3, list.size());
        Assertions.assertEquals("a", list.get(0));
        list.set(0, "z");
        Assertions.assertEquals("d", list.get(0));
    }

    @Test
    void setTests() {
        Set<String> set = new HashSet<>(List.of("a", "b", "c"));
        Assertions.assertEquals(3, set.size());
        var element = set.stream().findAny().get();
        set.add("z");
    }

    @Test
    void mapTests() {
        var digits = new HashMap<Character, String>();
        digits.put('1', "one");
        digits.put('2', "two");
        digits.put('3', "three");
        Assertions.assertEquals("one", digits.get('1'));
    }
}
