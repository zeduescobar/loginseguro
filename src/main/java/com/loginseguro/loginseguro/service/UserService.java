package com.loginseguro.loginseguro.service;

import com.loginseguro.loginseguro.dto.UserDto;
import com.loginseguro.loginseguro.model.User;

/**
 * Interface que define o contrato para a lógica de negócio relacionada a usuários.
 */
public interface UserService {
    void saveUser(UserDto userDto);
    User findByUsername(String username);
}
