public class Monkey extends Animal {
    // defaultowy konstruktor wrazie gdyby uzytkownik nic nie wpisal x3
    public Monkey(String name, int age){
        this.name = name;
        this.age = age;
        this.species = "Monkey";
    }
    public Monkey(String name, int age, Feeding_Schedule schedule){
        this.name = name;
        this.age = age;
        this.species = "Monkey";
        this.schedule = schedule;
    }
}
