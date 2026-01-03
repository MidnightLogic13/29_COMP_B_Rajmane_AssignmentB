package com.student;

import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/viewStudents")
public class ViewStudentsServlet extends HttpServlet {

    @SuppressWarnings("unchecked")
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ServletContext context = getServletContext();

        ArrayList<Student> list =
            (ArrayList<Student>) context.getAttribute("students");

        request.setAttribute("students", list);

        RequestDispatcher rd =
            request.getRequestDispatcher("student/viewStudents.jsp");
        rd.forward(request, response);
    }
}
