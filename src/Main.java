import java.beans.FeatureDescriptor;
public class Main {
    public static void main(String[] args) {
        // ustawianie schedule
        Feeding_Schedule lionSchedule = new Feeding_Schedule("7am/10am/1pm/4pm 2kg beef", "7am/10am/1pm/4pm 2kg lamb", "7am/10am/1pm/4pm 2kg chicken", "7am/10am/1pm/4pm 2kg fish", "7am/10am/1pm/4pm 2kg vegan", "7am/10am/1pm/4pm 2kg beef", "7am/10am/1pm/4pm 2kg soup");
        Feeding_Schedule monkeySchedule= new Feeding_Schedule("5am/12am/4pm/8pm 1 banana","5am/12am/4pm/8pm 1 banana","5am/12am/4pm/8pm 1 banana","5am/12am/4pm/8pm 1 banana","5am/12am/4pm/8pm 1 banana","5am/12am/4pm/8pm 1 banana","5am/12am/4pm/8pm 60kg banana");
        Feeding_Schedule elephantSchedule= new Feeding_Schedule("7am/10am/1pm/4pm 60kg grass","7am/10am/1pm/4pm 60kg leaves","7am/10am/1pm/4pm 60kg fruits","7am/10am/1pm/4pm 60kg tree bark","7am/10am/1pm/4pm 60kg roots","7am/10am/1pm/4pm 60kg twigs","7am/10am/1pm/4pm 60kg shrubs");
        // ustawianie zwierzat
        Animal Elephant = new Elephant("Franek.",312, elephantSchedule);
        Animal Monkey = new Monkey("My soloq team8s", 7,monkeySchedule);
        Animal Lion = new Lion("Simba", 120, lionSchedule);
        // wypisywanie schedule
        System.out.println(Lion.getSchedule());
        System.out.println(Elephant.getSchedule());
        System.out.println(Monkey.getSchedule());
        // bieganie karmienia
        Lion.feed();
        Monkey.feed();
        Elephant.feed();
    }
}