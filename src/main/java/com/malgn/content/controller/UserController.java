package com.malgn.content.controller;

import com.malgn.content.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@RequiredArgsConstructor
@Controller
public class UserController {

    private final UserService userService;

    @PostMapping("/user")
    public String signup(String email, String password, RedirectAttributes rattr) {
        try {
            userService.save(email, password);
            rattr.addFlashAttribute("message", "회원가입이 완료되었습니다. 로그인을 진행해 주세요!");
        } catch (IllegalStateException e) {
            rattr.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/signup";
        }
        return "redirect:/login";
    }
}
