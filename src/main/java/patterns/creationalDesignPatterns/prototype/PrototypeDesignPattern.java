package patterns.creationalDesignPatterns.prototype;

public class PrototypeDesignPattern {
    public static void main(String[] args)
    {
        CharacterPrototypeFactory characterPrototypeFactory = new CharacterPrototypeFactory();
        Character hari = characterPrototypeFactory.characterPrototypeFactoryToChangeName("Hari");
        hari.display();


        Character chandra = characterPrototypeFactory.characterPrototypeFactoryToChangeName("Chandra");
        chandra.display();



        Character hariHealth = characterPrototypeFactory.characterPrototypeFactoryToChangeHealth("2000");
        hariHealth.display();


        Character chandraHealth = characterPrototypeFactory.characterPrototypeFactoryToChangeHealth("1000");
        chandraHealth.display();

    }
}
