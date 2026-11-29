package com.himanshu.secureledger.model;
import jakarta.persistence.*;import java.math.BigDecimal;
@Entity @Table(name="accounts")
public class Account {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="owner_id",nullable=false) private AppUser owner;
 @Column(name="account_number",nullable=false,unique=true) private String accountNumber;
 @Column(nullable=false,length=3) private String currency;
 @Column(nullable=false,precision=19,scale=2) private BigDecimal balance=BigDecimal.ZERO;
 protected Account(){}
 public Account(AppUser u,String n,String c){owner=u;accountNumber=n;currency=c;}
 public Long getId(){return id;} public AppUser getOwner(){return owner;} public String getAccountNumber(){return accountNumber;} public String getCurrency(){return currency;} public BigDecimal getBalance(){return balance;}
 public void debit(BigDecimal n){balance=balance.subtract(n);} public void credit(BigDecimal n){balance=balance.add(n);}
}
