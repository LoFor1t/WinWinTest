package lofor1t.winwin.projecta.controller;

import lofor1t.winwin.projecta.service.UserService;
import lombok.RequiredArgsConstructor;
import org.openapitools.api.AuthApi;
import org.openapitools.model.AuthRequest;
import org.openapitools.model.LoginResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
public class AuthController implements AuthApi {
  private final UserService userService;

  @Override
  public ResponseEntity<Void> registerUser(AuthRequest authRequest) {
    userService.registerUser(authRequest);
    return new ResponseEntity<>(HttpStatus.CREATED);
  }

  @Override
  public ResponseEntity<LoginResponse> loginUser(AuthRequest authRequest) {
    return new ResponseEntity<>(userService.verifyUser(authRequest), HttpStatus.OK);
  }
}
