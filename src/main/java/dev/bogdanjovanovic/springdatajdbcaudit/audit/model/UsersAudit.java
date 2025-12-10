package dev.bogdanjovanovic.springdatajdbcaudit.audit.model;

import dev.bogdanjovanovic.springdatajdbcaudit.model.Users;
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
@Table
public class UsersAudit {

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

  public static UsersAudit from(final Users users) {
    return UsersAudit.builder()
        .userId(users.getUserId())
        .email(users.getEmail())
        .password(users.getPassword())
        .build();
  }

}
