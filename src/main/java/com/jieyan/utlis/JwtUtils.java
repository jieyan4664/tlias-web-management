package com.jieyan.utlis;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

public class JwtUtils {
    
    private static final String SIGNING_KEY = "tlias-web-management-jwt-secret-key-2026";
    private static final long EXPIRATION_TIME = 7 * 24 * 60 * 60 * 1000L; // 7天
    
    /**
     * 生成JWT令牌
     */
    public static String generateJwt(Map<String, Object> claims) {
        SecretKey key = Keys.hmacShaKeyFor(SIGNING_KEY.getBytes(StandardCharsets.UTF_8));
        
        return Jwts.builder()
                .setClaims(claims)
                .signWith(key, SignatureAlgorithm.HS256)
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .compact();
    }
    
    /**
     * 解析JWT令牌
     */
    public static Claims parseJwt(String jwt) {
        SecretKey key = Keys.hmacShaKeyFor(SIGNING_KEY.getBytes(StandardCharsets.UTF_8));
        
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(jwt)
                .getBody();
    }
    
    /**
     * 从JWT令牌中获取用户ID
     */
    public static Integer getUserId(String jwt) {
        Claims claims = parseJwt(jwt);
        return (Integer) claims.get("id");
    }
}
