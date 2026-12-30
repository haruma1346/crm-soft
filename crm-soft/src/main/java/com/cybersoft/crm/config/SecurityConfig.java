package com.cybersoft.crm.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationSuccessHandler roleBasedSuccessHandler() {
        return (request, response, authentication) -> {
            boolean isAdmin = authentication.getAuthorities().stream()
                    .anyMatch(a -> "ROLE_ADMIN".equals(a.getAuthority()));
            boolean isLeader = authentication.getAuthorities().stream()
                    .anyMatch(a -> "ROLE_LEADER".equals(a.getAuthority()));
            if (isAdmin || isLeader) {
                response.sendRedirect(request.getContextPath() + "/dashboard");
            } else {
                response.sendRedirect(request.getContextPath() + "/tasks");
            }
        };
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http,
                                           AuthenticationSuccessHandler roleBasedSuccessHandler) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/login", "/css/**", "/js/**", "/images/**", "/webjars/**").permitAll()
                .requestMatchers("/roles/**").hasRole("ADMIN")
                .requestMatchers("/users/add", "/users/edit/**", "/users/delete/**", "/users/save").hasRole("ADMIN")
                .requestMatchers("/users/**").hasAnyRole("ADMIN", "LEADER")
                .requestMatchers("/projects/add", "/projects/edit/**", "/projects/delete/**",
                        "/projects/save", "/projects/*/members/**").hasAnyRole("ADMIN", "LEADER")
                .requestMatchers("/projects/**").hasAnyRole("ADMIN", "LEADER", "MEMBER")
                .requestMatchers("/tasks/add", "/tasks/edit/**", "/tasks/delete/**", "/tasks/save")
                        .hasAnyRole("ADMIN", "LEADER")
                .requestMatchers("/tasks/**", "/dashboard", "/profile/**").authenticated()
                .requestMatchers("/api/users/**").hasAnyRole("ADMIN", "LEADER")
                .requestMatchers("/api/projects/**").hasAnyRole("ADMIN", "LEADER")
                .requestMatchers("/api/tasks/**").authenticated()
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/perform_login")
                .successHandler(roleBasedSuccessHandler)
                .permitAll()
            )
            .logout(logout -> logout
                .logoutRequestMatcher(new AntPathRequestMatcher("/logout", "GET"))
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );
        return http.build();
    }
}
