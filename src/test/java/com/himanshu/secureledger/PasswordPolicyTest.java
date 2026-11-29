package com.himanshu.secureledger;
import org.junit.jupiter.api.Test;import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;import static org.junit.jupiter.api.Assertions.*;
class PasswordPolicyTest {@Test void passwordIsHashedAndVerified(){var e=new BCryptPasswordEncoder(10);String h=e.encode("Long-password-test!");assertNotEquals("Long-password-test!",h);assertTrue(e.matches("Long-password-test!",h));assertFalse(e.matches("incorrect",h));}}
