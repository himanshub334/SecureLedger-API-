package com.himanshu.secureledger.api;
import com.himanshu.secureledger.service.AccountService;import jakarta.validation.Valid;import jakarta.validation.constraints.Pattern;import org.springframework.security.core.Authentication;import org.springframework.web.bind.annotation.*;import java.util.List;
@RestController @RequestMapping("/api/accounts") public class AccountController {
 private final AccountService s;public AccountController(AccountService s){this.s=s;}
 @PostMapping public AccountService.AccountView create(Authentication a,@Valid @RequestBody Create r){return s.create((Long)a.getPrincipal(),r.currency());}
 @GetMapping public List<AccountService.AccountView> list(Authentication a){return s.list((Long)a.getPrincipal());}
 @GetMapping("/{id}/transactions") public List<AccountService.TxView> history(Authentication a,@PathVariable Long id){return s.history((Long)a.getPrincipal(),id);}
 public record Create(@Pattern(regexp="[A-Z]{3}") String currency){}
}
