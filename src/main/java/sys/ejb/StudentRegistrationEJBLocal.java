package sys.ejb;

import java.sql.Connection;
import java.sql.SQLException;

import jakarta.ejb.Local;
import jakarta.servlet.http.HttpSession;
import sys.dto.StudentDTO;

@Local
public interface StudentRegistrationEJBLocal {
	
	 public String addStudentCheck(Connection con,HttpSession session, StudentDTO studentDTO) throws SQLException;

}
