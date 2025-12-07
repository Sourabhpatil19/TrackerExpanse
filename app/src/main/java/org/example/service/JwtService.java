package org.example.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;

import java.util.Date;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {
    public static  final String SECRET= "A3F97D21C4B8E6F0D1A29C7EE44F12B9973C6A1D55E8BB4F0F2C88D3FA9E6C01";

    public String extractUserName(String token){
     return  extractClaim(token, Claims::getSubject);
    }
    public<T>  T extractClaim(String token , Function<Claims,T> claimResolver){
        final Claims claims= extractAllClaim(token);
         return claimResolver.apply(claims);

    }
    public Date extractExpiration(String token){
        return extractClaim(token,Claims::getExpiration);
    }

    public Boolean isTokenExpired(String token){
        return extractExpiration(token).before(new Date());
    }

    public Boolean validateToken(String token,  UserDetails userDetails){
        final String  username=  extractUserName(token);
        return (username.equals(userDetails.getUsername())&& isTokenExpired(token));
    }


    private String createToken(Map<String, Object> claims, String username) {
        return Jwts.builder()
                .claims(claims)                       // if you want to add extra claims
                .subject(username)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 )) // 1 minute
                .signWith(getSignKey())  // IMPORTANT: must specify algorithm
                .compact();
    }

    private Claims extractAllClaim(String token) {
        return Jwts.parser()
                .verifyWith((SecretKey) getSignKey())   // NEW in 0.12.x
                .build()
                .parseSignedClaims(token)
                .getPayload();

    }

    private Key getSignKey() {
        byte[] keyBytes= Decoders.BASE64.decode(SECRET);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
