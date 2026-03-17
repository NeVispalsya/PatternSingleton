package app;
public class TestLog2 {
    public TestLog2(){
        Logger logger = Logger.getInstance();
        logger.log("Привет из класса TestLog2");
        System.out.println("ХэшКод логгера - "+Logger.getInstance().hashCode());
    }
}
