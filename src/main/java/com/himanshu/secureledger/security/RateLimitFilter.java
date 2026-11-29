package com.himanshu.secureledger.security;
import jakarta.servlet.*;import jakarta.servlet.http.*;import org.springframework.stereotype.Component;import org.springframework.web.filter.OncePerRequestFilter;import java.io.IOException;import java.util.concurrent.*;import java.util.concurrent.atomic.AtomicInteger;
@Component public class RateLimitFilter extends OncePerRequestFilter {
 private final ConcurrentHashMap<String,Counter> counts=new ConcurrentHashMap<>();
 protected void doFilterInternal(HttpServletRequest r,HttpServletResponse s,FilterChain c)throws ServletException,IOException{String p=r.getRequestURI();if(!(p.startsWith("/api/auth/login")||p.startsWith("/api/transfers"))){c.doFilter(r,s);return;}long now=System.currentTimeMillis();Counter x=counts.compute(r.getRemoteAddr(),(k,v)->v==null||now-v.start>60000?new Counter(now):v);if(x.n.incrementAndGet()>30){s.setStatus(429);s.setContentType("application/json");s.getWriter().write("{\"code\":\"RATE_LIMITED\"}");return;}c.doFilter(r,s);}
 private static class Counter{final long start;final AtomicInteger n=new AtomicInteger();Counter(long s){start=s;}}
}
