package com.example.manager_task.controller;


import com.example.manager_task.dto.CreateTaskRequest;
import com.example.manager_task.dto.TaskStatistics;
import com.example.manager_task.dto.UpdateTaskRequest;
import com.example.manager_task.model.Task;
import com.example.manager_task.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service)
    {
        this.service = service;

    }

    @PostMapping
    public Task createTask(@RequestBody CreateTaskRequest request){

        return service.createTask(request);
    }

    @GetMapping
    public List<Task> getTasks(){
        return service.getTasks();
    }

    @GetMapping("/{id}")
    public Task getTask(@PathVariable Long id){
        return service.getTask(id);

    }
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody UpdateTaskRequest request){

        return service.updateTask(id,request);
    }
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id){
         service.deleteTask(id);
    }

    @PutMapping("/{id}/start")
    public Task startTask(@PathVariable Long id){
        return service.startTask(id);
    }
    @PutMapping("/{id}/complete")
    public Task completeTask(@PathVariable Long id){
        return  service.completeTask(id);
    }
    @GetMapping("/statistics")
    public TaskStatistics getStatistics(){
        return service.getStatistics();


    }

    @GetMapping("/completed")
    public List<Task> getCompletedTasks(){

        return service.getCompletedTasks();
    }
    @GetMapping("/todo")
    public List<Task> getTodoTasks(){
        return service.getTodo();
    }
    @GetMapping("/in-progress")
    public List<Task> getInProgressTasks(){

        return service.getInProgressTask();
    }
    @GetMapping("/search")
    public List<Task> searchTasks(@RequestParam String keyword){

        return service.searchTasks(keyword);
    }
    @GetMapping("/export")
    public String exportTasks () throws Exception{

        return service.exportTasks();
    }

    @GetMapping("/import")
    public String importTasks() throws Exception{
        return service.importTasks();
    }

}
