
import java.sql.*;

public class EmployeeService {
    EmployeeDAO dao = new EmployeeDAO();

    public void add(Employee e) throws SQLException {
        dao.add(e);
    }

    public void view() throws SQLException {
        dao.view();
    }

    public void search(int id) throws SQLException {
        dao.search(id);
    }

    public void update(int id, String name, String dept,
                       String email) throws SQLException {
        dao.update(id, name, dept, email);
    }

    public void updateSalary(int id, double salary)
            throws SQLException {
        dao.updateSalary(id, salary);
    }

    public void delete(int id) throws SQLException {
        dao.delete(id);
    }

    public void department(String dept) throws SQLException {
        dao.department(dept);
    }

    public void highest() throws SQLException {
        dao.highest();
    }

    public void average() throws SQLException {
        dao.average();
    }
}
