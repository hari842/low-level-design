package patterns.creationalDesignPatterns.chainOfResponsibility;

public class Director  extends Approver{

    @Override 
    public void processLeaveRequest(int numOfDays){
        if(numOfDays > 10)
        {
                System.out.println("NOT APPROVED , TOO MUCH LEAVES BY DIRECTOR");
        }
        else
        {
                System.out.println("APPROVED BY DIRECTOR");
                
        }
    }
    
}
