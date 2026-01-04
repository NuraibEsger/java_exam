//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Shape circle = new Circle();
    Shape rectangle = new Rectangle();

    System.out.println(circle.area());
    System.out.println(rectangle.area());

    int a = 5;
    int b = 0;

    int res = divide(a, b);

    Person person = new Person("Nuraib", 10);
    System.out.println(person);

    WashingMachine washingMachine = new WashingMachine(12, 1, "Apple", 300);
    washingMachine.display();

    OnlineCourse onlineCourse = new OnlineCourse("Java", "jonh", 3, "Udemy", 12);
    onlineCourse.display();
}

private int divide(int a, int b) {
    if(b==0){
        try {
            throw new DivideByZeroException("0-a bolmek olmaz");
        } catch (DivideByZeroException e) {
            System.out.println(e.getMessage());
            return -1;
        }
    }
    return a/b;
}

class DivideByZeroException extends Exception {
    public DivideByZeroException(String m) {
        super(m);
    }
}
