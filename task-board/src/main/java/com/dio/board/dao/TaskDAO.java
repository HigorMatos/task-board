package com.dio.board.dao;

import com.dio.board.entity.Task;
import java.util.ArrayList;
import java.util.List;

public class TaskDAO {
    private List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public Task addTask(String title, String description) {
        Task task = new Task(nextId++, title, description, "TODO");
        tasks.add(task);
        return task;
    }

    public List<Task> getAllTasks() {
        return tasks;
    }

    public Task findById(int id) {
        return tasks.stream().filter(t -> t.getId() == id).findFirst().orElse(null);
    }
}
