import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Student student = new Student();

        System.out.println("Before: " + student.getName() + ", "
                + student.getStudyHours() + " hours, active: "
                + student.isActive());

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter student name: ");
        student.setName(scanner.nextLine());

        System.out.print("Enter study hours: ");
        student.setStudyHours(scanner.nextDouble());

        System.out.print("Active true/false: ");
        student.setActive(scanner.nextBoolean());




        System.out.println("After: " + student.getName() + ", "
                + student.getStudyHours() + " hours, active: "
                + student.isActive());

        student.study(1);
        System.out.println("Study minutes: " + student.studyMinutes());

        Book book = new Book("Math", 100, false);

        System.out.println("Book: " + book.getTitle()
                + ", pages: " + book.getPages());

        System.out.println("Reading minutes: " + book.readingMinutes());

        book.borrow();
        System.out.println("Borrowed: " + book.isBorrowed());

        Room room = new Room(101, 25, false);

        System.out.println("Room: " + room.getNumber()
                + ", seats: " + room.getSeats());

        System.out.println("Available seats: " + room.availableSeats());

        room.book();

        System.out.println("Booked: " + room.isBooked());
        System.out.println("Available seats: " + room.availableSeats());

        Student[] students = {
                student,
                new Student("Askhat", 2, true),
                new Student("Sungat", 3, true)
        };

        for (Student s : students) {
            System.out.println(s.getName() + ": "
                    + s.getStudyHours() + " hours");
        }

        System.out.println("Students created: " + Student.getCount());
    }
}