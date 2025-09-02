package br.com.transfer_bank.service;


import br.com.transfer_bank.domain.User;
import br.com.transfer_bank.dto.AuthRequestDTO;
import br.com.transfer_bank.dto.AuthResponseDTO;
import br.com.transfer_bank.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder,
                       JwtService jwtService, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    public String register(AuthRequestDTO request) {
        User user = new User(request.username(), passwordEncoder.encode(request.password()));
        userRepository.save(user);
        return "Usuário registrado com sucesso!";
    }

    public AuthResponseDTO login(AuthRequestDTO request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password())
        );
        String token = jwtService.generateToken(request.username());
        return new AuthResponseDTO(token);
    }
}

