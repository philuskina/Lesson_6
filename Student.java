import java.util.*;

    public class Student {
        private String name;
        private String group;
        private int course;
        private List<Integer> grades;

        public Student(String name, String group, int course, List<Integer> grades) {
            this.name = name;
            this.group = group;
            this.course = course;
            this.grades = grades;
        }

        public String getName() {
            return name;
        }

        public int getCourse() {
            return course;
        }

        public String getGroup() {
            return group;
        }

        public void setCourse(int course) {
            this.course = course;
        }

        public double getAverageGrade() {
            if (grades == null || grades.isEmpty()) return 0;
            int sum = 0;
            for (int grade : grades) {
                sum += grade;
            }
            return (double) sum / grades.size();
        }

    public static void removeLowPerformers(Set<Student> students) {
        students.removeIf(student -> student.getAverageGrade() < 3);
    }

    public static void promoteStudents(Set<Student> students) {
        for (Student student : students) {
            if (student.getAverageGrade() >= 3) {
                student.setCourse(student.getCourse() + 1);
            }
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        for (Student student : students) {
            if (student.getCourse() == course) {
                System.out.println(student.getName());
            }
        }
    }

    public static void main(String[] args) {
        Set<Student> students = new HashSet<>();

        students.add(new Student("Анна", "A1", 1, Arrays.asList(4, 5, 3)));
        students.add(new Student("Борис", "B2", 2, Arrays.asList(2, 3, 3)));
        students.add(new Student("Вера", "C3", 1, Arrays.asList(5, 5, 5)));

        System.out.println("Студенты на 1 курсе до фильтрации:");
        printStudents(students, 1);

        removeLowPerformers(students);
        promoteStudents(students);

        System.out.println("\nСтуденты на 2 курсе после перевода:");
        printStudents(students, 2);
    }
}