package library.service.impl;

import library.common.exception.DuplicatePhoneNumberException;
import library.common.exception.UserNotFoundException;
import library.common.exception.InvalidCredentialException;
import library.common.security.JwtUtil;
import library.dto.LoginRequest;
import library.dto.LoginResponse;
import library.dto.RegisterRequest;
import library.dto.RegisterResponse;
import library.entity.User;
import library.repository.UserRepository;
import library.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    @Transactional
    public RegisterResponse register(RegisterRequest request) {

        //檢查手機號碼是否已被註冊
        if (userRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new DuplicatePhoneNumberException("此手機號碼已被註冊");
        }

        User user = new User();
        user.setPhoneNumber(request.getPhoneNumber());
        //使用BCrypt加鹽雜湊後再將密碼存入DB
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setUserName(request.getUserName());
        user.setRegistrationTime(LocalDateTime.now());

        User saved = userRepository.save(user);

        return new RegisterResponse(saved.getUserId(), saved.getUserName(), saved.getPhoneNumber());
    }

    @Override
    @Transactional
    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByPhoneNumber(request.getPhoneNumber())
                .orElseThrow(() -> new UserNotFoundException("查無此使用者"));

        //將明碼密碼與資料庫雜湊值比對
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new InvalidCredentialException("密碼錯誤");
        }

        user.setLastLoginTime(LocalDateTime.now());
        userRepository.save(user);

        String token = jwtUtil.generateToken(user.getUserId(), user.getPhoneNumber());

        return new LoginResponse(user.getUserId(), user.getUserName(), user.getPhoneNumber(), token);
    }
}