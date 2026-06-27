package com.payroll.employee.service;
import com.payroll.employee.entity.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.nio.charset.StandardCharsets;
import java.util.Date;
@Service
public class JwtService {
  @Value("${jwt.secret}") private String secret;
  @Value("${jwt.expiration}") private long expiration;
  public String generate(User user) {
    Date now = new Date();
    return Jwts.builder().setSubject(user.getUsername()).claim("empId", user.getEmpId()).claim("role", user.getRole()).setIssuedAt(now).setExpiration(new Date(now.getTime() + expiration)).signWith(Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)), SignatureAlgorithm.HS256).compact();
  }
  public long expiration() { return expiration; }
}
