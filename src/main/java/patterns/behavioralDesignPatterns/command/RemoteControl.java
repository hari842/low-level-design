package patterns.behavioralDesignPatterns.command;

public class RemoteControl {
  private ICommand onCommand;
  private ICommand offCommand;

  
  public void setOnCommand(ICommand onCommand) {
    this.onCommand = onCommand;
  }
  public void setOffCommand(ICommand offCommand) {
    this.offCommand = offCommand;
  }
  public void pressOnButton() {
    onCommand.execute();
  }
  public void pressOffButton() {
    offCommand.execute();
  }
}