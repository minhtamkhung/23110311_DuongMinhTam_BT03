package Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Properties;
import Model.User;
import Service.UserService;
import Service.UserServiceImpl;

import java.net.URLEncoder;

@WebServlet("/forgetpassword")
public class ForgetPWController extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String email = request.getParameter("email");
		UserService service = new UserServiceImpl();
		User user = service.findByEmail(email);
		if (user != null) {
			String token = generateToken();
			service.saveToken(email, token);
			sendResetEmail(email, token, request);
			PrintWriter out = response.getWriter();
            out.println("Nhấp vào đường link trong email của bạn nhé!");
		} else {
			response.sendRedirect("forgetpassword.jsp?error=notfound");
		}
	}

	private String generateToken() {
		return "token_" + System.currentTimeMillis() + "_" + (int) (Math.random() * 10000);
	}

	private void sendResetEmail(String email, String token, HttpServletRequest request) {
		String host = "smtp.gmail.com";
		String username = "duongminhtam199@gmail.com";
		String password = "gbix sgpl ncph mcai";

		Properties props = new Properties();
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.host", host);
		props.put("mail.smtp.port", "587");

		Session session = Session.getInstance(props, new Authenticator() {
			@Override
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(username, password);
			}
		});

		try {
			Message message = new MimeMessage(session);
			message.setFrom(new InternetAddress(username));
			message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(email));
			message.setSubject("Yêu cầu đặt lại mật khẩu");

			String appUrl = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
					+ request.getContextPath();
			String resetLink = appUrl + "/resetpassword.jsp?email=" + URLEncoder.encode(email, "UTF-8") + "&token="
					+ URLEncoder.encode(token, "UTF-8");
			String htmlContent = "<h2>Đặt lại mật khẩu</h2>" + "<p>Nhấn vào liên kết: <a href='" + resetLink
					+ "'>Đặt lại mật khẩu</a></p>" + "<p>Liên kết hết hạn sau 1 giờ.</p>";

			message.setContent(htmlContent, "text/html; charset=utf-8");
			Transport.send(message);
		} catch (MessagingException | java.io.UnsupportedEncodingException e) {
			e.printStackTrace();
		}
	}
}