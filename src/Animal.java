public class Animal implements Feedable{
    protected String name;
    protected int age;
    protected String species;
    protected Feeding_Schedule schedule;
    // pusty kosntruktor bo krzyczal na mnie intelij
    public Animal() {
            this.name = "Name";
            this.age = 0;
    }
    // autentyczny konstruktor
    public Animal(String name, int age, String species){
        this.name = name;
        this.age = age;
        this.species = species;
    }
    // gettery
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getSpecies() { return species; }
    public void assignSchedule(Feeding_Schedule schedule){ this.schedule = schedule; }
    public String getSchedule(){
        return this.schedule.fullSchedule;
    }
    // karmienie
    public void feed(){
        if(this.name.equals("My soloq team8s")){
            System.out.println(this.name + " are fed");
        }else{
            System.out.println(this.name + " has been fed");
        }

    };
}
