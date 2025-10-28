package Part C;

public import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class AttendanceServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String status = request.getParameter("status");

        out.println("<h2>Attendance Confirmation</h2>");
        out.println("<p>Student: " + name + "</p>");
        out.println("<p>Status: " + status + "</p>");
        out.println("<a href='attendance.jsp'>Go Back</a>");
    }
}
 {
    
}
