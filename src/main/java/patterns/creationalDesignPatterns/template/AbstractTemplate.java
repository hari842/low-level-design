package patterns.creationalDesignPatterns.template;

public abstract class AbstractTemplate {
    
    public void apply()
    {
         onMachine();
         onHeater();
         onHotWater();
         onAddCoffee();
         shutoffMachine();
    }

    public void onMachine()
    {
        System.out.println("ON MACHINE");
    }

    public void onHeater()
    {
        System.out.println("ON HEATER");
    }
    public void onHotWater()
    {
        System.out.println("ON HOT WATER");
    }


    public abstract void onAddCoffee();

    public void shutoffMachine()
    {
        System.out.println("SHUT OFF MACHINE");
    }




}
