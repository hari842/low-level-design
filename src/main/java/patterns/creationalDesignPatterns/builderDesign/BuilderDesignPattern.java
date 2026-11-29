package patterns.creationalDesignPatterns.builderDesign;

public class BuilderDesignPattern {
    public static void main(String[] args){
  
//The flow is:
// 1. new UserBuilder.Builder() creates a Builder object. It starts with default values.
// 2. .name(), .gender(), and .age() set values in that same builder object. Each method returns this—a reference to the same builder.
// 3. .build() calls new UserBuilder(this). Here, this refers to the configured Builder object.
// 4. The UserBuilder constructor copies the values from the builder into a new UserBuilder object.
// 5. build() returns that final object, and it gets assigned to user.
// So yes: create a temporary builder → fill it with values → build and return the final object.

// One small correction: it’s not necessarily a “dummy” builder. It’s a real object, but its job is only to help construct the final UserBuilder object.
    UserBuilder user = new UserBuilder.Builder()
        .name("hari")
        .gender("male")
        .age("26")
        .build();
    
        System.out.println(user);
    }
}
