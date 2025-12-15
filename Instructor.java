package university.model;

public class Instructor {
    private int id;
    private String name;
    private String specialization;

    public Instructor(int id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }

    public int getId() { return id; }
    public String getName() { return name; }
}
