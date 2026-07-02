package com.spring_rest.controller;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring_rest.dto.AuthLoginDto;
import com.spring_rest.dto.AuthRoleRegisterDto;
import com.spring_rest.dto.AuthUserRegisterDto;
import com.spring_rest.entity.Auth_Role;
import com.spring_rest.entity.Auth_User;
import com.spring_rest.repository.AuthRoleRepository;
import com.spring_rest.repository.AuthUserRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {

    private AuthenticationManager authManager;
    private AuthUserRepository authUserRepo;
    private AuthRoleRepository authRoleRepo;
    private BCryptPasswordEncoder passwordEncoder;

    public AuthenticationController(AuthenticationManager authManager,
            AuthUserRepository authUserRepo, AuthRoleRepository authRoleRepo,
            BCryptPasswordEncoder passwordEncoder) {
        this.authManager = authManager;
        this.authUserRepo = authUserRepo;
        this.authRoleRepo = authRoleRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register_authorized_role")
    public ResponseEntity<String> register_authRole(
            @RequestBody AuthRoleRegisterDto authRoleRegisterDto) {
        if (authRoleRepo.existsByName(authRoleRegisterDto.getName())) {
            return new ResponseEntity<>(
                    authRoleRegisterDto.getName() + " already created!",
                    HttpStatus.BAD_REQUEST);
        }

        Auth_Role auth_role = new Auth_Role();
        auth_role.setName(authRoleRegisterDto.getName());

        authRoleRepo.save(auth_role);

        return new ResponseEntity<>(
                auth_role.getName() + " is successfully created!",
                HttpStatus.OK);
    }

    @PostMapping("/register_authorized_user")
    public ResponseEntity<String> registerAuthUser(
            @RequestBody AuthUserRegisterDto authUserRegisterDto) {
        if (authUserRepo.existsByUsername(authUserRegisterDto.getUsername())) {
            return new ResponseEntity<>(
                    authUserRegisterDto.getUsername() + " is already taken!",
                    HttpStatus.BAD_REQUEST);

        }

        Auth_User auth_user = new Auth_User();
        auth_user.setUsername(authUserRegisterDto.getUsername());
        auth_user.setPassword(
                passwordEncoder.encode(authUserRegisterDto.getPassword()));

        Auth_Role auth_role = authRoleRepo.findByName("USER").orElseThrow(
                () -> new RuntimeException("Roles 'USER' not found!"));
        auth_user.setRoles(Collections.singletonList(auth_role));

        authUserRepo.save(auth_user);

        return new ResponseEntity<>(
                auth_user.getUsername() + " is successfully created!",
                HttpStatus.OK);
    }

    @PostMapping("/auth_login")
    public ResponseEntity<String> login(
            @RequestBody AuthLoginDto authLoginDto) {
        Authentication authenticate = authManager
                .authenticate(new UsernamePasswordAuthenticationToken(
                        authLoginDto.getUsername(),
                        authLoginDto.getPassword()));
        SecurityContextHolder.getContext().setAuthentication(authenticate);

        return new ResponseEntity<>("Sign in success!", HttpStatus.OK);
    }

    @PostMapping("/auth_login_session")
    public ResponseEntity<?> loginWithSession(
            @RequestBody AuthLoginDto authLoginDto,
            HttpServletRequest request) {
        Authentication auth = authManager
                .authenticate(new UsernamePasswordAuthenticationToken(
                        authLoginDto.getUsername(),
                        authLoginDto.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(auth);
        HttpSession session = request.getSession(true);

        session.setAttribute("SPRING_SECURITY_CONTEXT",
                SecurityContextHolder.getContext());

        Map<String, String> response = new HashMap<>();
        response.put("message",
                "Authenticated successfully via session cookie!");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        SecurityContextHolder.clearContext();
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Logged out from session!");
    }
}
