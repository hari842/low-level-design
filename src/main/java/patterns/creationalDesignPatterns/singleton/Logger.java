package patterns.creationalDesignPatterns.singleton;

public class Logger {

    public static Logger logger = null;

    public Logger()
    {}


    public static Logger getInstance()
    {
        if(logger == null)
        {
            logger =  new Logger();
        }
        return logger;
    }

    public void log(String log)
    {
           System.out.println(
        "Log: " + log + " | Object reference: " + this
    );
    }

    
}
