package com.himanshu.secureledger.api;
import com.himanshu.secureledger.service.AuthService;import jakarta.validation.Valid;import jakarta.validation.constraints.*;import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth") public class AuthController {
 private final AuthService auth;public AuthController(AuthService a){auth=a;}
 @PostMapping("/register") public AuthService.AuthResponse register(@Valid @RequestBody Register r){return auth.register(r.email(),r.password(),r.fullName());}
 @PostMapping("/login") public AuthService.AuthResponse login(@Valid @RequestBody Login r){return auth.login(r.email(),r.password());}
 @PostMapping("/refresh") public AuthService.AuthResponse refresh(@RequestBody Token r){return auth.refresh(r.refreshToken());}
 @PostMapping("/logout") public void logout(@RequestBody Token r){auth.logout(r.refreshToken());}
 public record Register(@Email @NotBlank String email,@Size(min=12,max=72) String password,@NotBlank @Size(max=120) String fullName){} public record Login(@Email @NotBlank String email,@NotBlank String password){} public record Token(@NotBlank String refreshToken){}
}
