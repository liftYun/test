package org.example.muhan.security.controller;

import org.example.muhan.security.dto.in.RegistRequestDto;
import org.example.muhan.security.service.JoinService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@ResponseBody
public class JoinController {

    private final JoinService joinService;

    public JoinController(JoinService joinService) {

        this.joinService = joinService;
    }

    @PutMapping("/join")
    public String joinProcess(RegistRequestDto registRequestDto) {

        joinService.joinProcess(registRequestDto);

        return "ok";
    }
}
