package patterns.behavioralDesignPatterns.command;

public class CommandDesignPattern {
    public static void main(String[] args)
    {

        TV tv = new TV();
        
        // Create Commands
        ICommand turnOn = new TurnOnCommand(tv);
        ICommand turnOff = new TurnOffCommand(tv);



        // Remote Control
        RemoteControl rm = new RemoteControl();
        rm.setOnCommand(turnOn);
        rm.setOffCommand(turnOff);
        rm.pressOnButton();
        rm.pressOffButton();

    }
    
}
