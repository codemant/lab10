import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Название университета: ");
        University uni = new University(in.nextLine());

        System.out.print("Название факультета: ");
        Faculty faculty = new Faculty(in.nextLine());
        uni.addFaculty(faculty);

        System.out.print("Название кафедры: ");
        String instName = in.nextLine();
        System.out.print("Адрес кафедры: ");
        Institute institute = new Institute(instName, in.nextLine());
        faculty.addInstitute(institute);

        System.out.println("--- Декан ---");
        System.out.print("Социальный код: ");
        int ssNo = Integer.parseInt(in.nextLine());
        System.out.print("Имя: ");
        String name = in.nextLine();
        System.out.print("E-mail: ");
        String email = in.nextLine();
        System.out.print("Область исследований: ");
        Lecturer dean = new Lecturer(ssNo, name, email, in.nextLine());
        dean.joinInstitute(institute);
        faculty.setDean(dean);

        System.out.print("Название курса: ");
        Course course = new Course(1, in.nextLine(), 4.0f);
        dean.teach(course);

        System.out.print("Название проекта: ");
        Project project = new Project(in.nextLine(),
                java.sql.Date.valueOf("2026-01-01"),
                java.sql.Date.valueOf("2026-12-31"));
        System.out.print("Часов в проекте у декана: ");
        dean.joinProject(project, Integer.parseInt(in.nextLine()));

        new AdministrativeEmployee(1001, "Админов А.А.", "admin@univ.ru");

        System.out.println();
        System.out.println("=== " + uni.getName() + " ===");
        System.out.println("Всего сотрудников: " + uni.getEmployeeCount());
        for (Faculty f : uni.getFaculties()) {
            System.out.println("Факультет: " + f.getName()
                    + ", декан: " + f.getDean().getName());
            for (Institute i : f.getInstitutes()) {
                System.out.println("  Кафедра: " + i.getName() + " (" + i.getAddress() + ")");
                for (ResearchAssociate r : i.getResearchAssociates()) {
                    System.out.println("    Научный сотрудник: " + r.getName()
                            + ", область: " + r.getFieldOfStudy());
                }
            }
        }
        System.out.println("Курс: " + course.getName());
        for (Course c : dean.getCourses()) {
            System.out.println("  ведёт " + dean.getName() + ": " + c.getName());
        }
        System.out.println("Проект: " + project.getName());
        for (Participation p : project.getParticipation()) {
            System.out.println("  " + p.getResearchAssociate().getName()
                    + ", часов: " + p.getHours());
        }
    }

}