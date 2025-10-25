public class Lion extends Animal{
    // defaultowy konstruktor wrazie gdyby uzytkownik nic nie wpisal
    public Lion(String name, int age){
        this.name = name;
        this.age = age;
        this.species = "Lion";
    }
    public Lion(String name, int age, Feeding_Schedule schedule){
        this.name = name;
        this.age = age;
        this.species = "Lion";
        this.schedule = schedule;
    }

}
