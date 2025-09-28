package io.github.habatoo;

import java.util.concurrent.atomic.AtomicLong;

import static io.github.habatoo.UserStatus.ACTIVE;
import static io.github.habatoo.UserStatus.PENDING;

public record UserDto(Long id, String username, String email, UserStatus status) {
    private static final AtomicLong idCounter = new AtomicLong(1);

    public static UserDto create(String username, String email, UserStatus status) {
        return new UserDto(idCounter.getAndIncrement(), username, email, status);
    }

    public static UserDto create(Long id, String username, String email) {
        return new UserDto(id, username, email, PENDING);
    }

    public boolean isActive() {
        return status == ACTIVE;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public UserStatus getStatus() {
        return status;
    }
}
