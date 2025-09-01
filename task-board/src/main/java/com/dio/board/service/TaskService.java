package com.dio.board.service;

import com.dio.board.dao.TaskDAO;
import com.dio.board.entity.Task;
import java.util.List;

public class TaskService {
    private TaskDAO dao;

    public TaskService(TaskDAO dao) {
        this.dao = dao;
    }

    public Task createTask(String title, String description) {
        return dao.addTask(title, description);
    }

    public List<Task> listTasks() {
        return dao.getAllTasks();
    }

    public boolean moveTask(int id, String newStatus) {
        Task task = dao.findById(id);
        if (task != null) {
            task.setStatus(newStatus);
            return true;
        }
        return false;
    }
}
