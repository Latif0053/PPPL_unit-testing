import org.example.Course;
import org.example.Student;
import org.junit.jupiter.api.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class CourseTest {

    private Course course;
    private Student student1;
    private Student student2;

    @BeforeAll
    void initClass() {
        System.out.println("Menambah course");
        course = new Course("IF101", "Pemrograman Java");
    }

    @AfterAll
    void cleanClass() {
        System.out.println("Menghapus course");
        course = null;
    }

    @BeforeEach
    void initMethod() {
        System.out.println("Menambah siswa");

        student1 = new Student("001", "Al");
        student2 = new Student("002", "Budi");

        course.enrollStudent(student1);
    }

    @AfterEach
    void cleanMethod() {
        System.out.println("Menghapus siswa");
        course.clearAllStudents();
    }

    @Test
    void testEnrollStudent() {
        System.out.println("Test: Enroll Student");

        Assertions.assertEquals(1, course.getStudentCount());
        Assertions.assertTrue(course.isStudentEnrolled(student1));
    }

    @Test
    void testUnenrollStudent() {
        System.out.println("Test: Unenroll Student");

        course.unenrollStudent(student1);

        Assertions.assertEquals(0, course.getStudentCount());
        Assertions.assertFalse(course.isStudentEnrolled(student1));
    }

    @Test
    void testGetAllStudents() {
        System.out.println("Test: Get All Students");

        course.enrollStudent(student2);

        Assertions.assertEquals(2, course.getAllStudents().size());
    }

    @Test
    void testStudentCount() {
        System.out.println("Test: Student Count");

        course.enrollStudent(student2);

        Assertions.assertEquals(2, course.getStudentCount());
    }
}