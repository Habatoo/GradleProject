package io.github.habatoo;

public interface UserService {
    UserDto createUser(String username, String email);
    UserDto getUserById(Long id);
    boolean validateUser(UserDto user);
}
