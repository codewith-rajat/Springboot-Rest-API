package com.example.springbootssb;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class TodoController {
    private List<Todo> todoList;
    public TodoController(){
        todoList = new ArrayList<>();
        todoList.add(new Todo(1,false,"Todo 1", 1));
        todoList.add(new Todo(2,true,"Todo 2", 2));
    }
//    @GetMapping("/todos")
//    public List<Todo> getTodos(){
//        return todoList;
//    }

    @GetMapping("/todos")
    public ResponseEntity<List<Todo>> getTodos(){
        return ResponseEntity.status(HttpStatus.OK).body(todoList);
    }

    @GetMapping("/todos/{id}")
    public ResponseEntity<Todo> getTodoByID(@PathVariable Long id){
        for(Todo t : todoList){
            if(t.getId() ==id) return ResponseEntity.ok(t);
        }
        return ResponseEntity.notFound().build();
    }

//    @PostMapping("/todos")
////    @ResponseStatus(HttpStatus.CREATED)
////  We can use this annotation to set Status code
//    public Todo createTodo(@RequestBody Todo newTodo){
//        todoList.add(newTodo);
//        return newTodo;
//    }

    @PostMapping("/todos")
    public ResponseEntity<Todo> createTodo(@RequestBody Todo newTodo){
        todoList.add(newTodo);
        return  ResponseEntity.status(HttpStatus.CREATED).body(newTodo);
    }
}
