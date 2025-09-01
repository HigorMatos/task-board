package com.dio.board;

import com.dio.board.dao.TaskDAO;
import com.dio.board.service.TaskService;
import com.dio.board.ui.TaskBoardConsole;

public class Main {
    public static void main(String[] args) {
        TaskDAO dao = new TaskDAO();
        TaskService service = new TaskService(dao);
        TaskBoardConsole ui = new TaskBoardConsole(service);
        ui.start();
    }
}
