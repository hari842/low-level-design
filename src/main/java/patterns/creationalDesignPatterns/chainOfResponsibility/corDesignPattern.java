package patterns.creationalDesignPatterns.chainOfResponsibility;

public class corDesignPattern {
    public static void main(String[] args){
        Approver lead = new Lead();
        Approver manager = new Manager();
        Approver director = new Director();

        lead.setNextApprover(manager);
        manager.setNextApprover(director);


        lead.processLeaveRequest(1000);

    }
    
}
