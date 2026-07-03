package com.baeldung.library.config.security;

import java.util.List;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configures application security
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
@Configuration
@EnableMethodSecurity
@EnableConfigurationProperties(LibrarySecurityProperties.class)
public class SecurityConfig {

    private static final String[] PUBLIC_PATHS = {
            "/h2-console/**",
            "/swagger-ui.html",
            "/swagger-ui/**",
            "/v3/api-docs/**"
    };

    /**
     * Defines HTTP security rules
     *
     * @param http
     *            security builder
     * @return configured security filter chain
     * @throws Exception
     *             when security configuration fails
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, RestAuthenticationEntryPoint authenticationEntryPoint) throws Exception {
        return http
                .csrf(AbstractHttpConfigurer::disable)
                .headers(
                        headers -> headers.frameOptions(
                                HeadersConfigurer.FrameOptionsConfig::sameOrigin))
                .authorizeHttpRequests(
                        authorize -> authorize
                                .requestMatchers(PUBLIC_PATHS)
                                .permitAll()
                                .anyRequest()
                                .authenticated())
                .exceptionHandling(
                        exceptionHandling -> exceptionHandling
                                .authenticationEntryPoint(authenticationEntryPoint))
                .httpBasic(Customizer.withDefaults())
                .formLogin(Customizer.withDefaults())
                .build();
    }

    /**
     * Provides in-memory application users
     *
     * @param passwordEncoder
     *            password encoder
     * @param securityProperties
     *            security user properties
     * @return user details service
     */
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder, LibrarySecurityProperties securityProperties) {
        List<UserDetails> users = securityProperties.users()
                .stream()
                .map(
                        user -> User.withUsername(user.username())
                                .password(passwordEncoder.encode(user.password()))
                                .roles(user.roles().toArray(String[]::new))
                                .build())
                .toList();

        return new InMemoryUserDetailsManager(users);
    }

    /**
     * Provides password encoder
     *
     * @return password encoder
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }
}
