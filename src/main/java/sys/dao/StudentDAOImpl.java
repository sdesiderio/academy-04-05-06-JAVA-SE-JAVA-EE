package sys.dao;

import sys.connection.ConnectionManager;
import sys.dto.StudentDTO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAOImpl implements StudentDAO {

    @Override
    public int addStudent(Connection con, String sql, StudentDTO studentDTO) throws SQLException {

        // sql = "insert into student(first_name,last_name,age) values (?,?,?)
        PreparedStatement ps = ConnectionManager.getPreparedStatement(con, sql);
        ps.setString(1, studentDTO.getFirstName());
        ps.setString(2, studentDTO.getLastName());
        ps.setInt(3, studentDTO.getAge());
        // sql valorizzato

        return ps.executeUpdate();

    }

    @Override
    public void updateStudent(Connection con, String sql, StudentDTO studentDTO) throws SQLException {

        // update student set first_name=?,last_name=?,age=? where id=?
        PreparedStatement ps = ConnectionManager.getPreparedStatement(con, sql);
        ps.setString(1, studentDTO.getFirstName());
        ps.setString(2, studentDTO.getLastName());
        ps.setInt(3, studentDTO.getAge());
        ps.setInt(4, studentDTO.getId());

        ps.executeUpdate();
    }

    @Override
    public void removeStudent(Connection con, String sql, int id) throws SQLException {

        // delete from student where id=?
        PreparedStatement ps = ConnectionManager.getPreparedStatement(con, sql);
        ps.setInt(1, id);

        ps.executeUpdate();

    }

    @Override
    public List<StudentDTO> findAllStudents(Connection con, String sql) throws SQLException {

        List<StudentDTO> students = new ArrayList<>();
        StudentDTO studentDTO = null;

        ResultSet rs = ConnectionManager.getResultSet(con, sql);

        /*
        recuperiamo le informazioni dal ResultSet, le inseriamo
        in oggetti StudentDTO (serializzabili) e inseriamo gli
        oggetti in lista
         */

        while (rs.next()) {

            studentDTO = new StudentDTO(
                    rs.getInt("id"),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getInt("age"));

            students.add(studentDTO);

        }

        return students;

    }


}


