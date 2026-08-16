package com.projectlearn.utilities;

import com.projectlearn.models.domain.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

public class JwtUtil {

    public static String generateJwtToken(User user, String secretKey, String issuer, String audience) {
        SecretKey key = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + 2 * 60 * 60 * 1000);
        return Jwts.builder()
                .issuer(issuer)
                .audience().add(audience).and()
                .subject(user.getUsername())
                .claim("fullName", user.getFullName() != null ? user.getFullName() : "")
                .claim("nameIdentifier", user.getId())
                .issuedAt(now)
                .expiration(expiryDate)
                .signWith(key)
                .compact();
    }

    // --- BỔ SUNG CÁC HÀM GIẢI MÃ VÀ KIỂM TRA TOKEN ---
    public static Claims extractAllClaims(String token, String secretKey) {
        SecretKey key = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public static String extractUsername(String token, String secretKey) {
        return extractAllClaims(token, secretKey).getSubject();
    }

    public static boolean isTokenValid(String token, String secretKey) {
        try {
            extractAllClaims(token, secretKey);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}