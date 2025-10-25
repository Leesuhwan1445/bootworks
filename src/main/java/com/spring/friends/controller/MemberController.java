package com.spring.friends.controller;


import com.spring.friends.dto.MemberDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@RequestMapping("/members")
@Controller
public class MemberController {

    //회원가입 페이지 요청
    @GetMapping("/join")
    public String joinForm(){
        return "members/join";
    }

    //회원가입 처리
    @PostMapping("/join")
    public String join(@ModelAttribute MemberDTO memberDTO){
        log.info("member: " + memberDTO);
        return "redirect:/";
    }

}
