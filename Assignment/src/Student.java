public class Student {
    private String name;
    private double studyHours;
    private boolean active;
    private static int count = 0;

    public Student() {
        this("Guest", 0, true);
    }

    public Student(String name, double studyHours, boolean active) {
        this.setName(name);
        this.setStudyHours(studyHours);
        this.setActive(active);
        count++;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getStudyHours() {
        return this.studyHours;
    }

    public void setStudyHours(double studyHours) {
        if (studyHours >= 0) {
            this.studyHours = studyHours;
        } else {
            this.studyHours = 0;
        }
    }

    public boolean isActive() {
        return this.active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public double studyMinutes() {
        return this.studyHours * 60;
    }

    public void study(double hours) {
        if (hours > 0) {
            this.studyHours += hours;
        }
    }

    public static int getCount() {
        return count;
    }
}