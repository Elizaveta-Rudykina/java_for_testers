package ru.stqa.addressbook.manager.hbm;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "group_list")
public class GroupRecord {

    @Id
    @Column(name = "group_id")     //аннотация для ключа таблицы
    public int id;
    @Column(name = "group_name")   //пишем соответсвие переменной названию столбца
    public String name;            //если название перемен совпадает с названием колонки, то аннотация не нужна
    @Column(name = "group_header")
    public String header;
    @Column(name = "group_footer")
    public String footer;
}
