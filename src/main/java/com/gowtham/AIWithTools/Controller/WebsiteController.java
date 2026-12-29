package com.gowtham.AIWithTools.Controller;

import com.gowtham.AIWithTools.Service.WebsiteBuilderService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/website")
public class WebsiteController {
    private final WebsiteBuilderService websiteBuilderService;

    public WebsiteController(WebsiteBuilderService websiteBuilderService){
        this.websiteBuilderService = websiteBuilderService;
    }

    @PostMapping
    public String generateWebsite(@RequestBody String message){
        return websiteBuilderService.generate(message);
    }
}
