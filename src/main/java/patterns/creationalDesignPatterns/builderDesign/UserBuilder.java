package patterns.creationalDesignPatterns.builderDesign;

public class UserBuilder {
    private final  String name;
    private final String gender;
    private final String age;
    private final String aadhaar;



    public UserBuilder(Builder builder)
    {
        this.name = builder.name;
        this.gender = builder.gender;
        this.age = builder.age;
        this.aadhaar = builder.aadhaar;
    }


    public static class Builder {

    private  String name;
    private String gender;
    private String age;
    private String aadhaar;

    public Builder name(String name)
    {
        this.name = name;
        return this;
    }

    public Builder gender(String gender)
    {
        this.gender = gender;
        return this;

    }

    public Builder age(String age)
    {
        this.age = age;
        return this;
    }

    public Builder aadhaar(String aadhaar)
    {
        this.aadhaar = aadhaar;
        return this;
    }

    public UserBuilder build()
    {
        return new UserBuilder(this);
    }

    }

            @Override
    public String toString() {
        return "User{name='" + name + "', gender='" + gender + "', age=" + age + ", aadhaar : " + aadhaar + "}";
    }



    
}
