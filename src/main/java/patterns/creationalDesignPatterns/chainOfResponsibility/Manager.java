package patterns.creationalDesignPatterns.chainOfResponsibility;

public class Manager  extends Approver{

    @Override
    public void processLeaveRequest(int numOfDays)
    {
        if(numOfDays > 5)
        {
                nextApprover.processLeaveRequest(numOfDays);
        }
        else
        {
                
                System.out.println("APPROVED BY MANAGER");
        }
    }
    
}
