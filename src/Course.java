public class Course {
    private String name;
    private String instructor;
    private int credits;

    public Course(String name, String instructor, int credits){
        this.name = name;
        this.instructor = instructor;
        this.credits = credits;
    }

    public void display(){
        System.out.println("Name: " + name);
        System.out.println("Instructor: " + instructor);
        System.out.println("Credits: " + credits);
    }
}
