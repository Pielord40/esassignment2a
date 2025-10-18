import java.util.Scanner;
public class Driver {
    static Scanner s1 = new Scanner(System.in);
    public static void main(String[] args) {

        Driver d1 = new Driver();
        Person Stacey = d1.readValue();
        Stacey.print();
        Person Ross = d1.readValue();
        Ross.print();
        Person Mia = d1.readValue();
        Mia.print();
    }
    public Person readValue(){
        System.out.print("Enter your first name: ");
        String name = s1.next();
        System.out.print("Enter your address: ");
        String address = s1.next();
        System.out.print("Enter your age: ");
        int age = s1.nextInt();
        System.out.print("Enter your phone number: ");
        String phoneNum = s1.next();

        return new Person(name, address, age, phoneNum);
    }
}
