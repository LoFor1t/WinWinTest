package lofor1t.winwin.projecta.service;

import java.util.Optional;
import lofor1t.winwin.projecta.entity.UserEntity;
import lofor1t.winwin.projecta.model.UserPrincipal;
import lofor1t.winwin.projecta.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Slf4j
@RequiredArgsConstructor
@Service
public class MyUserDetailsService implements UserDetailsService {

  private final UserRepository userRepository;

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    Optional<UserEntity> user = userRepository.findByEmail(username);

    if (user.isEmpty()) {
      log.warn("User not found with username: {}", username);
      throw new UsernameNotFoundException("User not found");
    }

    return new UserPrincipal(user.get());
  }
}
