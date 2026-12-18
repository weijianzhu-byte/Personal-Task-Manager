import Manager.TaskManager;
import model.*;

import java.time.LocalDateTime;
import java.util.Scanner;
public class Main{
    public static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        Task test = new Task(2);
        TaskManager test_mng = new TaskManager();
        int option;
        do{
            System.out.print("""
                ================================
                       PERSONAL TASK MANAGER
                ================================
                
                1. Create a new task
                2. Show all tasks
                3. Search task by ID
                4. Complete a task
                5. Delete a task
                6. Show pending tasks
                7. Save tasks to file
                8. Load tasks from file
                9. Exit
                
                Choose an option:
                """);
            option = input.nextInt();
            input.nextLine();
            switch (option){
                case 1->{
                    Task newtask = new Task(1,"no lo se","nada",Priority.HIGH,Status.IN_PROGRESS,LocalDateTime.of(2026, 12, 17, 18, 30),LocalDateTime.of(2026, 12, 25, 18, 30));
                    test_mng.add_task(newtask);
                }
                case 2->{
                    test.display_task();
                }
                case 3->{
                    System.out.print("id: ");
                    int id = input.nextInt();
                    input.nextLine();
                    test_mng.findTaskById(id);
                }
                case 4->{
                    System.out.print("id: ");
                    int id = input.nextInt();
                    input.nextLine();
                    test_mng.complet_task(id);

                }
                case 5->{
                    System.out.print("id: ");
                    int id = input.nextInt();
                    input.nextLine();
                    test_mng.delete_task(id);
                }
                case 6->{
                    test_mng.show_Pending_Tasks();
                }
                case 7->{
                    System.out.println("id: ");
                    int id = input.nextInt();
                    input.nextLine();
                    System.out.println();
                    System.out.println("name file: ");
                    String name_file = input.nextLine();
                    input.nextLine();
                    test_mng.saveToFile(id,name_file);
                }
                case 8->{
                    System.out.println("id: ");
                    int id = input.nextInt();
                    input.nextLine();
                    System.out.println();
                    System.out.println("name file: ");
                    String name_file = input.nextLine();
                    input.nextLine();
                    test_mng.loadFromFile(id,name_file);
                }
                case 9->{
                    System.out.println("Exit");
                    break;
                }

            }
        }while(true);

    }

}


