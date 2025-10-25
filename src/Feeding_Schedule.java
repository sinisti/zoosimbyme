public class Feeding_Schedule {
    protected String monday;
    protected String tuesday;
    protected String wednesday;
    protected String thursday;
    protected String friday;
    protected String saturday;
    protected String sunday;
    protected String fullSchedule;
    public Feeding_Schedule(String monday, String tuesday, String wednesday, String thursday, String friday, String saturday, String sunday){
        this.monday = monday;
        this.tuesday = tuesday;
        this.wednesday = wednesday;
        this.thursday = thursday;
        this.friday = friday;
        this.saturday = saturday;
        this.sunday = sunday;
        this.fullSchedule = "Monday:" + this.monday + " Tuesday: " + this.tuesday + " Wednesday: " + this.wednesday + " Thursday: " + this.thursday + " Friday: " + this.friday + " Saturday: " + this.saturday + "Sunday: " + this.sunday;
        // dzieki temu da sie robic bardziej elastyczne schedule dla kazdego zwierzecia
    }
}
