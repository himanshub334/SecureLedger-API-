package com.himanshu.secureledger.repo;
import jakarta.persistence.*;import java.time.Instant;import com.himanshu.secureledger.model.AppUser;
@Entity @Table(name="refresh_tokens")
public class RefreshToken {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="user_id",nullable=false) private AppUser user;
 @Column(name="token_hash",nullable=false,unique=true) private String tokenHash;
 @Column(name="expires_at",nullable=false) private Instant expiresAt;@Column(nullable=false) private boolean revoked=false;
 protected RefreshToken(){} public RefreshToken(AppUser u,String h,Instant e){user=u;tokenHash=h;expiresAt=e;}
 public AppUser getUser(){return user;}public Instant getExpiresAt(){return expiresAt;}public boolean isRevoked(){return revoked;}public void revoke(){revoked=true;}
}
