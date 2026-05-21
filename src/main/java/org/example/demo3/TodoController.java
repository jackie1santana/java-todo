package org.example.demo3;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/software-engineers")
public class TodoController {

    @GetMapping
    public Todo getTodo (){
        return new Todo(
                1,
                "Shopping",
                true
        );
    }

    @PostMapping
    public Todo getTodo (){
        return new Todo(
                1,
                "Shopping",
                true
        );
    }
}
