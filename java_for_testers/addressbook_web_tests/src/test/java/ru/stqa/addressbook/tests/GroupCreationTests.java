package ru.stqa.addressbook.tests;

import ru.stqa.addressbook.common.CommonFunctions;
import ru.stqa.addressbook.model.GroupData;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Stream;


public class GroupCreationTests extends TestBase {

    public static List<GroupData> groupProvider() { //должен быть всегда static
        var result = new ArrayList<GroupData>();
        for(var name : List.of("", "group name")) { //вложенные циклы, проверяют все возможные варианты
            for(var header : List.of("", "group header")) {
                for(var footer : List.of("", "group footer")) {
                    result.add(new GroupData().withName(name).withHeader(header).withFooter(footer));
                }

            }
        }
//        String json = "";
//        try(BufferedReader reader = new BufferedReader(new FileReader("groups.json"))) {
//            String line;
//            while((line = reader.readLine()) != null) {
//                json = json + line;
//            }
//        } catch(IOException e) {
//            System.out.println("Данные не прочитаны из файла: " + e.getMessage());
//        }
        String json = "";
        try{
            json = Files.readString(Paths.get("groups.json"));
        } catch(IOException e){
            System.err.println("Данные из файла groups.json не прочитаны: " + e.getMessage());
        }
        ObjectMapper mapper = new ObjectMapper();
        List<GroupData> value = mapper.readValue(json, new TypeReference<List<GroupData>>() {});
        result.addAll(value);
        return result;
    }

    public static List<GroupData> negativeGroupProvider() {
        var result = new ArrayList<GroupData>(List.of(new GroupData("", "group name'", "", "")));
        return result;
    }

    public static Stream<GroupData> singleRandomGroup() {
        Supplier<GroupData> randomGroup = () -> new GroupData()
                .withName(CommonFunctions.randomString(10))
                .withHeader(CommonFunctions.randomString(20))
                .withFooter(CommonFunctions.randomString(30));

        return Stream.generate(randomGroup).limit(3);
    }


    @ParameterizedTest
    @MethodSource("singleRandomGroup")
    public void canCreateMultiplyGroups(GroupData group) {
        List<GroupData> oldGroups = app.hbm().getGroupList();
        app.groups().createGroup(group);
        List<GroupData> newGroups = app.hbm().getGroupList();
        Comparator<GroupData> compareById = (o1, o2) -> {
            return Integer.compare(Integer.parseInt(o1.id()), Integer.parseInt(o2.id()));
        };
        newGroups.sort(compareById);
        List<GroupData> expectedList = new ArrayList<>(oldGroups);
        expectedList.add(group.withId(newGroups.getLast().id()));
        expectedList.sort(compareById);
        Assertions.assertEquals(expectedList, newGroups);

        var newUiGroups = app.groups().getList(); //проверка на соответсвие списка групп с UI списку из БД
        newUiGroups.sort(compareById);
        var bdGroups = new ArrayList<GroupData>();
        for(var bdValue : newGroups) {
            bdGroups.add(new GroupData().withId(bdValue.id()).withName(bdValue.name()));
        }
        Assertions.assertEquals(bdGroups, newUiGroups);
    }

    @ParameterizedTest
    @MethodSource("negativeGroupProvider")
    public void cannotCreateGroup(GroupData group) {
        List<GroupData> oldGroups = app.hbm().getGroupList();
        app.groups().createGroup(group);
        List<GroupData> newGroups = app.hbm().getGroupList();
        Assertions.assertEquals(oldGroups, newGroups);
    }
}
