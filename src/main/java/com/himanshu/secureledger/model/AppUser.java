package com.himanshu.secureledger.model;
import jakarta.persistence.*;
@Entity @Table(name="app_users")
public class AppUser {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true,length=190) private String email;
 @Column(name="password_hash",nullable=false) private String passwordHash;
 @Column(name="full_name",nullable=false) private String fullName;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private Role role=Role.CUSTOMER;
 protected AppUser(){}
 public AppUser(String e,String p,String n){email=e;passwordHash=p;fullName=n;}
 public Long getId(){return id;} public String getEmail(){return email;} public String getPasswordHash(){return passwordHash;} public Role getRole(){return role;}
}
