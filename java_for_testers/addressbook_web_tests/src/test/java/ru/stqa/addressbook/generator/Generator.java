package ru.stqa.addressbook.generator;


import com.beust.jcommander.JCommander;
import com.beust.jcommander.Parameter;
import com.fasterxml.jackson.dataformat.yaml.YAMLMapper;
import ru.stqa.addressbook.model.ContactData;
import ru.stqa.addressbook.model.GroupData;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.dataformat.xml.XmlMapper;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static ru.stqa.addressbook.common.CommonFunctions.randomDayOfMonth;
import static ru.stqa.addressbook.common.CommonFunctions.randomMonth;
import static ru.stqa.addressbook.common.CommonFunctions.randomYear;
import static ru.stqa.addressbook.common.CommonFunctions.randomString;
import static ru.stqa.addressbook.common.CommonFunctions.randomPath;

public class Generator {

    @Parameter(names={"--type", "-t"})
    String type;

    @Parameter(names={"--output", "-o"})
    String output;

    @Parameter(names={"--format", "-f"})
    String format;

    @Parameter(names={"--count", "-c"})
    int count;

    public static void main(String[] args) {
        var generator = new Generator();
        JCommander.newBuilder() //парсер, который будет анализировать командную строку, ему передаются аргументы main
                .addObject(generator)
                .build()
                .parse(args);
        generator.run();
    }

    private void run() {
        var data = generate();
        save(data);
    }
    private Object generate() {
        if(type.equals("groups")) {
            return generateGroups();
        } else if(type.equals("contacts")){
            return generateContacts();
        } else{
            throw new IllegalArgumentException("Unknown type: " + type);
        }
    }

    private void save(Object data) {
        switch (format) {
            case "json" -> {
                ObjectMapper mapper = JsonMapper.builder() //маппер через builder, чтобы можно было добавить конфигурацию
                        .enable(SerializationFeature.INDENT_OUTPUT) //конфиг, который делает json более читабельным
                        .build();
                String json = mapper.writeValueAsString(data); //разные способы, этот - с использованием потоков ввод-выв

                try (FileWriter writer = new FileWriter(output)) {
                    writer.write(json);
                } catch (IOException e) {
                    System.err.println("Данные не записаны в файл: " + e.getMessage());
                }
            }
            case "yaml" -> {
                var mapper = new YAMLMapper();
                try {
                    mapper.writeValue(new File(output), data); //этот - чисто с использованием jackson, он сам всё делает
                } catch (IOException e) {
                    System.err.println("Данные не записаны в файл: " + e.getMessage());
                }
            }
            case "xml" -> { //если использовать xml, то в тесте нужно заменить объект mapper на XmlMapper
                var mapper = new XmlMapper();
                mapper.writeValue(new File(output), data);
            }
            default -> throw new IllegalArgumentException("Unknown format: " + format);
        }
    }

    private Object generateData(Supplier<Object> dataSupplier) {
        return Stream.generate(dataSupplier).limit(count).collect(Collectors.toList());
    }

    private Object generateGroups() {
        return generateData(() -> new GroupData()
                .withName(randomString(10))
                .withHeader(randomString(15))
                .withFooter(randomString(15)));
    }

    private Object generateContacts() {
        return generateData(() -> new ContactData("", randomString(10), randomString(10),
                randomString(10), randomPath("src/test/resources/images"), randomString(10),
                "", randomString(10), randomString(10), randomString(10), "",
                randomString(10), randomString(10), randomDayOfMonth(), randomMonth(), randomYear(), ""));
    }
}
