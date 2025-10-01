package lofor1t.winwin.projecta.service;

import lofor1t.winwin.projecta.entity.UserEntity;
import lofor1t.winwin.projecta.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.openapitools.model.AuthRequest;
import org.openapitools.model.LoginResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UserService {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;
  private final AuthenticationManager authManager;
  private final JWTService jwtService;

  public void registerUser(AuthRequest authRequest) {
    UserEntity userEntity =
        UserEntity.builder()
            .email(authRequest.getEmail())
            .passwordHash(passwordEncoder.encode(authRequest.getPassword()))
            .build();
    userRepository.save(userEntity);
  }

  public LoginResponse verifyUser(AuthRequest authRequest) {
    authManager.authenticate(
        new UsernamePasswordAuthenticationToken(authRequest.getEmail(), authRequest.getPassword()));

    return new LoginResponse().token(jwtService.generateToken(authRequest.getEmail()));
  }
}
