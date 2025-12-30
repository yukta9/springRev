package com.example.demo.security;

import com.example.demo.model.SecurityModel;
import com.example.demo.model.UserModel;
import com.example.demo.service.impl.SecurityService_impl;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JWTFilter extends OncePerRequestFilter {
    @Autowired
    SecurityService_impl serviceImpl;
    @Autowired
    JWTUtils jwtUtils;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        if(request.getServletPath().startsWith("/auth")){
            filterChain.doFilter(request, response);
            return;
        }
        String header = request.getHeader("Authorization");
        String token = header.substring(7);
        String email = jwtUtils.getEmailFromToken(token);
        SecurityModel userDetails = (SecurityModel) serviceImpl.loadUserByUsername(email);
        UserModel userModel = userDetails.getUserModel();
        if(jwtUtils.validateToken(token, userModel) && SecurityContextHolder.getContext().getAuthentication() == null){
            UsernamePasswordAuthenticationToken user = new UsernamePasswordAuthenticationToken(userModel, null, userDetails.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(user);
        }
        filterChain.doFilter(request, response);
    }
}
