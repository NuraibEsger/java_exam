public class OnlineCourse extends Course {
    private String platform;
    private int duration;
    public OnlineCourse(String name, String instructor, int credits, String platform, int duration) {
        super(name, instructor, credits);
        this.platform = platform;
        this.duration = duration;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Platform: " + platform);
        System.out.println("Duration: " + duration);
    }

    public void checkCertificate() {
        if (duration >= 5) {
            System.out.println("Certification Required");
        } else {
            System.out.println("Not Certification Required");
        }
    }
}
