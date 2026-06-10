package sys.servlet;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import sys.connection.ConnectionManager;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

import sys.dao.*;
import sys.dto.StudentDTO;
import sys.ejb.StudentRegistrationEJBLocal;
import sys.sql.SqlScript;


public class StudentRegistrationServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;
       
	/*
	 * @EJB è una annotation fornita da Java EE
	 * che rappresenta una dependency injection
	 * ovvero uno strumento sintattico idoneo a richiedere 
	 * la creazione dell'istanza EJB all'EJB Container
	 * 
	 * Una regola imposta da JAVA EE è quella di dichiarare
	 * sotto l'annotation @EJB una variabile del tipo dell'Interfaccia
	 * dell'EJB
	 * 
	 * diero le quinte l'EJB Container eseguirà la seguente azione:
	 * private StudentRegistrationEJBLocal studentEJB = new StudentRegistrationEJB();
	 */
	@EJB
	private StudentRegistrationEJBLocal studentEJB;
	

    @Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
    
    	
    	
		/*
		 * all'interno di una Servlet si possono recuperare
		 * le informazioni provenienti dal client tramite l'invocazione
		 * del metodo getParameter che consente di aprire il body
		 * della richiesta e di estrapolarne il contenuto
		 * 
		 * è importante che nel recupero si rispetti la struttura
		 * della pagina web che ha inviato la richiesta
		 * 
		 * nel nostro caso dobbiamo matchare il none dei campi della
		 * pagina html dalla quale proviene la richiesta ovvero student.html
		 */
		String firstname = request.getParameter("firstname");
		String lastname = request.getParameter("lastname");
		String age = request.getParameter("age");
		
		/*
		 * istaziamo un oggetto DTO che valororizziamo con
		 * le informazioni recuperate dal client
		 */
		StudentDTO studentDTO = new StudentDTO(firstname,lastname,Integer.parseInt(age));
		
		/*
		 * inizializziamo una variabile di tipo HttpSession
		 * in maniera tale da memorizzare l'oggetto DTO del flusso
		 * di richiesta per renderlo disponibile al flusso di risposta
		 * 
		 * di default il protocollo HTTP è stateless per cui questa
		 * azione è necessaria per recuperare nella welcome.jsp le
		 * informazioni dello studente
		 * 
		 * HttpSession è una HashMap introdotta dalla Java EE per
		 * questo specifico scopo
		 */
		HttpSession session = request.getSession();
		
		Connection con = null;
		
		String page = null;
		
		
		try {
			 con = ConnectionManager.getConnection();
			 page = studentEJB.addStudentCheck(con, session, studentDTO);
			 
			 
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
			
		}
		
		response.sendRedirect(page);
		
		
		
	}

}
