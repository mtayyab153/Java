package com.example.FGPC_HMS.Authentication.auth;

import com.example.FGPC_HMS.Authentication.Model.AuthenticationRequest;
import com.example.FGPC_HMS.Authentication.Model.AuthenticationResponse;
import com.example.FGPC_HMS.Authentication.Model.RegisterRequest;
import com.example.FGPC_HMS.Authentication.Model.token.Token;
import com.example.FGPC_HMS.Authentication.Model.token.TokenRepository;
import com.example.FGPC_HMS.Authentication.Model.token.TokenType;
import com.example.FGPC_HMS.Authentication.Model.user.Role;
import com.example.FGPC_HMS.Authentication.Model.user.User;
import com.example.FGPC_HMS.Authentication.Model.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
  @Autowired
  private final UserRepository repository;
  @Autowired
  private final TokenRepository tokenRepository;
  @Autowired
  private final PasswordEncoder passwordEncoder;
  @Autowired
  private final JwtService jwtService;
  @Autowired
  private final AuthenticationManager authenticationManager;

  public String register(RegisterRequest request) {
    var user = User.builder()
            .firstname(request.getFirstname())
            .lastname(request.getLastname())
            .email(request.getEmail())
            .password(passwordEncoder.encode(request.getPassword()))
            .role(Role.USER)
            .build();
    var check_use = repository.findByEmail(request.getEmail());
    if (check_use.isPresent()){
        return "Another user is register on this email";
    }
    var savedUser = repository.save(user);

    return  "User Register Successfully";
  }

  public AuthenticationResponse authenticate(AuthenticationRequest request) {
    authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(
            request.getEmail(),
            request.getPassword()
        )
    );
    var user = repository.findByEmail(request.getEmail())
        .orElseThrow();
    var validUserTokens = tokenRepository.findAllValidTokenByUser(user.getId());
    if (!validUserTokens.isEmpty()){
      tokenRepository.deleteAll(validUserTokens);
    }


    var jwtToken = jwtService.generateToken(user);
    revokeAllUserTokens(user);
    saveUserToken(user, jwtToken);
    return AuthenticationResponse.builder()
        .token(jwtToken)
            .user(user)
        .build();
  }

  private void saveUserToken(User user, String jwtToken) {
    var token = Token.builder()
        .user(user)
        .token(jwtToken)
        .tokenType(TokenType.BEARER)
        .expired(false)
        .revoked(false)
        .build();
    tokenRepository.save(token);
  }

  private void revokeAllUserTokens(User user) {
    var validUserTokens = tokenRepository.findAllValidTokenByUser(user.getId());
    if (validUserTokens.isEmpty())
      return;
    validUserTokens.forEach(token -> {
      token.setExpired(true);
      token.setRevoked(true);
    });
    tokenRepository.deleteAll(validUserTokens);
  }
}
