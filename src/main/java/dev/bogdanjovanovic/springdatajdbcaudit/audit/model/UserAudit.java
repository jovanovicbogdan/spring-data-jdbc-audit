package dev.bogdanjovanovic.springdatajdbcaudit.audit.model;

import dev.bogdanjovanovic.springdatajdbcaudit.model.User;
import java.time.LocalDateTime;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.annotation.Version;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Builder
@Table("users_audit")
public class UserAudit {

  @Id
  private Long userId;
  private String email;
  private String password;
  private DbOperation operation;
  @Version
  private Integer version;
  @CreatedBy
  private Long createdBy;
  @CreatedDate
  private LocalDateTime createdAt;
  @LastModifiedBy
  private Long modifiedBy;
  @LastModifiedDate
  private LocalDateTime modifiedAt;

  public static UserAudit from(final User user) {
    return UserAudit.builder()
        .userId(user.getUserId())
        .email(user.getEmail())
        .password(user.getPassword())
        .build();
  }

}
