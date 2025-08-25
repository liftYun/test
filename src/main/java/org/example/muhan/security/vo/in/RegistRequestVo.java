package org.example.muhan.security.vo.in;

import lombok.Builder;
import lombok.Getter;
import org.example.muhan.security.dto.in.RegistRequestDto;

//@Setter
@Getter
@Builder
public class RegistRequestVo {
    private String nickname;
    private String username;
    private String userEmail;
    private String password;
    private String phoneNumber;

    public static RegistRequestDto from(RegistRequestVo vo){

        return RegistRequestDto.builder()
                .nickname(vo.nickname)
                .username(vo.username)
                .userEmail(vo.userEmail)
                .password(vo.password)
                .phoneNumber(vo.phoneNumber)
                .build();

    }

}
