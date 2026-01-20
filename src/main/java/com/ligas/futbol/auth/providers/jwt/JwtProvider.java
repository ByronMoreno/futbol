package com.ligas.futbol.auth.providers.jwt;

public interface JwtProvider {
    String generateToken(Long userId);
    Long getUserIdFromToken(String token);
    boolean validateToken(String token);
}
