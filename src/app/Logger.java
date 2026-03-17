package app;
import java.util.ArrayList;
import java.util.List;

public class Logger {
    private static Logger instance;
    private Logger(){}
    public static Logger getInstance(){
        if(instance==null){
            instance = new Logger();
        }
        return instance;
    }

    private List<String> logs = new ArrayList<>();
    public List<String> getAllLogs(){
        return logs;
    }

    public void log(String str){
        logs.add(str);
        System.out.println(str);
    }
}
