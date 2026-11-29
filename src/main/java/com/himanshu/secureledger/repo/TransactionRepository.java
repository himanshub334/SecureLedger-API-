package com.himanshu.secureledger.repo;
import com.himanshu.secureledger.model.LedgerTransaction;import org.springframework.data.jpa.repository.JpaRepository;import java.util.List;
public interface TransactionRepository extends JpaRepository<LedgerTransaction,Long>{List<LedgerTransaction> findTop100ByAccountIdOrderByCreatedAtDesc(Long id);}
