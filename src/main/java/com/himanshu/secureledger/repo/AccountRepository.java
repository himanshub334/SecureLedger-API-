package com.himanshu.secureledger.repo;
import com.himanshu.secureledger.model.Account;import org.springframework.data.jpa.repository.*;import org.springframework.data.repository.query.Param;import jakarta.persistence.LockModeType;import java.util.*;
public interface AccountRepository extends JpaRepository<Account,Long>{
 List<Account> findByOwnerId(Long id);Optional<Account> findByIdAndOwnerId(Long id,Long owner);
 @Lock(LockModeType.PESSIMISTIC_WRITE) @Query("select a from Account a where a.id=:id") Optional<Account> lockById(@Param("id") Long id);
}
