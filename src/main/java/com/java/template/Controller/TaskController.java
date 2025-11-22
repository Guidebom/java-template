package com.java.template.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/task")
public class TaskController {

    //implement GET
    @GetMapping("/list")
    public String getList()
    {
        return "";
    }

    //implement POST
    @PostMapping("/create")
    public String addTask()
    {
        return "";
    }

    //implement PUT
    @PutMapping("/change")
    public String editTask()
    {
        return "";
    }

    //implement DELETE
    @DeleteMapping("/remove")
    public String deleteTask()
    {
        return "";
    }
}
