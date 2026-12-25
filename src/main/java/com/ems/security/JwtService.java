package com.ems.security;


import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;



@Service
public class JwtService {


    @Value("${jwt.secret}")
    private String secretKey;


    @Value("${jwt.expiration}")
    private long jwtExpiration;




    /*
     * Generate JWT token using Employee email
     */
    public String generateToken(String email) {


        Map<String, Object> claims = new HashMap<>();


        return createToken(
                claims,
                email
        );

    }





    /*
     * Create JWT Token
     */
    private String createToken(
            Map<String, Object> claims,
            String email) {


        return Jwts.builder()

                .setClaims(claims)

                .setSubject(email)

                .setIssuedAt(
                        new Date(System.currentTimeMillis())
                )

                .setExpiration(
                        new Date(
                                System.currentTimeMillis()
                                + jwtExpiration
                        )
                )

                .signWith(
                        getSigningKey()
                )

                .compact();

    }





    /*
     * Extract Employee email from JWT
     */
    public String extractUsername(String token) {


        return extractClaim(
                token,
                Claims::getSubject
        );

    }





    /*
     * Extract specific claim
     */
    private <T> T extractClaim(
            String token,
            Function<Claims, T> resolver) {


        Claims claims =
                extractAllClaims(token);


        return resolver.apply(claims);

    }





    /*
     * Extract all claims from JWT
     */
    private Claims extractAllClaims(String token) {


        return Jwts.parserBuilder()

                .setSigningKey(
                        getSigningKey()
                )

                .build()

                .parseClaimsJws(token)

                .getBody();

    }





    /*
     * Generate Secret Key
     */
    private SecretKey getSigningKey() {


        return Keys.hmacShaKeyFor(
                secretKey.getBytes()
        );

    }





    /*
     * Validate Token
     */
    public boolean isTokenValid(
            String token,
            String email) {


        String username =
                extractUsername(token);


        return username.equals(email)
                && !isTokenExpired(token);

    }





    /*
     * Check Token Expiry
     */
    private boolean isTokenExpired(String token) {


        return extractExpiration(token)
                .before(new Date());

    }





    /*
     * Extract Expiration Date
     */
    private Date extractExpiration(String token) {


        return extractClaim(
                token,
                Claims::getExpiration
        );

    }

}