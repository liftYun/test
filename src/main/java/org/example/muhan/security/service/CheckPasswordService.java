package org.example.muhan.security.service;

import org.example.muhan.security.entity.UserEntity;
import org.example.muhan.security.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CheckPasswordService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public CheckPasswordService(UserRepository userRepository, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    public boolean chekPassword(String uuid, String password) {

        // 1) DB에서 해시된 비밀번호를 조회
        String storedHash = userRepository.findPasswordByUuid(uuid);
        System.out.println("store : " + storedHash);
        System.out.println("password : " + password);

        // 2) 평문(dto.getPassword()) 과 해시된 비밀번호를 비교
        return bCryptPasswordEncoder.matches(password, storedHash);
    }
}
