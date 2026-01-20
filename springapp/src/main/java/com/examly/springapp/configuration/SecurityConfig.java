// package com.examly.springapp.configuration;

// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.security.config.annotation.web.builders.HttpSecurity;
// import org.springframework.security.web.SecurityFilterChain;
// import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
// import org.springframework.security.crypto.password.PasswordEncoder;

// @Configuration
// public class Securityspring {
//     @Bean
//     public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//         http.csrf(csrf -> csrf.disable())
//                 .authorizeHttpRequests(auth -> auth.antMatchers("/**").permitAll());

//         return http.build();
//     }

//     @Bean
//     public PasswordEncoder passwordEncoder() {
//         return new BCryptPasswordEncoder();
//     }
// }

package com.examly.springapp.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf().disable()
                .authorizeRequests()

                // ==========================
                // Public Endpoints
                // ==========================
                .antMatchers("/api/auth/**").permitAll()
                .antMatchers("**/swagger-ui/**", "**/v3/api-docs/**").permitAll()

                // ==========================
                // Role-based protected endpoints
                // ==========================
                .antMatchers("/api/products/**", "/api/categories/**").hasAnyRole("ADMIN", "MANAGER")
                .antMatchers("/api/inventory/**").hasAnyRole("ADMIN", "MANAGER", "EMPLOYEE")

                // Allow everything else (required for your old test endpoints like /addProduct)
                .anyRequest().permitAll()

                .and().httpBasic(); // using basic auth for now (you can replace with JWT later)
                //.and().addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
                

        return http.build();
    }
}
