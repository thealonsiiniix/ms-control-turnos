package com.example.ms_control_turnos.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

/**
 * Lee el token JWT y autentica la petición.
 */
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private static final String PREFIJO = "Bearer ";

    private final JwtService jwtService;

    public JwtAuthenticationFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String header = request.getHeader(HttpHeaders.AUTHORIZATION);

        System.out.println("========== VALIDACION JWT ==========");
        System.out.println("Ruta: " + request.getRequestURI());
        System.out.println("Metodo: " + request.getMethod());

        if (header != null && header.startsWith(PREFIJO)) {

            System.out.println("Bearer Token recibido correctamente");

            try {

                String token = header.substring(PREFIJO.length()).trim();

                Claims claims = jwtService.validar(token);

                SecurityContextHolder.getContext().setAuthentication(
                        new UsernamePasswordAuthenticationToken(
                                claims.getSubject(),
                                null,
                                List.of()
                        )
                );

                System.out.println("JWT VALIDADO CORRECTAMENTE");
                System.out.println("ID del jugador: " + claims.getSubject());

            } catch (JwtException | IllegalArgumentException e) {

                System.out.println("ERROR JWT: " + e.getClass().getSimpleName());

                SecurityContextHolder.clearContext();
            }

        } else {

            System.out.println("No se recibio un encabezado Bearer valido");
        }

        System.out.println("====================================");

        filterChain.doFilter(request, response);
    }
}