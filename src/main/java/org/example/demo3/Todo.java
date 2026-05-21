package org.example.demo3;

public class Todo {

    private Integer id;
    private String title;
    private Boolean completed;

    public Todo(final Integer id, final String title, final Boolean completed){
        this.id = id;
        this.title = title;
        this.completed = completed;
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

}
