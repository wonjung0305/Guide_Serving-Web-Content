package com.example.gsservingwebcontent;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class GreetingController {

    // greeting 주소로 들어오는 GET 요청을 이 메서드와 연결
    // url에서 name 파리미터 추출, 없으면 World
    // Model은 View로 보낼 데이터를 담을 객체
    @GetMapping("/greeting")
    public String greeting(@RequestParam(name="name", required=false, defaultValue="World") String name, Model model){
        model.addAttribute("name", name);
        return "greeting"; // greeting.html 화면을 렌더링
    }
}
