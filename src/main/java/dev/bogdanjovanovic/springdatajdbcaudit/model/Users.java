package dev.bogdanjovanovic.springdatajdbcaudit.model;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Builder
@Table
public class Users {

  @Id
  private Long userId;
  private String email;
  private String password;
  @Version
  private Integer version;

}
