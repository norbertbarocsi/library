package com.baeldung.library.config.security;

import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Security user configuration properties
 *
 * @author norbert.barocsi
 * @since 0.1.0
 *
 * @param users
 *            configured application users
 */
@ConfigurationProperties(prefix = "library.security")
public record LibrarySecurityProperties(List<User> users) {

    public LibrarySecurityProperties {
        users = users == null ? List.of() : List.copyOf(users);
    }

    /**
     * Configured application user
     *
     * @param username
     *            username
     * @param password
     *            password
     * @param roles
     *            roles
     */
    public record User(String username, String password, List<String> roles) {

        public User {
            roles = roles == null ? List.of() : List.copyOf(roles);
        }
    }
}
