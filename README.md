## Database Table Auditing

One of the approaches to implement table auditing is _Shadow History_. The idea is to make a copy of the main table being audited and store a historic data in that audit table.

If row is inserted in the main table, nothing gets saved in the audit table.

If record is updated in the main table then the original record gets added as a new row in the audit table.

If record is deleted from the main table, the data is removed from the main table. Before the delete happens, the row that is going to be deleted is inserted in the audit table (soft delete).

Spring Data allows us to register event listeners, such as `onBeforeSave` and `onBeforeDelete`, by extending a class `AbstractRelationalEventListener<T>`.

`SpringAuditorAware` component is registered by implementing `AuditorAware<ID>` interface that will return user ID that is making changes to the database records. This will allow us to have a auditing fields `@CreatedBy` and `@LastModifiedBy` on the auditing entities/tables:

```java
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

}
```

## Pros & Cons

Pros
- Performance of selecting live records is unchanged because historic data is stored in a separate table.
- Easily manage historical records, like migration. It can be done just from one table.

Cons
- Need to combine two tables to see what data has changed.
- Whenever original table structure is changed it has to be done the same in the audit table.

## Alternatives

There are other alternatives like _Live History_ and _Generic Audit Table_ each having its own pros and cons.
