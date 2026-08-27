package org.example.demo3;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping("/todos")
    @ResponseStatus(HttpStatus.OK)
    public List<Todo> getTodos () throws Exception {
        return todoService.getTodos();
    }

    @GetMapping("/todos/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Todo getTodoById (@PathVariable int id) throws Exception {
        return todoService.getTodoById(id);
    }

    @PostMapping("/todos/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public Todo postTodo (@RequestBody final Todo todo){
        return todoService.postTodo(todo);
    }

    @PutMapping("/todos/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public Todo putTodo (@PathVariable int id, @RequestBody final Todo todo) throws Exception {
        return todoService.putTodo(id, todo);
    }
    @PatchMapping("/todos/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public Todo patchTodo (@PathVariable int id, @RequestBody final Todo todo) throws Exception {
        return todoService.patchTodo(id, todo);
    }
    @DeleteMapping("/todos/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> deleteTodo (@PathVariable int id) throws Exception {
        return todoService.deleteTodo(id);
    }
}

//create update, delete, patch
//reverse a string, for loops , objects and nested arrays & hash maps