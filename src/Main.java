class Event {
    private String title;
    private int price;

    public Event(String title, int price) {
        this.title =title;
        this.price =price;
    }

    public String getTitle() { 
        return title; }
    public void setTitle(String title) { 
        this.title = title; }
    public int getPrice() { 
        return price; }
    public void setPrice(int price) { 
        this.price=price; }

    public void printInfo() {
        System.out.println("Event: " + title + ", price " + price);
    }
}

class Participant {
    private String name;
    private int age;

    public Participant(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() { 
        return name; }
    public void setName(String name) { 
        this.name = name; }
    public int getAge() { 
        return age; }
    public void setAge(int age) { 
        this.age = age; }

    public void printInfo() {
        System.out.println("Participant: " + name + ", age " + age);
    }
}

class Organizer {
    private String name;
    private int experience;

    public Organizer(String name, int experience) {
        this.name =name;
        this.experience = experience;
    }

    public String getName() { 
        return name; }
    public void setName(String name) { 
        this.name= name; }
    public int getExperience() { 
        return experience; }
    public void setExperience(int experience) { 
        this.experience = experience; }

    public void printInfo() {
        System.out.println("Organizer: " + name + ", experience " + experience);
    }
}

public class Main {
    public static void main(String[] args) {
        Event e1 =new Event("Concert", 5000);
        Event e2 =new Event("Hackathon", 1000);
        Participant p1 =new Participant("Dulat", 19);
        Participant p2 =new Participant("Aru", 17);
        Organizer o1 =new Organizer("Aidana", 5);
        Organizer o2 =new Organizer("Arlan", 2);

        e1.printInfo();
        e2.printInfo();
        p1.printInfo();
        p2.printInfo();
        o1.printInfo();
        o2.printInfo();

        if (e1.getPrice() > e2.getPrice()) {
            System.out.println(e1.getTitle() + " is more expensive");
        } else {
            System.out.println(e2.getTitle() + " is more expensive");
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
