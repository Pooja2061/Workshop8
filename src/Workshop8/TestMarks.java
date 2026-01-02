package Workshop8;

public class TestMarks {
    public static void main(String[] args) {

        MarksDAO dao = new MarksDAOImpl();
        GradeService gs = new GradeService();

        Marks m = new Marks(1, 101, 201, 88);
        gs.assignGrade(m);

        dao.addMarks(m);

        System.out.println("Marks added successfully!");
    }
}
