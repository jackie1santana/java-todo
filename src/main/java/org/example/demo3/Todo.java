
package org.example.demo3;
import org.springframework.stereotype.Component;

import java.util.Objects;

public class Todo {

    private Integer userId;
    private Integer id;
    private String title;
    private Boolean completed;

    // Jackson uses this constructor when converting JSON into Todo.
    public Todo() {
    }

    //leave
//    public Todo() {
//    }
    // this empty
    //because that lines means, Create an empty Todo, then Jackson can call the setters with this below as  an example

//   Todo todo = new Todo();
//
//todo.setUserId(1);
//todo.setId(6);
//todo.setTitle("Learn Spring Boot");
//todo.setCompleted(false);

    // Use this constructor when manually creating a Todo.
//    public Todo(
//            final Integer userId,
//            final Integer id,
//            final String title,
//            final Boolean completed
//    ) {
//        this.userId = userId;
//        this.id = id;
//        this.title = title;
//        this.completed = completed;
//    }

    public Integer getUserId(){
        return userId;
    }
    public Integer getId() {

        return id;
    }
    public String getTitle(){
        return title;
    }
    public Boolean getCompleted(){
        return completed;
    }
    public void setId(Integer id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setCompleted(Boolean completed) {
        this.completed = completed;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    @Override
        public boolean equals ( final Object object){

            if (this == object) {
                return true;
            }

            if (object == null || getClass() != object.getClass()) {
                return false;
            }

            final Todo todo = (Todo) object;

            return Objects.equals(userId, todo.userId)
                    && Objects.equals(id, todo.id)
                    && Objects.equals(title, todo.title)
                    && Objects.equals(completed, todo.completed);
        }


    @Override
    public int hashCode() {
        return Objects.hash(
                userId,
                id,
                title,
                completed
        );
    }


@Override
    public String toString() {

        return "Todo{" +
                "userId=" + userId +
                "id=" + id +
                ", title='" + title + '\'' +
                ", completed=" + completed +
                '}';
    }

//    // MAIN METHOD
//    public static void main(final String[] args) {
//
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
//
//        // Test equals()
//        System.out.println(
//                todo1.equals(todo2)
//        );
//
//        // Test hashCode()
//        System.out.println(
//                todo1.hashCode()
//        );
//
//        System.out.println(
//                todo2.hashCode()
//        );
//
//        // Test toString()
//        System.out.println(todo1);
//    }
}