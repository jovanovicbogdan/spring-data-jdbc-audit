package dev.bogdanjovanovic.springdatajdbcaudit.audit.listener;

import dev.bogdanjovanovic.springdatajdbcaudit.audit.model.DbOperation;
import dev.bogdanjovanovic.springdatajdbcaudit.audit.model.UserAudit;
import dev.bogdanjovanovic.springdatajdbcaudit.audit.repository.UserAuditRepository;
import dev.bogdanjovanovic.springdatajdbcaudit.model.User;
import dev.bogdanjovanovic.springdatajdbcaudit.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.relational.core.conversion.DbAction;
import org.springframework.data.relational.core.mapping.event.AbstractRelationalEventListener;
import org.springframework.data.relational.core.mapping.event.BeforeDeleteEvent;
import org.springframework.data.relational.core.mapping.event.BeforeSaveEvent;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserAuditListener extends AbstractRelationalEventListener<User> {

  private final UserRepository userRepository;
  private final UserAuditRepository userAuditRepository;

  @Override
  protected void onBeforeSave(final BeforeSaveEvent<User> event) {
    event.getAggregateChange().forEachAction(dbAction -> {
      if (dbAction instanceof DbAction.UpdateRoot<?>) {
        final var newUser = event.getEntity();
        final var userId = newUser.getUserId();
        final var oldUserRecord = userRepository.findByUserId(userId).orElseThrow(
            () -> new RuntimeException(
                String.format("User with id '%s' not found.", userId)));
        final var userAudit = UserAudit.from(oldUserRecord);
        userAudit.setOperation(DbOperation.UPDATE);
        userAuditRepository.save(userAudit);
      }
    });
  }

  @Override
  protected void onBeforeDelete(final BeforeDeleteEvent<User> event) {
    event.getAggregateChange().forEachAction(dbAction -> {
      final var user = event.getEntity();
      if (user == null) {
        return;
      }
      final var userAudit = UserAudit.from(user);
      if (dbAction instanceof DbAction.DeleteRoot<?>) {
        userAudit.setOperation(DbOperation.DELETE);
        userAuditRepository.save(userAudit);
      }
    });
  }

}
