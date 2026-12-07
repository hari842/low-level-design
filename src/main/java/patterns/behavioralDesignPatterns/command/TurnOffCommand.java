package patterns.behavioralDesignPatterns.command;

public class TurnOffCommand implements ICommand {

    private TV tv;

    public TurnOffCommand(TV tv)
    {
        this.tv = tv;
    }

    @Override
    public void execute()
    {
        tv.turnOff();
    } 
    
}
