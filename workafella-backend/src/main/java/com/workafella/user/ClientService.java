package com.workafella.user;

import com.workafella.company.Company;
import com.workafella.company.CompanyRepository;
import com.workafella.user.dto.CreateClientRequest;
import com.workafella.user.dto.CreateClientResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final UserRepository userRepository;
    private final CompanyRepository companyRepository;
    private final PasswordEncoder passwordEncoder;

    public CreateClientResponse createClient(
            CreateClientRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        Company company = companyRepository.findById(
                        request.getCompanyId())
                .orElseThrow(() ->
                        new RuntimeException("Company not found"));

        User client = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.CLIENT)
                .company(company)
                .active(true)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        User savedUser = userRepository.save(client);

        return CreateClientResponse.builder()
                .userId(savedUser.getId())
                .fullName(savedUser.getFullName())
                .email(savedUser.getEmail())
                .role(savedUser.getRole().name())
                .companyName(company.getCompanyName())
                .message("Client Created Successfully")
                .build();
    }

    public java.util.List<User> getAllClients() {
        return userRepository.findAll().stream()
                .filter(u -> u.getRole() == Role.CLIENT)
                .toList();
    }
}