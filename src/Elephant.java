public class Elephant extends Animal {
    // defaultowy konstruktor wrazie gdyby uzytkownik nic nie wpisal x2
        public Elephant(String name, int age){
            this.name = name;
            this.age = age;
            this.species = "Elephant";
        }
        public Elephant(String name, int age, Feeding_Schedule schedule){
            this.name = name;
            this.age = age;
            this.species = "Elephant";
            this.schedule = schedule;
    }
}
