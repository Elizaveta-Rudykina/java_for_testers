package ru.stqa.addressbook.tests;

import io.qameta.allure.Allure;
import ru.stqa.addressbook.manager.HibernateHelper;
import ru.stqa.addressbook.model.GroupData;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class GroupRemovalTests extends TestBase {

  @Test
  public void canRemoveGroup() {
    Allure.step("Checking precondition", step -> {
      if (app.hbm().getGroupCount() == 0) {
          app.hbm().createGroup(new GroupData("", "group name", "group header", "group footer"));
      }
    });

    List<GroupData> oldGroups = app.hbm().getGroupList();
    int index = new Random().nextInt(oldGroups.size());
    app.groups().removeGroup(oldGroups.get(index));
    List<GroupData> newGroups = app.hbm().getGroupList();
    List<GroupData> expectedList = new ArrayList<>(oldGroups);
    expectedList.remove(index);

    Allure.step("Validating result", step -> {
      Assertions.assertEquals(expectedList, newGroups);
    });
  }

  @Test
  void canRemoveAllGroupsAtOnce() {
    if (app.hbm().getGroupCount() == 0) {
      app.hbm().createGroup(new GroupData().withName("Group name").withHeader("Group header").withFooter("Group footer"));
    }
    app.groups().removeAllGroups();
    Assertions.assertEquals(0, app.hbm().getGroupCount());
  }
}
