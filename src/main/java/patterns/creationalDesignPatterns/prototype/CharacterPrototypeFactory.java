package patterns.creationalDesignPatterns.prototype;

public class CharacterPrototypeFactory {

    private final Character prototypeCharacter;

    public CharacterPrototypeFactory()
    {
        prototypeCharacter =  new Character("Hari" , "100");
    }



    public Character characterPrototypeFactoryToChangeName(String name)
    {
        Character character = prototypeCharacter.clone();
        character = new Character(name, character.health);
        return character;
    }


        public Character characterPrototypeFactoryToChangeHealth(String health)
    {
        Character character = prototypeCharacter.clone();
        character = new Character(character.name, health);
        return character;
    }
    
}
