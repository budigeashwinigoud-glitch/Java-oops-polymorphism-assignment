abstract class Course {
    public abstract void enroll_student();
    public abstract void assign_grade();
}

class OnlineCourse extends Course {
    private String platform;

    public OnlineCourse() {
    }

    public OnlineCourse(String platform) {
        this.platform = platform;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    @Override
    public void enroll_student() {
        System.out.println("Student enrolled in the online course on " + platform + ".");
    }

    @Override
    public void assign_grade() {
        System.out.println("Grade assigned for the online course on " + platform + ".");
    }
}

class OfflineCourse extends Course {
    private String classroom_location;

    public OfflineCourse() {
    }

    public OfflineCourse(String classroom_location) {
        this.classroom_location = classroom_location;
    }

    public String getClassroom_location() {
        return classroom_location;
    }

    public void setClassroom_location(String classroom_location) {
        this.classroom_location = classroom_location;
    }

    @Override
    public void enroll_student() {
        System.out.println("Student enrolled in the offline course at " + classroom_location + ".");
    }

    @Override
    public void assign_grade() {
        System.out.println("Grade assigned for the offline course at " + classroom_location + ".");
    }
}

public class LearningManagementSystem {
    public static void manageCourse(Course course) {
        course.enroll_student();
        course.assign_grade();
    }

    public static void main(String[] args) {
        OnlineCourse online = new OnlineCourse("Coursera");
        OfflineCourse offline = new OfflineCourse("Room 302, Block A");

        manageCourse(online);
        System.out.println();
        manageCourse(offline);
    }
}