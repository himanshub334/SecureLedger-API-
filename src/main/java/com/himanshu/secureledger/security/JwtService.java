package com.himanshu.secureledger.security;
import com.himanshu.secureledger.model.AppUser;import io.jsonwebtoken.*;import io.jsonwebtoken.security.Keys;import org.springframework.beans.factory.annotation.Value;import org.springframework.stereotype.Service;import javax.crypto.SecretKey;import java.util.*;import java.time.Instant;
@Service public class JwtService {
 private final SecretKey key;private final long minutes;
 public JwtService(@Value("${security.jwt.secret}") String secret,@Value("${security.jwt.access-minutes:10}") long m){if(secret==null||secret.isBlank())throw new IllegalStateException("JWT_SECRET required");byte[] b;try{b=Base64.getDecoder().decode(secret);}catch(Exception e){throw new IllegalStateException("JWT_SECRET must be base64");}if(b.length<32)throw new IllegalStateException("JWT_SECRET must be at least 32 bytes");key=Keys.hmacShaKeyFor(b);minutes=m;}
 public String issue(AppUser u){Instant n=Instant.now();return Jwts.builder().subject(u.getId().toString()).claim("role",u.getRole().name()).issuedAt(Date.from(n)).expiration(Date.from(n.plusSeconds(minutes*60))).signWith(key).compact();}
 public Jws<Claims> parse(String t){return Jwts.parser().verifyWith(key).build().parseSignedClaims(t);}
}
