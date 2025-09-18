

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/Logincontroller")
public class Logincontroller extends HttpServlet {

	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		 String uname = req.getParameter("uname");
		 String pass = req.getParameter("pass");
		 
		 Login login = new Login();
		 login.setUname(uname);
		 login.setPass(pass);
		 
		 boolean flag = login.validate();
		 
		 if (flag==true) {
			RequestDispatcher dispatcher = req.getRequestDispatcher("success.html");
			dispatcher.forward(req, resp);
		} else {
			RequestDispatcher dispatcher = req.getRequestDispatcher("error.html");
			dispatcher.forward(req, resp);
		}
	}

}
