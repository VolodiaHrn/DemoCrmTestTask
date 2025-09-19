package com.hrynyk.demo.controller;

import com.hrynyk.demo.entity.Contact;
import com.hrynyk.demo.jwtutils.JwtUserDetailsService;
import com.hrynyk.demo.jwtutils.TokenManager;
import com.hrynyk.demo.jwtutils.models.JwtRequestModel;
import com.hrynyk.demo.jwtutils.models.JwtResponseModel;
import com.hrynyk.demo.pojo.ContactDTO;
import com.hrynyk.demo.service.ContactService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.NoSuchElementException;

/**
 * REST controller for handling authentication-related operations.
 * Provides endpoints for generating JWT tokens and checking authenticated user details.
 */
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/auth")
public class AuthController {
    private final JwtUserDetailsService userDetailsService;
    private final AuthenticationManager authenticationManager;
    private final TokenManager tokenManager;
    private final ContactService contactService;

    /**
     * Constructor for AuthController with dependency injection.
     *
     * @param userDetailsService the service to load user details
     * @param authenticationManager the manager for handling authentication
     * @param tokenManager the manager for handling JWT token generation and validation
     * @param contactService the service for managing contact-related operations
     */
    public AuthController(JwtUserDetailsService userDetailsService, AuthenticationManager authenticationManager, TokenManager tokenManager, ContactService contactService) {
        this.userDetailsService = userDetailsService;
        this.authenticationManager = authenticationManager;
        this.tokenManager = tokenManager;
        this.contactService = contactService;
    }

    /**
     * Generates a JWT token for a user based on their email and credentials.
     *
     * @param request the JwtRequestModel containing the user's email and password
     * @return ResponseEntity containing the JwtResponseModel with the generated JWT token
     * @throws Exception if authentication fails or user details cannot be loaded
     */
    @PostMapping("/authorise")
    public ResponseEntity<?> createToken(@RequestBody JwtRequestModel request) throws Exception {
        final UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
        final String jwtToken = tokenManager.generateJwtToken(userDetails);
        Authentication auth = new UsernamePasswordAuthenticationToken(
                userDetails, null, userDetails.getAuthorities()
        );
        SecurityContextHolder.getContext().setAuthentication(auth);
        return ResponseEntity.ok(new JwtResponseModel(jwtToken));
    }

    /**
     * Retrieves the details of the authenticated user based on the provided JWT token.
     *
     * @param authorization the Authorization header containing the JWT token (Bearer token)
     * @return ResponseEntity containing the ContactDTO of the authenticated user, or HTTP 401 if unauthorized
     * @throws NoSuchElementException if the user associated with the token is not found
     */
    @GetMapping("/me")
    public ResponseEntity<ContactDTO> checkAuth(@RequestHeader(name = "Authorization") String authorization) {
        try {
            if (authorization.startsWith("Bearer ")) {
                String token = authorization.substring(7);
                String email = tokenManager.getUsernameFromToken(token);
                return ResponseEntity.ok(contactService.findByEmail(email));
            }
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }
}