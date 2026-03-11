package com.lead.security.filter;

import com.lead.security.JwtAuthEntryPoint;
import com.lead.security.JwtService;
import com.lead.serviceImpl.EmpServiceImpl;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtService jwtService;
    @Autowired
    private EmpServiceImpl empServiceImpl;

    @Autowired
    private JwtAuthEntryPoint jwtAuthEntryPoint;
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//
//        try {
//            final String requestTokenHeader = request.getHeader("Authorization");
//            if (requestTokenHeader == null || !requestTokenHeader.startsWith("Bearer")) {
//                filterChain.doFilter(request, response);
//                return;
//            }
//
//            String token = requestTokenHeader.split("Bearer ")[1];
//            Long userId = jwtService.getUserIdFromToken(token);
//
//            if (userId != null && SecurityContextHolder.getContext().getAuthentication() == null) {
//                User user = userService.getUserById(userId);
//                UsernamePasswordAuthenticationToken authenticationToken =
//                        new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
//                authenticationToken.setDetails(
//                        new WebAuthenticationDetailsSource().buildDetails(request)
//                );
//                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
//            }
//            filterChain.doFilter(request, response);
//        } catch (Exception ex) {
//            handlerExceptionResolver.resolveException(request, response, null, ex);
//        }
//    }


    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {

        final String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        final String token = authHeader.substring(7);
        try {
            final String username = jwtService.extractUsername(token);
            final String companyCode= jwtService.extractCompanyCode(token);

            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                UserDetails userDetails = empServiceImpl.loadUserByUsername(username);

                if (jwtService.isTokenValid(token, userDetails)) {
                    UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                            userDetails, null, userDetails.getAuthorities()
                    );
//                    String dbCompanyCode =  ((Employee) userDetails).getCompanyCode();
//
//                    if (!companyCode.equals(dbCompanyCode)) {
//                        throw new RuntimeException("Company mismatch");
//                    }
//                    authToken.setDetails(
//                            new WebAuthenticationDetailsSource().buildDetails(request)
//                    );
                    authToken.setDetails(companyCode);
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                }
            }
            filterChain.doFilter(request, response);
        } catch (Exception ex) {
            jwtAuthEntryPoint.commence(
                    request,
                    response,
                    new AuthenticationException("Invalid or expired token", ex) {}
            );

        }
    }
}