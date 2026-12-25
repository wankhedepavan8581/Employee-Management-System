package com.ems.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.ems.service.EmployeeUserDetailsService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import lombok.RequiredArgsConstructor;


@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter 
        extends OncePerRequestFilter {


    private final JwtService jwtService;

    private final EmployeeUserDetailsService employeeUserDetailsService;



    /*
     * Skip JWT validation for public APIs.
     */
@Override
protected boolean shouldNotFilter(
        HttpServletRequest request)
        throws ServletException {

    String path = request.getServletPath();

    return path.equals("/")
            || path.equals("/login")
            || path.startsWith("/css/")
            || path.startsWith("/js/")
            || path.startsWith("/images/")
            || path.startsWith("/swagger-ui/")
            || path.startsWith("/v3/api-docs")
            || path.startsWith("/auth/");
}


    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {


        String authHeader =
                request.getHeader("Authorization");


        String jwtToken = null;

        String email = null;



        /*
         * Check Authorization header
         */
        if(authHeader != null 
                && authHeader.startsWith("Bearer ")) {


            jwtToken =
                    authHeader.substring(7);


            email =
                    jwtService.extractUsername(jwtToken);

        }



        /*
         * Authenticate user if JWT is valid
         */
        if(email != null 
            && SecurityContextHolder
                .getContext()
                .getAuthentication() == null) {



            UserDetails userDetails =
                    employeeUserDetailsService
                    .loadUserByUsername(email);



            if(jwtService.isTokenValid(
                    jwtToken,
                    userDetails.getUsername())) {



                UsernamePasswordAuthenticationToken authenticationToken =
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities()
                        );



                authenticationToken.setDetails(
                        new WebAuthenticationDetailsSource()
                        .buildDetails(request)
                );



                SecurityContextHolder
                        .getContext()
                        .setAuthentication(
                                authenticationToken
                        );
            }
        }



        filterChain.doFilter(
                request,
                response
        );
    }

}