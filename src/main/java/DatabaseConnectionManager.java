public class DatabaseConnectionManager {
    private static final DatabaseConnectionManager instance = new DatabaseConnectionManager();
    private DatabaseConnectionManager() {}

    public static DatabaseConnectionManager getInstance() {
        return instance;
    }

    public String execute() {
        return "Executing Database Connection Manager";
    }
}
