class Event {
    private String title;
    private int price;

    public Event(String title, int price) {
        this.title=title;
        this.price = price;
    }

    public String getTitle() {
        return title; }

    public int getPrice() {
        return price; }
}

class Participant {
    private String name;
    private int age;

    public Participant(String name, int age) {
        this.name =name;
        this.age =age;
    }

    public String getName() {
        return name; }
    public int getAge() {
        return age; }
}

class Organizer {
    private String name;
    private int experience;

    public Organizer(String name, int experience) {
        this.name =name;
        this.experience =experience;
    }

    public String getName() {
        return name; }
    public int getExperience() {
        return experience; }
}

public class Main {
    public static void main(String[] args) {
        Event e1 =new Event("Concert", 5000);
        Event e2 =new Event("Hackathon", 1000);
        Participant p1 =new Participant("Dulat", 19);
        Participant p2 =new Participant("Aru", 17);
        Organizer o1 =new Organizer("Aidana", 5);
        Organizer o2 =new Organizer("Arlan", 2);

        System.out.println("Event: "+e1.getTitle()+", price " +e1.getPrice());
        System.out.println("Event: "+e2.getTitle()+", price " + e2.getPrice());
        System.out.println("Participant: "+p1.getName()+", age " +p1.getAge());
        System.out.println("Participant: "+p2.getName()+", age " +p2.getAge());
        System.out.println("Organizer: "+o1.getName()+", experience " +o1.getExperience());
        System.out.println("Organizer: "+o2.getName()+", experience " +o2.getExperience());

        if (e1.getPrice() > e2.getPrice()) {
            System.out.println(e1.getTitle() +" is more expensive");
        } else {
            System.out.println(e2.getTitle() +" is more expensive");
        }

        if (p1.getAge() > p2.getAge()) {
            System.out.println(p1.getName() + " is older");
        } else {
            System.out.println(p2.getName() + " is older");
        }

        if (o1.getExperience() > o2.getExperience()) {
            System.out.println(o1.getName() + " is more experienced");
        } else {
            System.out.println(o2.getName() + " is more experienced");
        }
    }
}

