package dev.bogdanjovanovic.springdatajdbcaudit;

import static org.assertj.core.api.Assertions.assertThat;

import dev.bogdanjovanovic.springdatajdbcaudit.model.User;
import dev.bogdanjovanovic.springdatajdbcaudit.repository.UserRepository;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.test.jdbc.JdbcTestUtils;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class ApplicationTests {

  @Autowired
  UserRepository userRepository;
  @Autowired
  JdbcClient jdbcClient;

  @BeforeEach
  void beforeEach() {
    JdbcTestUtils.deleteFromTables(jdbcClient, "users");
    JdbcTestUtils.deleteFromTables(jdbcClient, "users_audit");
  }

  @Test
  void saveUsers() {
    final var user1 = User.builder()
        .userId(null)
        .email("johndoe@email.com")
        .password("password")
        .build();
    final var user2 = User.builder()
        .userId(null)
        .email("janedoe@email.com")
        .password("password")
        .build();
    userRepository.saveAll(List.of(user1, user2));
    assertThat(JdbcTestUtils.countRowsInTable(jdbcClient, "users_audit")).isEqualTo(0);
  }

  @Test
  void updateUser() {
    final var user1 = User.builder()
        .userId(null)
        .email("johndoe@email.com")
        .password("password")
        .build();
    final var user2 = User.builder()
        .userId(null)
        .email("janedoe@email.com")
        .password("password")
        .build();
    userRepository.saveAll(List.of(user1, user2));
    user2.setEmail("janedoe1@email.com");
    userRepository.save(user2);
    assertThat(JdbcTestUtils.countRowsInTable(jdbcClient, "users_audit")).isEqualTo(1);
  }

  @Test
  void deleteUser() {
    final var user1 = User.builder()
        .userId(null)
        .email("johndoe@email.com")
        .password("password")
        .build();
    final var user2 = User.builder()
        .userId(null)
        .email("janedoe@email.com")
        .password("password")
        .build();
    userRepository.saveAll(List.of(user1, user2));
    userRepository.deleteByUserId(user2.getUserId());
    assertThat(JdbcTestUtils.countRowsInTable(jdbcClient, "users_audit")).isEqualTo(1);
  }

}
