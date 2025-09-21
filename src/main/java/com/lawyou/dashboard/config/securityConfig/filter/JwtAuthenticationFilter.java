package com.lawyou.dashboard.config.securityConfig.filter;

import com.lawyou.dashboard.config.context.RequestContext;
import com.lawyou.dashboard.config.securityConfig.util.JwtUtil;
import com.lawyou.dashboard.constants.SecurityConstants;
import com.lawyou.dashboard.exception.ResponseException;
import com.lawyou.dashboard.repository.UserRepository;
import io.jsonwebtoken.MalformedJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

import static com.lawyou.dashboard.constants.SecurityConstants.EXCLUDED_URLS;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;

    @Value("${app.security.client.id}")
    private String consumerClientId;
    
    @Value("${app.security.client.secret}")
    private String consumerClientSecret;

    private final AntPathMatcher pathMatcher = new AntPathMatcher();

    private Boolean isExcluded(String path) {
        return EXCLUDED_URLS.stream().anyMatch(pattern -> pathMatcher.match(pattern, path));
    }

    private Boolean isValidClient(String clientId, String clientSecret) {
        String actualClientId = consumerClientId;
        String actualClientSecret = consumerClientSecret;
        return actualClientId.equals(clientId) && actualClientSecret.equals(clientSecret);
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {
            String path = request.getServletPath();
            String clientId = request.getHeader("client-id");
            String clientSecret = request.getHeader("client-secret");

            if (isExcluded(path) || isValidClient(clientId, clientSecret)) {
                filterChain.doFilter(request, response);
                return;
            }

            final String authHeader = request.getHeader(SecurityConstants.AUTHORIZATION);

            if (authHeader == null || !authHeader.startsWith(SecurityConstants.BEARER)) {
                throw new RuntimeException(String.format("Invalid Authorization Header %s", path));
            }

            String jwt = authHeader.substring(7);
            String email = jwtUtil.extractEmail(jwt);

            if (email == null || !jwtUtil.isValidToken(jwt, email)) {
                throw new ResponseException("User not found");
            }

            UsernamePasswordAuthenticationToken authToken =
                    new UsernamePasswordAuthenticationToken(email, null, Collections.emptyList());

            SecurityContextHolder.getContext().setAuthentication(authToken);

            RequestContext.setEmail(email);
            RequestContext.setGeoLocation(request.getHeader("Geo-Location"));

            filterChain.doFilter(request, response);
        } catch (MalformedJwtException e){
            throw new ResponseException("Invalid JWT Token");
        } catch (Exception e){
            throw new ResponseException("Exception occurred while authentication");
        } finally {
            RequestContext.clear();
        }
    }
}