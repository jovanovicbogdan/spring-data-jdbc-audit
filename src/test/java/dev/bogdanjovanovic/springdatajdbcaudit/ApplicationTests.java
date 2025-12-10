package dev.bogdanjovanovic.springdatajdbcaudit;

import static org.assertj.core.api.Assertions.assertThat;

import dev.bogdanjovanovic.springdatajdbcaudit.audit.model.UsersAudit;
import dev.bogdanjovanovic.springdatajdbcaudit.model.Users;
import dev.bogdanjovanovic.springdatajdbcaudit.repository.UserRepository;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.relational.core.mapping.DefaultNamingStrategy;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.test.jdbc.JdbcTestUtils;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class ApplicationTests {

  @Autowired
  UserRepository userRepository;
  @Autowired
  JdbcClient jdbcClient;

  DefaultNamingStrategy namingStrategy = new DefaultNamingStrategy();

  @Test
  void saveUser() {
    final var user1 = Users.builder()
        .userId(null)
        .email("johndoe@email.com")
        .password("password")
        .build();
    final var user2 = Users.builder()
        .userId(null)
        .email("janedoe@email.com")
        .password("password")
        .build();
    userRepository.saveAll(List.of(user1, user2));
    assertThat(JdbcTestUtils.countRowsInTable(jdbcClient,
        namingStrategy.getTableName(UsersAudit.class))).isEqualTo(2);
  }

}
