
package com.workbridge.security;

import java.io.IOException;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@RequiredArgsConstructor
public class CustomJwtVerificattionFilter extends OncePerRequestFilter {

    private final JwtUtils jwtUtils;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String authHeaderValue = request.getHeader("Authorization");

        if (authHeaderValue != null && authHeaderValue.startsWith("Bearer ")) {

            String jwt = authHeaderValue.substring(7);

            try {
                log.info("JWT found. Starting validation.");

                Claims claims = jwtUtils.verifyJwt(jwt);

                log.info("JWT verification successful.");

                JwtDTO dto = new JwtDTO(
                        claims.get("user_id", Long.class),
                        claims.get("user_role", String.class)
                );

                UsernamePasswordAuthenticationToken token =
                        new UsernamePasswordAuthenticationToken(
                                dto,
                                null,
                                List.of(new SimpleGrantedAuthority(dto.role()))
                        );

                SecurityContextHolder.getContext().setAuthentication(token);

                log.info("Authentication successfully set in SecurityContext.");

            } catch (JwtException | IllegalArgumentException e) {

                SecurityContextHolder.clearContext();

                log.error("JWT validation failed: {}", e.getMessage());

                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("text/plain");
                response.setCharacterEncoding("UTF-8");

                response.getWriter().write(
                    "Can't access the secured end point: " + e.getMessage()
                );

                response.getWriter().flush();
                return;
            }

        } else {
            log.info("No JWT found in Authorization header.");
        }

        filterChain.doFilter(request, response);
    }
}
