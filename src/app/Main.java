package app;
public class Main {
    public static void main(String[] args) {
        Logger logger = Logger.getInstance();
        logger.log("Привет из класса Main");
        System.out.println("ХэшКод логгера - "+Logger.getInstance().hashCode());
        TestLog1 testLog1 = new TestLog1();
        TestLog2 testLog2 = new TestLog2();
        System.out.println(logger.getAllLogs());
    }
}