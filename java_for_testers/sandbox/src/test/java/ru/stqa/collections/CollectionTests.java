package ru.stqa.collections;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
}
