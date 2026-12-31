public class MultiplyLinkedList {
    static class Student {
        String name;
        double gpa;
        Student nextByName;
        Student nextByGpa;

        Student(String name, double gpa) {
            this.name = name;
            this.gpa = gpa;
        }
    }

    public static void main(String[] args) {
        Student a = new Student("Aruzhan", 3.7);
        Student b = new Student("Meruert", 3.9);
        Student c = new Student("Tamerlan", 3.5);

        a.nextByName = b;
        b.nextByName = c;
        Student headByName = a;

        b.nextByGpa = a;
        a.nextByGpa = c;
        Student headByGpa = b;

        System.out.println("By name:");
        for (Student p = headByName; p != null; p = p.nextByName)
            System.out.println(p.name + " " + p.gpa);

        System.out.println("By GPA (descending):");
        for (Student p = headByGpa; p != null; p = p.nextByGpa)
            System.out.println(p.name + " " + p.gpa);
    }
}
