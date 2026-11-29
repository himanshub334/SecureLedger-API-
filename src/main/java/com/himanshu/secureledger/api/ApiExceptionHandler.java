package com.himanshu.secureledger.api;
import org.springframework.http.*;import org.springframework.web.bind.annotation.*;import java.time.Instant;import java.util.Map;
@RestControllerAdvice public class ApiExceptionHandler {
 @ExceptionHandler(NoSuchElementException.class) ResponseEntity<?> missing(){return body(HttpStatus.NOT_FOUND,"RESOURCE_NOT_FOUND","Requested resource was not found");}
 @ExceptionHandler(SecurityException.class) ResponseEntity<?> forbidden(){return body(HttpStatus.FORBIDDEN,"FORBIDDEN","Access denied");}
 @ExceptionHandler(IllegalArgumentException.class) ResponseEntity<?> invalid(IllegalArgumentException e){return body(HttpStatus.BAD_REQUEST,"INVALID_REQUEST",e.getMessage());}
 @ExceptionHandler(Exception.class) ResponseEntity<?> generic(){return body(HttpStatus.INTERNAL_SERVER_ERROR,"INTERNAL_ERROR","Unexpected error");}
 private ResponseEntity<?> body(HttpStatus s,String c,String m){return ResponseEntity.status(s).body(Map.of("timestamp",Instant.now().toString(),"status",s.value(),"code",c,"message",m));}
}
