package tasktracker;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class Task{
    public int id;
    public String description;
    public String status;
    public String createdAt;
    public String updatedAt;

    public Task(){}

    public Task(int id, String description){
        this.id = id;
        this.description = description;
        this.status = "todo";
        String now = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        this.createdAt = now;
        this.updatedAt = now;
    }

    @Override 
    public boolean equals(Object a){
        if(!(a instanceof Task)) return false;
        Task tmp = (Task)a;
        return this.id == tmp.id;
    }
}

class TaskArray{
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public void saveToFile(String filePath) throws IOException {
        try (FileWriter writer = new FileWriter(filePath)) {
            Task[] activeTasks = Arrays.copyOf(arr, current);
            gson.toJson(activeTasks, writer);
        }
    }

    public void loadFromFile(String filePath) throws IOException {
    if (!Files.exists(Path.of(filePath))) return;

    try (FileReader reader = new FileReader(filePath)) {
            Task[] loaded = gson.fromJson(reader, Task[].class);
            if (loaded == null) return;

            current = 0;
            int maxId = -1;
            for (Task t : loaded) {
                if (current >= MAX_TASK) break;
                arr[current++] = t;
                if (t.id > maxId) maxId = t.id;
            }
            // Khôi phục lại biến đếm ID tự tăng
            last = maxId + 1;
        }
    }

    public static final int MAX_TASK = 100;
    public int current = 0;
    public static int last = 0;
    Task[] arr = new Task[MAX_TASK];
    public TaskArray(){

    }

    public int find(int a){
        for(int i = 0; i < current; i++){
            if(a == arr[i].id) return i;
        }
        return -1;
    }

    public boolean add(String des){
        Task a = new Task(last, des);
        if(a == null) return false;
        if(current >= MAX_TASK) return false;
        if((find(a.id)) != -1) return false;
        arr[current++] = a;
        last++;
        return true;
    }

    public boolean delete(int a){
        for(int i = 0; i < current; i++){
            if(a == arr[i].id){
                for(int j = i; j < current-1; j++){
                    arr[j] = arr[j+1];
                }
                current--;
                return true;
            }
        }
        return false;
    }

    public boolean update(int id, String des){
        int pos = find(id);
        if(pos == -1) return false;
        arr[pos].description = des;
        final DateTimeFormatter CMM = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        String currtime = LocalDateTime.now().format(CMM);
        arr[pos].updatedAt = currtime;
        return true;
    }   
    
    public boolean markinprogress(int id){
        int pos = find(id);
        if(pos == -1) return false;
        String progress = "in-progress";
        arr[pos].status = progress;
        return true;
    } 
    
    public boolean markdone(int id){
        int pos = find(id);
        if(pos == -1) return false;
        String progress = "done";
        arr[pos].status = progress;
        return true;
    }

    public void listing(){
        for(int i = 0; i < current; i++){
            System.out.println("ID: " + arr[i].id + "description: " + arr[i].description + " " + "status: " + arr[i].status + " " + "created time: " + arr[i].createdAt + " " + "updated time: " + arr[i].updatedAt);
        }
    }
    public void clisting(String s){
        if(s.equals("done")){
            for(int i = 0; i < current; i++){
                if(arr[i].status.equals("done")){
                    System.out.println("ID: " + arr[i].id + "description: " + arr[i].description + " " + "status: " + arr[i].status + " " + "created time: " + arr[i].createdAt + " " + "updated time: " + arr[i].updatedAt);
                }
            }
        }
        else if(s.equals("todo")){
            for(int i = 0; i < current; i++){
                if(arr[i].status.equals("todo")){
                    System.out.println("ID: " + arr[i].id + "description: " + arr[i].description + " " + "status: " + arr[i].status + " " + "created time: " + arr[i].createdAt + " " + "updated time: " + arr[i].updatedAt);
                }
            }
        }
        else if(s.equals("in-progress")){
            for(int i = 0; i < current; i++){
                if(arr[i].status.equals("in-progress")){
                    System.out.println("ID: " + arr[i].id + "description: " + arr[i].description + " " + "status: " + arr[i].status + " " + "created time: " + arr[i].createdAt + " " + "updated time: " + arr[i].updatedAt);
                }
            }
        }
    }
}