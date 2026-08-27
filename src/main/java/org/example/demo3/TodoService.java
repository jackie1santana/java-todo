package org.example.demo3;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.client.RestClient;

import java.util.*;


@Service
public class TodoService {
    private final RestClient restClient;

    public TodoService(RestClient restClient) {
        this.restClient = restClient;
    }

    public List<Todo> getTodos () throws Exception {
//
//        ObjectMapper mapper = new ObjectMapper();
//
//        InputStream input = getClass().getResourceAsStream("/todos.json");
        // fetch http
//        Todo todo1 = new Todo(
//                1,
//                "Shopping",
//                true
//        );
//
//        Todo todo2 = new Todo(
//                1,
//                "Shopping",
//                true
//        );

//        return new Todo(
//                1,
//                "Shopping",
//                true
//        );

        int[] nums = {1, 2, 3};
        String[] fixedArr = {"A", "B", "C"};
        ArrayList<String> arr = new ArrayList<>();

        arr.add("mango");
        arr.add("apples");
        arr.add("orange");

        System.out.println(arr);



        System.out.println(Arrays.toString(nums));
        System.out.println(Arrays.toString(fixedArr));


        System.out.println(nums.getClass().getSimpleName());

        return restClient.get()
                .uri("https://jsonplaceholder.typicode.com/todos")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Todo>>() {
                });
    }


    //getTodo by ID
    public Todo getTodoById (int id) throws Exception {

//        ObjectMapper mapper = new ObjectMapper();
//
//        InputStream input = getClass().getResourceAsStream("/todos.json");

        //store in variable
//       List<Todo> todoData = mapper.readValue(
//                input,
//                new TypeReference<List<Todo>>() {}
//        );

        List<Todo> todoData = restClient.get()
                .uri("https://jsonplaceholder.typicode.com/todos")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Todo>>() {});


        //create condition if path id exist? then show array id === path variable

        for (Todo todo : todoData) {
            if(todo.getId() == id){
                return todo;
            }
        }

        throw new RuntimeException("Todo not found");
    }
    public Todo postTodo (@RequestBody final Todo todo){

    //        System.out.println(todo);
    //        return todo;
        return restClient.post()
                .uri("https://jsonplaceholder.typicode.com/todos")
                .body(todo)
                .retrieve()
                .body(Todo.class);
    }

    public Todo putTodo (int id, final Todo todo) throws Exception {

        return restClient.put()
                .uri("https://jsonplaceholder.typicode.com/todos/{id}", id)
                .body(todo)
                .retrieve()
                .body(Todo.class);
    }
    public Todo patchTodo (int id, final Todo todo) throws Exception {
        // Step 1:
        // Retrieve the CURRENT Todo from the API.
        //
        // Why?
        // PATCH is meant to update only the fields that change.
        // We first need the existing object so we don't accidentally
        // overwrite the other properties with null.
        Todo existing = restClient.get()
                .uri("https://jsonplaceholder.typicode.com/todos/{id}", id)
                .retrieve()
                .body(Todo.class);

        // If the Todo doesn't exist, stop here.
        if (existing == null) {
            throw new RuntimeException("Todo not found");
        }

        // Step 2:
        // Only update properties that were actually sent by the client.
        //
        // Example request:
        //
        // {
        //     "completed": true
        // }
        //
        // Since title and userId weren't sent, we leave them alone.
        // This prevents replacing existing values with null.

        if (todo.getCompleted() != null) {
            existing.setCompleted(todo.getCompleted());
        }

        if (todo.getTitle() != null) {
            existing.setTitle(todo.getTitle());
        }

        if (todo.getUserId() != null) {
            existing.setUserId(todo.getUserId());
        }

        // Step 3:
        // Send the UPDATED object instead of the incoming request object.
        //
        // Before:
        // We were sending "todo", which looked like this:
        //
        // {
        //     "userId": null,
        //     "id": null,
        //     "title": null,
        //     "completed": true
        // }
        //
        // Since the other properties were null, they were also sent
        // to the API, which is why they came back as null.
        //
        // Now:
        // We send "existing", which already contains the original data,
        // plus the one field we changed.
        //
        // Example:
        //
        // Existing Todo:
        // {
        //     "userId": 1,
        //     "id": 6,
        //     "title": "Learn Spring Boot",
        //     "completed": false
        // }
        //
        // After merging:
        // {
        //     "userId": 1,
        //     "id": 6,
        //     "title": "Learn Spring Boot",
        //     "completed": true
        // }
        //
        // This resolves the null issue because we're preserving the
        // existing values instead of replacing them with null.

        return restClient.patch()
                .uri("https://jsonplaceholder.typicode.com/todos/{id}", id)
                .body(existing)
                .retrieve()
                .body(Todo.class);
    }
    public ResponseEntity<Void> deleteTodo (int id) throws Exception {

        return restClient.delete()
                .uri("https://jsonplaceholder.typicode.com/todos/{id}", id)
                .retrieve()
                .toBodilessEntity();
    }
}
//create condition if path id exist? then show array id === path variable