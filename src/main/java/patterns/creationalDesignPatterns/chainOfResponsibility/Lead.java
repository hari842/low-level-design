package patterns.creationalDesignPatterns.chainOfResponsibility;

public class Lead  extends Approver{

    @Override 
    public void processLeaveRequest(int numOfDays){
        if(numOfDays > 3)
        {
            nextApprover.processLeaveRequest(numOfDays);
        }
        else
        {
                
                System.out.println("APPROVED BY LEAD");
        }
    }
    
}
