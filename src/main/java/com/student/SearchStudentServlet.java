package com.student;

import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.*;
import javax.servlet.http.*;

public class SearchStudentServlet extends HttpServlet {

    @SuppressWarnings("unchecked")
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int roll = Integer.parseInt(request.getParameter("roll"));

        ServletContext context = getServletContext();
        ArrayList<Student> list =
            (ArrayList<Student>) context.getAttribute("students");

        String msg = "Student not found";

        if (list != null) {
            for (Student s : list) {
                if (s.getRollNo() == roll) {
                    msg = "Name: " + s.getName()
                        + ", Branch: " + s.getBranch()
                        + ", CGPA: " + s.getCgpa();
                    break;
                }
            }
        }

        request.setAttribute("msg", msg);
        request.getRequestDispatcher("student/searchStudent.jsp")
               .forward(request, response);
    }
}
