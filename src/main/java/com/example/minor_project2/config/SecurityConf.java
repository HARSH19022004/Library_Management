package com.example.minor_project2.config;

import com.example.minor_project2.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConf {
    @Autowired
    UserService userService; 

    @Bean
    public AuthenticationManager getAuth(HttpSecurity http) throws Exception {
        AuthenticationManagerBuilder authenticationManagerBuilder=http.getSharedObject(AuthenticationManagerBuilder.class);
        authenticationManagerBuilder.userDetailsService(userService)
                .passwordEncoder(getPE());
        return authenticationManagerBuilder.build();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(
                        (auth)->auth
                                .requestMatchers(HttpMethod.POST,"/students").permitAll()
                                .requestMatchers((HttpMethod.GET),"/students/details/**").hasAuthority("STUDENT")
                                .requestMatchers((HttpMethod.GET),"/students/**").hasAuthority("ADMIN")
                                .requestMatchers("/student/**").hasAuthority("STUDENT")
                                .requestMatchers(HttpMethod.GET,"/books/**").hasAnyAuthority("STUDENT","ADMIN")
                                .requestMatchers("/books/**").hasAuthority("ADMIN")
                                .requestMatchers("/transactions/**").hasAuthority("STUDENT")
                                .requestMatchers(HttpMethod.POST, "/admins").hasAuthority("ADMIN")
                                .anyRequest().permitAll()
                )
                .httpBasic(Customizer.withDefaults())
                .build();
    }

    @Bean
    PasswordEncoder getPE(){
        return new BCryptPasswordEncoder();
    }
}
