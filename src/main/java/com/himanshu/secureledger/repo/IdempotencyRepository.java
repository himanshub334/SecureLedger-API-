package com.himanshu.secureledger.repo;
import org.springframework.data.jpa.repository.JpaRepository;import java.util.Optional;
public interface IdempotencyRepository extends JpaRepository<IdempotencyRecord,Long>{Optional<IdempotencyRecord> findByUserIdAndKey(Long userId,String key);}
