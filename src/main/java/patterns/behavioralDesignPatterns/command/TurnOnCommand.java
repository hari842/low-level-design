package patterns.behavioralDesignPatterns.command;

public class TurnOnCommand  implements ICommand{

    private TV tv;

    public TurnOnCommand(TV tv)
    {
        this.tv = tv;
    }

    @Override
    public void execute()
    {
        tv.turnOn();
    }    
}
