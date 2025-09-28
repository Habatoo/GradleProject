package io.github.habatoo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static io.github.habatoo.UserStatus.ACTIVE;
import static io.github.habatoo.UserStatus.PENDING;

public class UserClient implements UserService {
    private static final Logger log = LoggerFactory.getLogger(UserClient.class);

    private final UserValidator validator;

    public UserClient() {
        this(new UserValidator());
    }

    public UserClient(UserValidator validator) {
        this.validator = validator;
    }

    @Override
    public UserDto createUser(String username, String email) {
        log.info("Creating user: {}", username);

        if (!validator.isValidUsername(username)) {
            throw new IllegalArgumentException("Invalid username: " + username);
        }

        return UserDto.create(username, email, PENDING);
    }

    @Override
    public UserDto getUserById(Long id) {
        log.info("Fetching user by id: {}", id);
        // Имитация получения пользователя
        return new UserDto(id, "user" + id, "user" + id + "@example.com", ACTIVE);
    }

    @Override
    public boolean validateUser(UserDto user) {
        return validator.isValidUser(user);
    }
}

