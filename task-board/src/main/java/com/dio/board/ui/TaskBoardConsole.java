package com.dio.board.ui;

import com.dio.board.service.TaskService;
import com.dio.board.entity.Task;
import java.util.Scanner;

public class TaskBoardConsole {
    private TaskService service;
    private Scanner scanner = new Scanner(System.in);

    public TaskBoardConsole(TaskService service) {
        this.service = service;
    }

    public void start() {
        while (true) {
            System.out.println("\n--- Task Board ---");
            System.out.println("1. Criar Tarefa");
            System.out.println("2. Listar Tarefas");
            System.out.println("3. Mover Tarefa");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> createTask();
                case 2 -> listTasks();
                case 3 -> moveTask();
                case 0 -> { return; }
                default -> System.out.println("Opção inválida!");
            }
        }
    }

    private void createTask() {
        System.out.print("Título: ");
        String title = scanner.nextLine();
        System.out.print("Descrição: ");
        String desc = scanner.nextLine();
        Task t = service.createTask(title, desc);
        System.out.println("Criada: " + t);
    }

    private void listTasks() {
        for (Task t : service.listTasks()) {
            System.out.println(t);
        }
    }

    private void moveTask() {
        System.out.print("ID da tarefa: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Novo status (TODO, DOING, DONE): ");
        String status = scanner.nextLine();
        if (service.moveTask(id, status)) {
            System.out.println("Tarefa atualizada!");
        } else {
            System.out.println("Tarefa não encontrada!");
        }
    }
}
