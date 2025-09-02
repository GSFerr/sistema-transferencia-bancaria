package br.com.transfer_bank.service;

import br.com.transfer_bank.domain.User;
import br.com.transfer_bank.dto.AuthRequestDTO;
import br.com.transfer_bank.dto.AuthResponseDTO;
import br.com.transfer_bank.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthServiceTest {

    private final UserRepository userRepository = mock(UserRepository.class);
    private final PasswordEncoder passwordEncoder = mock(PasswordEncoder.class);
    private final JwtService jwtService = mock(JwtService.class);
    private final AuthenticationManager authenticationManager = mock(AuthenticationManager.class);

    private final AuthService authService = new AuthService(userRepository, passwordEncoder, jwtService, authenticationManager);

    @Test
    void shouldRegisterUserSuccessfully() {
        AuthRequestDTO request = new AuthRequestDTO("gilson", "123456");
        when(passwordEncoder.encode("123456")).thenReturn("encoded123");
        when(userRepository.save(any(User.class))).thenReturn(new User());

        String result = authService.register(request);

        assertEquals("Usuário registrado com sucesso!", result);
        verify(userRepository).save(any(User.class));
    }

    @Test
    void shouldLoginAndReturnToken() {
        AuthRequestDTO request = new AuthRequestDTO("gilson", "123456");
        when(jwtService.generateToken("gilson")).thenReturn("mocked-token");

        AuthResponseDTO response = authService.login(request);

        assertEquals("mocked-token", response.token());
        verify(authenticationManager).authenticate(any(UsernamePasswordAuthenticationToken.class));
    }
}
