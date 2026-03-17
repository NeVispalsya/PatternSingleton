package app;
public class TestLog1 {
    public TestLog1(){
        Logger logger = Logger.getInstance();
        logger.log("Привет из класса TestLog1");
        System.out.println("ХэшКод логгера - "+Logger.getInstance().hashCode());
    }
}
