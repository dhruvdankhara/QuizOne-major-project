package com.app.quizone_backend.service.serviceImpl;

import com.app.quizone_backend.dto.request.LoginRequest;
import com.app.quizone_backend.dto.request.OtpVerificationRequest;
import com.app.quizone_backend.dto.request.RefreshTokenRequest;
import com.app.quizone_backend.dto.request.SignupRequest;
import com.app.quizone_backend.dto.response.SignupResponse;
import com.app.quizone_backend.dto.response.TokenResponse;
import com.app.quizone_backend.entity.*;
import com.app.quizone_backend.enums.RoleType;
import com.app.quizone_backend.exception.BadRequestException;
import com.app.quizone_backend.exception.DuplicateEntryException;
import com.app.quizone_backend.exception.NotFoundException;
import com.app.quizone_backend.exception.UnauthorizedException;
import com.app.quizone_backend.repository.OtpRepository;
import com.app.quizone_backend.repository.RolesRepository;
import com.app.quizone_backend.repository.UsersRepository;
import com.app.quizone_backend.repository.UsersRoleRepository;
import com.app.quizone_backend.security.JwtUtil;
import com.app.quizone_backend.service.AuthService;
import com.app.quizone_backend.service.OtpService;
import com.app.quizone_backend.service.RefreshTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class AuthServiceImpl implements AuthService {
    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private RolesRepository rolesRepository;

    @Autowired
    private UsersRoleRepository usersRoleRepository;

    @Autowired
    private OtpService otpService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private RefreshTokenService refreshTokenService;

    @Autowired
    private OtpRepository otpRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public SignupResponse signup(SignupRequest signupRequest) {
        if (usersRepository.existsByEmail(signupRequest.getEmail())){
            throw new DuplicateEntryException(DuplicateEntryException.DuplicateEntry.EMAIL_ALREADY_EXISTS);
        }

        if (usersRepository.existsByUserName(signupRequest.getUserName())){
            throw new DuplicateEntryException(DuplicateEntryException.DuplicateEntry.USERNAME_ALREADY_EXISTS);
        }

        Roles role = rolesRepository.findByRoleName(RoleType.ADMIN.name())
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFound.ROLE_NOT_FOUND));

        Users user = new Users();
        user.setEmail(signupRequest.getEmail());
        user.setUserName(signupRequest.getUserName());
        user.setFirstName(signupRequest.getFirstName());
        user.setLastName(signupRequest.getLastName());
        user.setPassword(passwordEncoder.encode(signupRequest.getPassword()));
        user.setPhoneNumber(signupRequest.getPhoneNumber());
        user.setCreatedAt(LocalDateTime.now());
        Users savedUser = usersRepository.save(user);

        UsersRole usersRole = new UsersRole();
        usersRole.setUser(savedUser);
        usersRole.setRole(role);
        UsersRole savedUserRole = usersRoleRepository.save(usersRole);

        savedUser.setUsersRole(savedUserRole);

        savedUser = usersRepository.save(savedUser);

        otpService.generateOtp(savedUser);

        return SignupResponse.setSignupResponse(savedUser);
    }

    @Override
    @Transactional
    public TokenResponse login(LoginRequest loginRequest) {
        Users user = usersRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFound.USER_NOT_FOUND));

        if (!user.isVerified()){
            otpService.generateOtp(user);
            throw new UnauthorizedException(UnauthorizedException.Unauthorized.EMAIL_NOT_VERIFIED);
        }

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getEmail(),
                            loginRequest.getPassword()
                    )
            );
        }
        catch (BadCredentialsException e){
            throw new UnauthorizedException(UnauthorizedException.Unauthorized.PASSWORD_INCORRECT);
        }

        String accessToken = jwtUtil.generateToken(user);
        RefreshToken refreshToken = refreshTokenService.generateToken(user.getUserId());

        return TokenResponse.setTokenResponse(accessToken, refreshToken.getRefreshToken());
    }

    @Override
    @Transactional
    public TokenResponse verifyOtp(OtpVerificationRequest otpVerificationRequest) {
        if (otpVerificationRequest.getOtp() == null || otpVerificationRequest.getOtp().isBlank()){
            throw new BadRequestException(BadRequestException.BadRequest.OTP_IS_REQUIRED);
        }

        Otp otp = otpRepository.findByEmail(otpVerificationRequest.getEmail());

        if (otp == null){
            throw new NotFoundException(NotFoundException.NotFound.OTP_NOTFOUND);
        }

        if (otp.getExpiredAt().isBefore(LocalDateTime.now())){
            throw new BadRequestException(BadRequestException.BadRequest.OTP_IS_EXPIRED);
        }

        if (!otpVerificationRequest.getOtp().equals(otp.getOtp())){
            throw new BadRequestException(BadRequestException.BadRequest.OTP_IS_INVALID);
        }

        Users user = usersRepository.findByEmail(otpVerificationRequest.getEmail())
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFound.USER_NOT_FOUND));

        user.setVerified(true);
        Users updatedUser = usersRepository.save(user);

        String accessToken = jwtUtil.generateToken(updatedUser);
        RefreshToken refreshToken = refreshTokenService.generateToken(updatedUser.getUserId());

        otpRepository.delete(otp);

        return TokenResponse.setTokenResponse(accessToken, refreshToken.getRefreshToken());
    }

    @Override
    @Transactional
    public TokenResponse refreshAccessToken(RefreshTokenRequest refreshTokenRequest) {
        RefreshToken refreshToken = refreshTokenService.verifyRefreshToken(refreshTokenRequest.getRefreshToken());

        String userId = refreshToken.getUserId();

        Users user = usersRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFound.USER_NOT_FOUND));

        RefreshToken finalRefreshToken = refreshTokenService.generateToken(user.getUserId());

        String newAccessToken = jwtUtil.generateToken(user);

        return TokenResponse.setTokenResponse(newAccessToken, finalRefreshToken.getRefreshToken());
    }
}
