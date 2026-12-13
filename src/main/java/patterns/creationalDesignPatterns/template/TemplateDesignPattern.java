package patterns.creationalDesignPatterns.template;

public class TemplateDesignPattern {
    public static void main(String[] args)
    {

        AbstractTemplate espresso = new EspressoCoffee();
        espresso.apply();

        System.out.println("####################");

        AbstractTemplate cappucino = new CappucinoCoffee();
       cappucino.apply();
        
    }
}
