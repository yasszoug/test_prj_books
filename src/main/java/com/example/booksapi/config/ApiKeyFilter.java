package com.example.booksapi.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class ApiKeyFilter extends OncePerRequestFilter {
    private static final String HEADER = "api-key";
    private static final String EXPECTED = "aedz-151-ftyh-554";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        String path = request.getRequestURI();
        // allow health without api-key
        if ("/actuator/health".equals(path) || "/health".equals(path)) {
            filterChain.doFilter(request, response);
            return;
        }
        String key = request.getHeader(HEADER);
        if (EXPECTED.equals(key)) {
            filterChain.doFilter(request, response);
        } else {
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.setContentType("application/json");
            response.getWriter().write("Invalid API key");
        }
    }
}
