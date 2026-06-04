package com.example.blog_app;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class TaskController {
    @GetMapping("/tasks")
    public String tasks(){
        return "tasks";
    }
    
}
