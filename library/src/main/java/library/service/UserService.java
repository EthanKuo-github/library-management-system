package library.service;

import library.dto.LoginRequest;
import library.dto.LoginResponse;
import library.dto.RegisterRequest;
import library.dto.RegisterResponse;

public interface UserService {

    RegisterResponse register(RegisterRequest request);

    LoginResponse login(LoginRequest request);
}