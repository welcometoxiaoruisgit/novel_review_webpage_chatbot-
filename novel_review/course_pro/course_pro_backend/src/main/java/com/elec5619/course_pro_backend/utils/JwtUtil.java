package com.elec5619.course_pro_backend.utils;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    private static final String SECRET_KEY = "Xjs8$N28js!Jds93@Djd3k4$Njs9lDks"; // 请设置为安全的密钥
    private static final long EXPIRATION_TIME =  1000 * 60 * 60 * 24 * 3; // 10小时


    // 将字符串密钥转换为 SecretKey
    private static Key getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    public static String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256) // 使用静态 getSigningKey 方法
                .compact();
    }
    // 验证 Token
    public boolean validateToken(String token, String username) {
        String tokenUsername = extractUsername(token);
        return (username.equals(tokenUsername) && !isTokenExpired(token));
    }

    // 提取 Token 中的用户名
    public String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY) // 设置签名密钥
                .build() // 构建 parser
                .parseClaimsJws(token) // 解析 Token
                .getBody() // 获取 Token 的主体
                .getSubject(); // 提取用户名
    }

    // 判断 Token 是否过期
    public boolean isTokenExpired(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey()) // 使用非静态或静态密钥方法
                .build() // 构建解析器
                .parseClaimsJws(token) // 解析 Token
                .getBody() // 获取 Token 的 Claims 部分
                .getExpiration() // 获取 Token 的过期时间
                .before(new Date()); // 检查是否过期
    }
}