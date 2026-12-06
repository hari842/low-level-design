package patterns.creationalDesignPatterns.prototype;

public class Character implements Cloneable{

    protected final String name;
    protected final String health;


    public Character(String name , String health)
    {
        this.name = name;
        this.health = health;
    }

    @Override 
    public Character clone() 
    {
        try{
          return (Character) super.clone();
    }
    catch(CloneNotSupportedException e)
    {
        throw new RuntimeException(e);
    }
}

public void display()
{
    System.err.println("Name : " + name + ", Health : " + health);
}

    public String getHealth()
    {
        return health;
    }
}
