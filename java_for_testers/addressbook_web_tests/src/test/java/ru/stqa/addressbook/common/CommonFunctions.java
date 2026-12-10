package ru.stqa.addressbook.common;

import java.io.File;
import java.nio.file.Paths;
import java.util.Random;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CommonFunctions {
    public static String randomString(int n) {
        Supplier<Integer> randomNum = () -> new Random().nextInt(26);
        String result = Stream.generate(randomNum)
                .limit(n)
                .map(i -> 'a' + i)
                .map(Character::toString)
                .collect(Collectors.joining()); //собирает всё в строку (из символов)

//        Random rnd = new Random();
//        String result = "";
//        for(int i=0; i<n; i++) {
//            result += (char) ('a' + rnd.nextInt(26));
//        }
        return result;
    }
    public static String randomDayOfMonth() {
        return Integer.toString(new Random().nextInt(0, 32));
    }

    public static String randomYear() {
        return Integer.toString(new Random().nextInt(1950, 2009));
    }

    public static String randomMonth() {
        String[] months = {"January", "February", "March", "April", "May", "June", "July",
                "August", "September",  "October", "November", "December"};
        Random rnd = new Random();
        return months[rnd.nextInt(months.length)];
    }

//    public static String randomPath(String dir) {
//        var fileNames = new File(dir).list(); //метод list возвращ массив имён файлов в заданной директории
//        Random rnd = new Random();
//        int index = rnd.nextInt(fileNames.length);
//        return Paths.get(dir, fileNames[index]).toString();
//    }

    public static String randomPath(String dir) {
        File folder = new File(dir);
        String[] fileNames = folder.list();
        if (fileNames == null) {
            throw new IllegalArgumentException("randomPath: '" + dir + "' is not a directory (exists=" + folder.exists() + ", isDirectory=" + folder.isDirectory() + ")");
        }
        if (fileNames.length == 0) {
            throw new IllegalArgumentException("randomPath: directory '" + dir + "' is empty");
        }
        int index = new Random().nextInt(fileNames.length);
        return Paths.get(dir, fileNames[index]).toString();
    }
}
