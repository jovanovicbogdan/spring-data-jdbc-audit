package dev.bogdanjovanovic.springdatajdbcaudit.audit.listener;

import dev.bogdanjovanovic.springdatajdbcaudit.audit.model.DbOperation;
import dev.bogdanjovanovic.springdatajdbcaudit.audit.model.UsersAudit;
import dev.bogdanjovanovic.springdatajdbcaudit.audit.repository.UserAuditRepository;
import dev.bogdanjovanovic.springdatajdbcaudit.model.Users;
import lombok.RequiredArgsConstructor;
import org.springframework.data.relational.core.conversion.DbAction;
import org.springframework.data.relational.core.mapping.event.AbstractRelationalEventListener;
import org.springframework.data.relational.core.mapping.event.AfterSaveEvent;
import org.springframework.data.relational.core.mapping.event.BeforeDeleteEvent;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserAuditListener extends AbstractRelationalEventListener<Users> {

  private final UserAuditRepository userAuditRepository;

  @Override
  protected void onAfterSave(final AfterSaveEvent<Users> event) {
    event.getAggregateChange().forEachAction(dbAction -> {
      final var user = event.getEntity();
      final var userAudit = UsersAudit.from(user);
      if (dbAction instanceof DbAction.InsertRoot<?>
          || dbAction instanceof DbAction.BatchInsertRoot<?>) {
        userAudit.setOperation(DbOperation.INSERT);
      }
      if (dbAction instanceof DbAction.UpdateRoot<?>) {
        userAudit.setOperation(DbOperation.UPDATE);
      }
      userAuditRepository.save(userAudit);
    });
  }

  @Override
  protected void onBeforeDelete(final BeforeDeleteEvent<Users> event) {
    event.getAggregateChange().forEachAction(dbAction -> {
      final var user = event.getEntity();
      if (user == null) {
        return;
      }
      final var userAudit = UsersAudit.from(user);
      if (dbAction instanceof DbAction.DeleteRoot<?>) {
        userAudit.setOperation(DbOperation.DELETE);
      }
      userAuditRepository.save(userAudit);
    });
  }

}
