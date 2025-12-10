package dev.bogdanjovanovic.springdatajdbcaudit.audit.repository;

import dev.bogdanjovanovic.springdatajdbcaudit.audit.model.UserAudit;
import org.springframework.data.repository.Repository;

public interface UserAuditRepository extends Repository<UserAudit, Long> {

  void save(UserAudit userAudit);

}
