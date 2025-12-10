package dev.bogdanjovanovic.springdatajdbcaudit.repository;

import dev.bogdanjovanovic.springdatajdbcaudit.model.Users;
import org.springframework.data.repository.Repository;

public interface UserRepository extends Repository<Users, Long> {

  void saveAll(Iterable<Users> users);

}
