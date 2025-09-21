package com.lawyou.dashboard.config.securityConfig.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.joda.time.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

import static com.lawyou.dashboard.constants.DateTimeConstants.INDIAN_TIMEZONE_ID;

@Component
public class JwtUtil {

    @Value("${jwt.secret.key}")
    private String secreteKey;

    public String generateToken(String email, List<String> roles) {
        DateTime currentTime = DateTime.now().withZone(DateTimeZone.forID(INDIAN_TIMEZONE_ID));
        DateTime expiryTime = currentTime.plusHours(9);

        return Jwts.builder()
                .claim("email", email)
                .claim("roles", roles)
                .setIssuedAt(currentTime.toDate())
                .setExpiration(expiryTime.toDate())
                .signWith(SignatureAlgorithm.HS256, secreteKey)
                .compact();
    }

    public boolean isValidToken(String token, String userName) {
        final String extractedEmail = extractEmail(token);
        return (userName.equalsIgnoreCase(extractedEmail) && !isTokenExpired(token));
    }

    public boolean isTokenExpired(String token) {
        final Date expiration = Jwts.parser()
                .setSigningKey(secreteKey)
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();

        return expiration.before(new Date());
    }

    public String extractEmail(String token) {
        return Jwts.parser()
                .setSigningKey(secreteKey)
                .parseClaimsJws(token)
                .getBody()
                .get("email", String.class);
    }
}
