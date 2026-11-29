package com.himanshu.secureledger.repo;
import jakarta.persistence.*;
@Entity @Table(name="idempotency_records",uniqueConstraints=@UniqueConstraint(columnNames={"user_id","idempotency_key"}))
public class IdempotencyRecord {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="user_id",nullable=false) private Long userId;@Column(name="idempotency_key",nullable=false) private String key;
 @Column(name="response_body",nullable=false,columnDefinition="TEXT") private String body;
 protected IdempotencyRecord(){} public IdempotencyRecord(Long u,String k,String b){userId=u;key=k;body=b;}
}
