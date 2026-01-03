package com.student;

import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.*;
import javax.servlet.http.*;

public class DeleteStudentServlet extends HttpServlet {

    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int roll = Integer.parseInt(request.getParameter("roll"));

        ServletContext context = getServletContext();
        ArrayList<Student> list =
            (ArrayList<Student>) context.getAttribute("students");

        if (list != null) {
            list.removeIf(s -> s.getRollNo() == roll);
        }

        response.sendRedirect("viewStudents");
    }
}
