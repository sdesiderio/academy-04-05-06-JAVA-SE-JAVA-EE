package sys.ejb;

import java.sql.Connection;
import java.sql.SQLException;

import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.servlet.http.HttpSession;
import sys.dto.StudentDTO;
import sys.page.Page;
import sys.sql.SqlScript;
import sys.dao.*;

/**
 * Session Bean implementation class StudentRegistrationEJB
 */
@Stateless
@LocalBean
public class StudentRegistrationEJB implements StudentRegistrationEJBLocal {

	@Override
    public String addStudentCheck(Connection con,HttpSession session, StudentDTO studentDTO) throws SQLException {
    	
    	
    	String page = null;
    	
    	int nRows = 0;
    	
    	StudentDAO studentDAO = new StudentDAOImpl();
    	nRows = studentDAO.addStudent(con, SqlScript.sqlInsert, studentDTO);
    	
    	if (nRows==0) {
			 
    		page = Page.errorPage;
			
		 }
		 
		 else {
			 
			 session.setAttribute("studentDTO", studentDTO);
			 page = Page.welcomePage;
			 
		 }
    	
    	return page;
    	
    	
    	
    }

}
