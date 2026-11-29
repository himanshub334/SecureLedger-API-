package com.himanshu.secureledger.model;
import jakarta.persistence.*;import java.math.BigDecimal;import java.time.Instant;
@Entity @Table(name="ledger_transactions")
public class LedgerTransaction {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="account_id",nullable=false) private Account account;
 @Column(name="counterparty_account_id") private Long counterpartyAccountId;
 @Column(nullable=false) private String type;@Column(nullable=false,precision=19,scale=2) private BigDecimal amount;@Column(nullable=false,length=3) private String currency;private String description;
 @Column(name="created_at",insertable=false,updatable=false) private Instant createdAt;
 protected LedgerTransaction(){}
 public LedgerTransaction(Account a,Long cp,String t,BigDecimal n,String c,String d){account=a;counterpartyAccountId=cp;type=t;amount=n;currency=c;description=d;}
 public Long getId(){return id;}public String getType(){return type;}public BigDecimal getAmount(){return amount;}public String getCurrency(){return currency;}public String getDescription(){return description;}public Instant getCreatedAt(){return createdAt;}
}
