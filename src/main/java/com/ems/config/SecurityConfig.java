
package com.ems.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.ems.security.JwtAuthenticationFilter;
import com.ems.service.EmployeeUserDetailsService;

import lombok.RequiredArgsConstructor;


@Configuration
@RequiredArgsConstructor
public class SecurityConfig {


    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    private final EmployeeUserDetailsService employeeUserDetailsService;

    private final PasswordEncoder passwordEncoder;



    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {


        http

            .csrf(csrf -> csrf.disable())


            .authorizeHttpRequests(auth -> auth


                /*
                 * Swagger access
                 */
                .requestMatchers(
                        "/swagger-ui/**",
                        "/swagger-ui.html",
                        "/v3/api-docs/**",
                        "/api-docs/**"
                )
                .permitAll()



                /*
                 * Login API
                 */
                .requestMatchers("/auth/**")
                .permitAll()



                /*
                 * Department Management
                 */
                .requestMatchers(
                        "/api/departments/**"
                )
                .hasAnyRole("ADMIN","HR")



                /*
                 * Role Management
                 */
                .requestMatchers(
                        "/api/roles/**"
                )
                .hasRole("ADMIN")



                /*
                 * Employee Management
                 *
                 * Create / Update:
                 * ADMIN + HR
                 *
                 * Delete:
                 * ADMIN only
                 */
                .requestMatchers(
                        HttpMethod.POST,
                        "/api/employees/**"
                )
                .hasAnyRole("ADMIN","HR")


                .requestMatchers(
                        HttpMethod.PUT,
                        "/api/employees/**"
                )
                .hasAnyRole("ADMIN","HR")


                .requestMatchers(
                        HttpMethod.DELETE,
                        "/api/employees/**"
                )
                .hasRole("ADMIN")



                /*
                 * Employee View Profile
                 */
                .requestMatchers(
                        HttpMethod.GET,
                        "/api/employees/**"
                )
                .hasAnyRole(
                        "ADMIN",
                        "HR",
                        "EMPLOYEE"
                )



                /*
                 * Salary / Payroll
                 *
                 * Admin + Employee
                 * Employee can view own salary
                 */
                .requestMatchers(
                        "/api/payrolls/**"
                )
                .hasAnyRole(
                        "ADMIN",
                        "EMPLOYEE"
                )



                /*
                 * Attendance
                 */
                .requestMatchers(
                        "/api/attendances/**"
                )
                .hasAnyRole(
                        "ADMIN",
                        "HR",
                        "EMPLOYEE"
                )



                /*
                 * Leave Management
                 */
                .requestMatchers(
                        "/api/leaves/**"
                )
                .hasAnyRole(
                        "ADMIN",
                        "HR",
                        "EMPLOYEE"
                )

                /*
                 * Salary Management
                 *
                 * Admin + HR can add salary
                 * Employee can view own salary
                 */
                .requestMatchers(
                        HttpMethod.POST,
                        "/api/salaries/**"
                )
                .hasAnyRole(
                        "ADMIN",
                        "HR"
                )


                .requestMatchers(
                        HttpMethod.GET,
                        "/api/salaries/**"
                )
                .hasAnyRole(
                        "ADMIN",
                        "HR",
                        "EMPLOYEE"
                )


                /*
                 * Project Management
                 */
                .requestMatchers(
                        "/api/projects/**",
                        "/api/employee-projects/**"
                )
                .hasRole("ADMIN")



                /*
                 * Dashboard
                 */
                .requestMatchers(
                        "/api/dashboard/**"
                )
                .hasAnyRole(
                        "ADMIN",
                        "HR"
                )


                .requestMatchers(
                        "/auth/password/**"
                )
                .permitAll()
                
                .requestMatchers(
                        "/api/profile/**"
                )
                .permitAll()
                
                .requestMatchers(
                        "/",
                        "/login",
                        "/index.html",
                        "/login.html",
                        "/forgot-password.html",
                        "/reset-password.html",
                        "/css/**",
                        "/js/**",
                        "/images/**",
                        "/icons/**"
                )
                .permitAll()
                
                .requestMatchers(
                        "/admin/**",
                        "/hr/**",
                        "/employee/**"
                )
                .permitAll()
                
                /*
                 * Any other API
                 */
                .anyRequest()
                .authenticated()

            )


            .sessionManagement(session ->
                    session.sessionCreationPolicy(
                            SessionCreationPolicy.STATELESS
                    )
            )


            .authenticationProvider(authenticationProvider())


            .addFilterBefore(
                    jwtAuthenticationFilter,
                    UsernamePasswordAuthenticationFilter.class
            );


        return http.build();
    }




    @Bean
    public AuthenticationProvider authenticationProvider() {


        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider();


        provider.setUserDetailsService(
                employeeUserDetailsService
        );


        provider.setPasswordEncoder(
                passwordEncoder
        );


        return provider;
    }




    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration)
            throws Exception {


        return configuration.getAuthenticationManager();
    }

}