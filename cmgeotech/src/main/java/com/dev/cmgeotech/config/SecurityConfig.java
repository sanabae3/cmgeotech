package com.dev.cmgeotech.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // optional, disable if you’re not using CSRF protection
                .authorizeHttpRequests(auth -> auth
                        // allow swagger endpoints
                        .requestMatchers(
                                "/v3/api-docs/**",
                                "/swagger-ui.html",
                                "/swagger-ui/**"
                        ).permitAll()
                        // protect everything else
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form.permitAll()); // or httpBasic() if you prefer

        return http.build();
    }
}
