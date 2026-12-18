package model;
import Manager.TaskManager;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.Duration;
public class Task {
    TaskManager taskManager = new TaskManager();
    int id;
    String title;
    String description;
    Priority priority;
    Status status;
    LocalDateTime createdAt;
    LocalDateTime deadline;

    DateTimeFormatter datetime_formatted = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
    //example String formatted = datetime_now.format(datetime_formatted);

    //Constructor
    public Task(int id){
        this.id = id;
    }
    public Task(int id, String title, String description, Priority priority, Status status, LocalDateTime createdAt, LocalDateTime deadline){
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.createdAt = createdAt;
        this.deadline = deadline;
    }
    //Setters
    public void set_id(int id){
        this.id = id;
    }
    public void set_title(String title){
        this.title = title;
    }
    public void set_description(String description){
        this.description = description;
    }
    public void set_priority(Priority priority){
        this.priority = priority;
    }
    public void set_status(Status status){
        this.status = status;
    }
    public void set_createdAt(LocalDateTime createdAt){
        this.createdAt = createdAt;
    }
    public void set_deadline(LocalDateTime deadline){
        this.deadline = deadline;
    }
    //Getters
    public int get_id(){
        return id;
    }
    public String get_title(){
        return title;
    }
    public String get_description(){
        return description;
    }
    public Priority get_priority(){
        return priority;
    }
    public Status get_status(){
        return status;
    }
    public LocalDateTime get_createdAt(){
        return createdAt;
    }
    public LocalDateTime get_deadline(){
        return deadline;
    }

    //Complete task
    public void complet_task(){
        this.status = Status.COMPLETED;
    }

    //Get remaining time
    public String get_remaining_time(LocalDateTime deadline){
        if(createdAt.isAfter(deadline)){
            return "Tiempo agotado";
        }

        Duration remaining = Duration.between(LocalDateTime.now(), deadline);

        long days = remaining.toDays();
        long hours = remaining.toHoursPart();
        long minutes = remaining.toMinutesPart();
        long seconds = remaining.toSecondsPart();

        return String.format("%dd %02dh %02dm %02ds", days, hours, minutes, seconds);
    }

    //Display task
    public void display_task(){
        System.out.println("id: "+ get_id());
        System.out.println("title: "+ get_title());
        System.out.println("description: "+ get_description());
        System.out.println("priority: "+ get_priority());
        System.out.println("status: "+ get_status());
        System.out.println("createdAt: "+ get_createdAt());
        System.out.println("deadline: "+ get_deadline());
    }

}



