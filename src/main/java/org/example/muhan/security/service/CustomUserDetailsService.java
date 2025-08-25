package org.example.muhan.security.service;

import org.example.muhan.security.dto.out.CustomUserDetails;
import org.example.muhan.security.entity.UserEntity;
import org.example.muhan.security.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {

        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        UserEntity userData = userRepository.findByUsername(username);

        if(userData != null) {
            return new CustomUserDetails(userData);
        }

        return null;
    }

    public CustomUserDetails loadUserByUuid(String uuid) {

        UserEntity userData = userRepository.findByUsername(uuid);

        if(userData != null) {
            return new CustomUserDetails(userData);
        }

        return null;
    }
}
