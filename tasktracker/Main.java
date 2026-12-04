package tasktracker;

public class Main {
    private static final String FILE_PATH = "tasks.json";

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java ... tasktracker.Main <command> [arguments]");
            return;
        }

        TaskArray taskList = new TaskArray();
        try {
            taskList.loadFromFile(FILE_PATH);

            switch (args[0]) {
                case "add":
                    if (args.length >= 2 && taskList.add(args[1])) {
                        taskList.saveToFile(FILE_PATH);
                        System.out.println("Task added successfully (ID: " + (TaskArray.last - 1) + ")");
                    }
                    break;
                case "update":
                    if (args.length >= 3 && taskList.update(Integer.parseInt(args[1]), args[2])) {
                        taskList.saveToFile(FILE_PATH);
                    }
                    break;
                case "delete":
                    if (args.length >= 2 && taskList.delete(Integer.parseInt(args[1]))) {
                        taskList.saveToFile(FILE_PATH);
                    }
                    break;
                case "mark-in-progress":
                    if (args.length >= 2 && taskList.markinprogress(Integer.parseInt(args[1]))) {
                        taskList.saveToFile(FILE_PATH);
                    }
                    break;
                case "mark-done":
                    if (args.length >= 2 && taskList.markdone(Integer.parseInt(args[1]))) {
                        taskList.saveToFile(FILE_PATH);
                    }
                    break;
                case "list":
                    if (args.length == 1) taskList.listing();
                    else taskList.clisting(args[1]);
                    break;
                default:
                    System.out.println("Lenh khong hop le.");
            }
        } catch (Exception e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }
}