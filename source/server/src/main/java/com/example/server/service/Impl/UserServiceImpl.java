package com.example.server.service.Impl;

import com.example.server.DTOs.request.CreateImageReq;
import com.example.server.DTOs.request.ChangePasswordUserReq;
import com.example.server.DTOs.request.CreateUserReq;
import com.example.server.DTOs.request.LoginUserReq;
import com.example.server.DTOs.response.TokenResponse;
import com.example.server.DTOs.response.UserResponse;
import com.example.server.entity.UserEntity;
import com.example.server.enums.Role;
import com.example.server.enums.TokenType;
import com.example.server.exception.AppException;
import com.example.server.exception.ErrorCode;
import com.example.server.mapper.UserMapper;
import com.example.server.repository.RoleRepository;
import com.example.server.repository.UserRepository;
import com.example.server.service.CloudinaryService;
import com.example.server.service.JwtService;
import com.example.server.service.UserService;
import com.example.server.service.factory.JwtFactory;
import com.example.server.service.provider.UserProvider;
import com.example.server.utils.CookieUtils.CookieUtils;
import com.example.server.utils.UserUtils.UserUtils;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.hc.core5.http.HttpHeaders;
import org.springframework.data.domain.Pageable;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.ResponseCookie;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final RedisTemplate redisTemplate;
    private final CookieUtils cookieUtils;
    private final UserUtils userUtils;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;
    private final CloudinaryService cloudinaryService;
    private final JwtFactory jwtFactory;
    private final UserProvider userProvider;


    @Override
    public TokenResponse login(LoginUserReq user, HttpServletResponse response){
        try{
            Authentication authentication = authenticationManager
                    .authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
            UserEntity userEntity = (UserEntity) authentication.getPrincipal();

            return jwtFactory.createToken(userEntity, response, authentication);
        } catch (AuthenticationException e) {
            throw new AppException(ErrorCode.USERNAME_PASSWORD_INVALID);
        }
    }

    @Override
    public void logout(HttpServletRequest request, HttpServletResponse response) throws ParseException {
        Cookie accessCookie = cookieUtils.getTokenCookie(request, TokenType.ACCESS).get();
        redisTemplate.opsForValue().set(accessCookie.getValue(), "back_list",
                jwtService.getExpires(accessCookie.getValue()), TimeUnit.MILLISECONDS);

        Cookie refreshCookie = cookieUtils.getTokenCookie(request, TokenType.REFRESH)
                .orElseThrow(() -> new AppException(ErrorCode.INVALID_TOKEN));
        redisTemplate.opsForValue().set(refreshCookie.getValue(), "back_list",
                jwtService.getExpires(accessCookie.getValue()), TimeUnit.MILLISECONDS);

        cookieUtils.invalidCookie(accessCookie, response);
        cookieUtils.invalidCookie(refreshCookie, response);
    }

    @Override
    public void changePassword(ChangePasswordUserReq changePasswordUserReq, HttpServletRequest request, HttpServletResponse response) {
        UserEntity userEntity = userProvider.getByAuthentication();
        userUtils.validatePassword(changePasswordUserReq, userEntity);
        userEntity.setPassword(passwordEncoder.encode(changePasswordUserReq.getNewPassword()));
        userEntity.setTokenVersion(userEntity.getTokenVersion() + 1);
        userRepository.save(userEntity);
    }

    @Override
    public TokenResponse refreshToken(HttpServletRequest request, HttpServletResponse response) {

        Cookie accessCookie = cookieUtils.getTokenCookie(request, TokenType.ACCESS).get();

        String accessToken = accessCookie.getValue();
        redisTemplate.opsForValue()
                .set(accessToken, "black_list", accessCookie.getMaxAge(), TimeUnit.SECONDS);
        cookieUtils.invalidCookie(accessCookie, response);

        Cookie refreshCookie = cookieUtils.getTokenCookie(request, TokenType.REFRESH)
                .orElseThrow(() -> new AppException(ErrorCode.INVALID_TOKEN));
        String refreshToken = refreshCookie.getValue();

        String username = jwtService.getUsername(refreshToken);
        UserEntity userEntity = userRepository.findByUsername(username)
                .orElseThrow(() -> new BadCredentialsException(ErrorCode.USERNAME_PASSWORD_INVALID.getMessage()));

        if(!jwtService.validateToken(refreshToken, TokenType.REFRESH, userEntity)) {
            throw new AppException(ErrorCode.INVALID_TOKEN);
        }
        accessToken = jwtService.generateToken(userEntity);
        ResponseCookie newAccessCookie = cookieUtils.genTokenCookie(accessToken, TokenType.ACCESS);
        response.addHeader(HttpHeaders.SET_COOKIE, newAccessCookie.toString());
        return TokenResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    @Override
    public UserResponse createUser(CreateUserReq createUserReq) {
        if(userRepository.existsByUsername(createUserReq.getUsername())){
            throw new AppException(ErrorCode.USER_EXISTED);
        }
        if(!createUserReq.getPassword().equals(createUserReq.getConfirmPassword())){
            throw new AppException(ErrorCode.PASSWORD_NOT_MATCH);
        }
        UserEntity userEntity = UserEntity.builder()
                .tokenVersion(1L)
                .enabled(Boolean.TRUE)
                .username(createUserReq.getUsername())
                .password(passwordEncoder.encode(createUserReq.getPassword()))
                .roles(Set.of(roleRepository.findByName(Role.USER.name()).get()))
                .build();
        return userMapper.toUserResponse(userRepository.save(userEntity));
    }

    @Override
    public String uploadAvatar(CreateImageReq createImageReq) {
        UserEntity userEntity = userProvider.getByAuthentication();
        String url = cloudinaryService.upload(createImageReq.getFile(), createImageReq.getFolder());
        userEntity.setAvatarUrl(url);
        userRepository.save(userEntity);
        return url;
    }

    @Override
    public UserResponse getUser() {
        UserEntity userEntity = userProvider.getByAuthentication();
        return userMapper.toUserResponse(userEntity);
    }

    @Override
    public List<UserResponse> getByUserNameContaining(String username, Pageable pageable) {
        UserEntity userEntity = userProvider.getByAuthentication();
        return userRepository.findAllByUsernameContain(username,userEntity, pageable)
                .stream().map(userMapper::toUserResponse).toList();
    }

    @Override
    public UserResponse getUserById(Long id) {
        return userRepository.findById(id).map(userMapper::toUserResponse)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
    }

    @Override
    public String findUsernameById(Long receiverId) {
        return userRepository.findById(receiverId).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED))
                .getUsername();
    }

}
