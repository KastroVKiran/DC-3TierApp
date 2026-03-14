package com.jdkt.frontend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class FormController {

    @PostMapping("/submit")
    public RedirectView submitForm(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String batch,
            @RequestParam int rating) {

        RestTemplate restTemplate = new RestTemplate();

        String url = "http://backend:8080/feedback?name=" + name +
                "&email=" + email +
                "&batch=" + batch +
                "&rating=" + rating;

        restTemplate.postForObject(url, null, String.class);

        return new RedirectView("/");
    }
}
