package patterns.creationalDesignPatterns.singleton;

public class FromAnotherClass {
    
    public static void log(String message)
    {
        Logger logger = Logger.getInstance();
        logger.log(" Prasad is in FromAnotherClass");
    }
}
