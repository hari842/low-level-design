package patterns.creationalDesignPatterns.singleton;


public class SingleDesignPattern{

    public static void main(String[] args)
    {
        Logger logger = Logger.getInstance();
        logger.log(" Hari Chandra got logged");

        FromAnotherClass.log("Hari from SingleDesignPattern class");


        LoggerThreadSafe loggerThreadSafe = LoggerThreadSafe.getInstance();   
             loggerThreadSafe.log(" Hari Chandra got logged");

    }
}