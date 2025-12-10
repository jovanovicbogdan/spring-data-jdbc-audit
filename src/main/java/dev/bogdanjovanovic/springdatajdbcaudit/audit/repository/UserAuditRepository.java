package dev.bogdanjovanovic.springdatajdbcaudit.audit.repository;

import dev.bogdanjovanovic.springdatajdbcaudit.audit.model.UsersAudit;
import org.springframework.data.repository.Repository;

public interface UserAuditRepository extends Repository<UsersAudit, Long> {

  void save(UsersAudit usersAudit);

}
