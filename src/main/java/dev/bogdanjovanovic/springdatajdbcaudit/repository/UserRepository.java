package dev.bogdanjovanovic.springdatajdbcaudit.repository;

import dev.bogdanjovanovic.springdatajdbcaudit.model.User;
import java.util.Optional;
import org.springframework.data.repository.Repository;

public interface UserRepository extends Repository<User, Long> {

  void save(User user);

  void saveAll(Iterable<User> users);

  Optional<User> findByUserId(Long userId);

  void deleteByUserId(Long userId);

}
