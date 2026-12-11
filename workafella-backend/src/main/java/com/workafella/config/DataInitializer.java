// package com.workafella.config;

// import com.workafella.user.User;
// import com.workafella.user.UserRepository;
// import lombok.RequiredArgsConstructor;
// import org.springframework.boot.CommandLineRunner;
// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.security.crypto.password.PasswordEncoder;

// @Configuration
// @RequiredArgsConstructor
// public class DataInitializer {

//     private final UserRepository userRepository;
//     private final PasswordEncoder passwordEncoder;

//     @Bean
//     CommandLineRunner setPasswords() {
//         return args -> {

//             userRepository.findByEmail("owner@samriddhi.com")
//                     .ifPresent(user -> {
//                         user.setPassword(passwordEncoder.encode("admin123"));
//                         userRepository.save(user);
//                     });

//             userRepository.findByEmail("owner@samriddhi.com")
//                     .ifPresent(user -> {
//                         user.setPassword(passwordEncoder.encode("SA123"));
//                         userRepository.save(user);
//                     });
//         };
//     }
// }