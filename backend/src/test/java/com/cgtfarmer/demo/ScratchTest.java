package com.cgtfarmer.demo;

import com.cgtfarmer.demo.entity.User;
import com.cgtfarmer.demo.repository.UserRepository;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ScratchTest {

  private final UserRepository repository;

  @Autowired
  public ScratchTest(UserRepository repository) {
    this.repository = repository;
  }

  @Test
  void test1() {
    User u = this.repository
        .findById(UUID.fromString("337aaa95-3722-4abe-9bb2-3a51bbf2c5a0"));

    System.out.println("--- 000 ---");

    System.out.println(u);
  }

  @Test
  void test2() {
    List<User> users = this.repository.findAll();

    System.out.println("--- 000 ---");

    System.out.println(users.size());
  }

  @Test
  void test3() {
    User user = User.builder()
        .firstName("John")
        .lastName("Doe")
        .age(33)
        .weight(187.5f)
        .smoker(true)
        .build();

    User result = this.repository.create(user);

    System.out.println(result);
  }

  @Test
  void test4() {
    User user = User.builder()
        .id(UUID.fromString("7a285cd7-7c08-4014-9a41-5fa284ed81ee"))
        .firstName("Blah2")
        .lastName("Doe")
        .age(33)
        .weight(187.5f)
        .smoker(true)
        .build();

    User result = this.repository.update(user);

    System.out.println(result);
  }

  @Test
  void test5() {
    UUID id = UUID.fromString("6b544cd9-6a95-4563-9115-5143e375a3a6");

    boolean result = this.repository.destroy(id);

    System.out.println(result);
  }
}
