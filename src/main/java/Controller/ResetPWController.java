package Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import Service.UserService;
import Service.UserServiceImpl;

@WebServlet("/resetpassword")
public class ResetPWController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String email = request.getParameter("email");
        String token = request.getParameter("token");
        String newPassword = request.getParameter("newPassword");
        System.out.println("Email: " + email + ", Token: " + token + ", New Password: " + newPassword);        UserService service = new UserServiceImpl();
        System.out.println(service.validateToken(email, token));
                
        if (service.validateToken(email, token)) {
            service.updatePassword(email, newPassword);
            response.sendRedirect("login.jsp?success=reset");
        } else {
            response.sendRedirect("resetpassword.jsp?error=invalid");
        }
    }
}