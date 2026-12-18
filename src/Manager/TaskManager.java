package Manager;
import model.Status;
import model.Task;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
import java.io.IOException;
import java.io.FileWriter;
import java.io.FileNotFoundException;

public class TaskManager {
    private ArrayList<Task> tasks = new ArrayList<>();

    public void add_task(Task task){
        tasks.add(task);
    }

    public void show_task(){
        for(Task task : tasks){
            task.display_task();
            System.out.println();
        }
    }
    public void findTaskById(int id){
        for (int i = 0; i<tasks.size();i++){
            Task task =tasks.get(i) ;

            if(task.get_id() == id){
                System.out.println("found Task ");
                System.out.println("in task(" + i + ")");
            }else{
                System.out.println("not found");
            }
        }
    }
    public void complet_task(int id) {
        for (int j = 0; j < tasks.size(); j++) {
            Task task = tasks.get(j);
            if (task.get_id() == id) {
                tasks.get(j).complet_task();
            }else{
                System.out.println("not found");
            }
        }
    }
    public void delete_task(int id){
        for (int j = 0; j < tasks.size(); j++) {
            Task task = tasks.get(j);
            if (task.get_id() == id) {
                tasks.remove(j);
                System.out.println("Deleted");
            }else{
                System.out.println("not found");
            }
        }
    }
    public void show_Pending_Tasks(){
        for (int j = 0; j < tasks.size(); j++) {
            boolean have_pending_task = true;
            Task task = tasks.get(j);
                if(task.get_status().equals(Status.PENDING)){
                    have_pending_task = false;
                    task.display_task();
                }
                if(!have_pending_task){
                    System.out.println("no hay");
                }
        }
    }
    public void saveToFile(int id, String name_file){
        for (int j = 0; j < tasks.size(); j++) {
            Task task = tasks.get(j);
            if (task.get_id() == id) {
                File new_file = new File("C:\\Users\\w.zhu\\IdeaProjects\\Personal Task Manager\\" + name_file);
                try {
                    if (new_file.createNewFile()) {
                        System.out.println("File created in: " + new_file.getAbsolutePath());
                    } else {
                        System.out.println("El archivo ya existe.");
                    }

                } catch (IOException ioe) {
                    System.out.println("Error");
                    ioe.printStackTrace();
                }

                try(FileWriter writer = new FileWriter("C:\\Users\\w.zhu\\IdeaProjects\\Personal Task Manager\\" + name_file)){
                    writer.write("id: "+ task.get_id());
                    writer.write("\ntitle: "+ task.get_title());
                    writer.write("\ndescription: "+ task.get_description());
                    writer.write("\npriority: "+ task.get_priority());
                    writer.write("\nstatus: "+ task.get_status());
                    writer.write("\ncreatedAt: "+ task.get_createdAt());
                    writer.write("\ndeadline: "+ task.get_deadline());

                    writer.close();
                    System.out.println("Successfully wrote to the file.");
                }catch (IOException ioe){
                    System.out.println("Error");
                    ioe.printStackTrace();
                }
            }
        }
    }
    public void loadFromFile(int id, String name_file){
        for (int j = 0; j < tasks.size(); j++) {
            Task task = tasks.get(j);
            if (task.get_id() == id) {
                try (Scanner myReader = new Scanner("C:\\Users\\w.zhu\\IdeaProjects\\Personal Task Manager\\" + name_file)) {
                    while (myReader.hasNextLine()) {
                        String data = myReader.nextLine();
                        System.out.println(data);
                    }
                }catch(Exception e){
                    e.printStackTrace();
                }
            }
        }

    }

}
