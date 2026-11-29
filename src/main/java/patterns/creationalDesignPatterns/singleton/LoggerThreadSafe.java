package patterns.creationalDesignPatterns.singleton;

public class LoggerThreadSafe {

    public static volatile LoggerThreadSafe logger = null;
    public LoggerThreadSafe(){}


    public static LoggerThreadSafe getInstance()
    {
        if(logger == null)
        {
            synchronized(Logger.class)
            {
                if(logger == null)
                {
                    logger = new LoggerThreadSafe();
                }
            }
        
        }
            return logger;
    }

        public void log(String log)
    {
           System.out.println(
        "Logger From LoggerThreadSafe: " + log + " | Object reference: " + this
    );
    }


    
}
