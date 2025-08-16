import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        TaskList taskList = new TaskList();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Gerenciador de Tarefas ===");
            System.out.println("1. Adicionar Tarefa");
            System.out.println("2. Listar Tarefas");
            System.out.println("3. Marcar Tarefa como Concluída");
            System.out.println("4. Remover Tarefa");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                int option = Integer.parseInt(scanner.nextLine());
                switch (option) {
                    case 1:
                        System.out.print("Digite a descrição da tarefa: ");
                        String description = scanner.nextLine();
                        taskList.addTask(description);
                        System.out.println("Tarefa adicionada com sucesso!");
                        break;
                    case 2:
                        taskList.listTasks();
                        break;
                    case 3:
                        System.out.print("Digite o ID da tarefa para marcar como concluída: ");
                        int completeId = Integer.parseInt(scanner.nextLine());
                        taskList.completeTask(completeId);
                        break;
                    case 4:
                        System.out.print("Digite o ID da tarefa para remover: ");
                        int removeId = Integer.parseInt(scanner.nextLine());
                        taskList.removeTask(removeId);
                        break;
                    case 5:
                        running = false;
                        System.out.println("Saindo...");
                        break;
                    default:
                        System.out.println("Opção inválida! Tente novamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite um número válido.");
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
        scanner.close();
    }
}

class Task {
    private static int idCounter = 1;
    private int id;
    private String description;
    private boolean completed;

    public Task(String description) {
        this.id = idCounter++;
        this.description = description;
        this.completed = false;
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Tarefa: " + description + " | Concluída: " + (completed ? "Sim" : "Não");
    }
}

class TaskList {
    private List<Task> tasks;

    public TaskList() {
        this.tasks = new ArrayList<>();
    }

    public void addTask(String description) {
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("A descrição da tarefa não pode ser vazia.");
        }
        tasks.add(new Task(description));
    }

    public void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.");
            return;
        }
        System.out.println("\nLista de Tarefas:");
        for (Task task : tasks) {
            System.out.println(task.toString());
        }
    }

    public void completeTask(int id) {
        Task task = findTaskById(id);
        if (task != null) {
            task.setCompleted(true);
            System.out.println("Tarefa marcada como concluída!");
        } else {
            throw new IllegalArgumentException("Tarefa com ID " + id + " não encontrada.");
        }
    }

    public void removeTask(int id) {
        Task task = findTaskById(id);
        if (task != null) {
            tasks.remove(task);
            System.out.println("Tarefa removida com sucesso!");
        } else {
            throw new IllegalArgumentException("Tarefa com ID " + id + " não encontrada.");
        }
    }

    private Task findTaskById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }
}
