package com.himanshu.secureledger.api;
import com.himanshu.secureledger.service.AccountService;import jakarta.validation.Valid;import org.springframework.security.core.Authentication;import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/transfers") public class TransferController {
 private final AccountService s;public TransferController(AccountService s){this.s=s;}
 @PostMapping public AccountService.TransferView transfer(Authentication a,@RequestHeader(value="Idempotency-Key",required=false)String key,@Valid @RequestBody AccountService.TransferRequest r){return s.transfer((Long)a.getPrincipal(),key,r);}
}
