package sys.dao;

import sys.dto.StudentDTO;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public interface StudentDAO {

    public int addStudent(Connection con, String sql, StudentDTO studentDTO) throws SQLException;

    public void updateStudent(Connection con, String sql, StudentDTO studentDTO) throws SQLException;

    public void removeStudent(Connection con, String sql, int id) throws SQLException;

    public List<StudentDTO> findAllStudents(Connection con, String sql) throws SQLException;
}
