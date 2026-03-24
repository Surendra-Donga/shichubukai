package com.afatlin.shichubukai;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AppController {

    private final ResponseGenerator responseGenerator;

    public AppController(ResponseGenerator responseGenerator) {
        this.responseGenerator = responseGenerator;
    }

    @GetMapping("/homePage")
    public String homePage(@RequestParam(defaultValue = "Hello AI!") String prompt, Model model) {
        String response = responseGenerator.generateResponse(prompt);
        model.addAttribute("aiResponse", response);
        return "homePage";
    }
}
