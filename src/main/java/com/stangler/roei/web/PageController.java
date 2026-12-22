package com.stangler.roei.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/policy")
    public String policy() {
        return "pages/policy";
    }

    @GetMapping("/contact")
    public String contact() {
        return "pages/contact";
    }

    @GetMapping("/privacy")
    public String privacy() {
        return "pages/privacy";
    }
}
