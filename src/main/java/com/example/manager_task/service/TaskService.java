package com.example.manager_task.service;

import com.example.manager_task.dto.CreateTaskRequest;
import com.example.manager_task.dto.TaskStatistics;
import com.example.manager_task.dto.UpdateTaskRequest;
import com.example.manager_task.exception.TaskNotFoundException;
import com.example.manager_task.model.Task;
import com.example.manager_task.model.TaskStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;


@Service
public class TaskService {
    private final List<Task> tasks = new ArrayList<>();
    private Long nextId = 1L;

    public Task createTask(CreateTaskRequest request){

        if(request.title() == null ||
                request.title().isBlank()){

            throw new RuntimeException(
                    "Task title is required"
            );
        }

        if(request.title().length() > 100){

            throw new RuntimeException(
                    "Task title cannot exceed 100 characters"
            );
        }

        Task task = new Task(
                nextId++,
                request.title(),
                request.description(),
                TaskStatus.TODO
        );
        tasks.add(task);

        return task;
    }

    public List<Task> getTasks(){
        return tasks;
    }

    public Task getTask(Long id){

        return tasks.stream()
                .filter(task ->
                        task.id().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new TaskNotFoundException(
                                "Task not found"
                        ));
    }

    public Task updateTask(Long id, UpdateTaskRequest request){

        Task existing = getTask(id);
        tasks.remove(existing);

        Task updated = new Task(

                id,
                request.title(),
                request.description(),
                existing.status()
        );

        tasks.add(updated);
        return updated;

    }

    public TaskStatistics getStatistics(){

        long total = tasks.size();

        long todo = tasks.stream().filter(task -> task.status() == TaskStatus.TODO).count();
        long inProgress = tasks.stream().filter(task -> task.status() == TaskStatus.IN_PROGRESS).count();
        long done = tasks.stream().filter(task -> task.status() == TaskStatus.DONE).count();

        return new TaskStatistics(
                total,
                todo,
                inProgress,
                done

        );
    }

    public List<Task> getCompletedTasks(){

        return tasks.stream().filter(task -> task.status() == TaskStatus.DONE).toList();

    }

    public List<Task> getInProgressTask(){

        return tasks.stream().filter(task -> task.status() == TaskStatus.IN_PROGRESS).toList();
    }
    public List<Task> getTodo(){
        return tasks.stream().filter(task -> task.status() == TaskStatus.TODO).toList();
    }

    public void deleteTask(Long id){

        Task task = getTask(id);
        tasks.remove(task);
    }

    public Task startTask(Long id){
        Task task = getTask(id);
        if(task.status() != TaskStatus.TODO){
            throw new RuntimeException("Task already started");
        }
        Task updated = new Task(
                task.id(),
                task.title(),
                task.description(),
                TaskStatus.IN_PROGRESS
        );
        tasks.remove(task);
        tasks.add(updated);
        return updated;

    }

    public Task completeTask(Long id){

        Task task = getTask(id);

        if(task.status() != TaskStatus.IN_PROGRESS){
            throw new RuntimeException("Task must be IN_PROGRESS first to complete");
        }

        Task updated = new Task(
                task.id(),
                task.title(),
                task.description(),
                TaskStatus.DONE

        );
        tasks.remove(task);
        tasks.add(updated);
        return updated;
    }

    public List<Task> searchTasks(String keyword){

        return tasks.stream()
                .filter(task -> task.title()
                        .toLowerCase().contains(keyword.toLowerCase())).toList();


    }

    public String exportTasks() throws Exception {


        List<String> lines = tasks.stream()
                        .map(task ->
                                task.id()
                                        + "|"
                                        + task.title()
                                        + "|"
                                        + task.description()
                                        + "|"
                                        + task.status()
                        ).toList();

        Files.write(
                Path.of("tasks.txt"),
                lines
        );

        return "Tasks exported successfully";
    }

    public String importTasks() throws Exception{

        List<String> lines = Files.readAllLines(Path.of("tasks.txt"));

        for(String line: lines){

            String[] parts = line.split(("\\|"));

           Task task = new Task(
                   Long.parseLong(parts[0]),
                   parts[1],
                   parts[2],
                   TaskStatus.valueOf(parts[3])

           );
           tasks.add(task);

        }
        return "task imported successfully";
    }

}

